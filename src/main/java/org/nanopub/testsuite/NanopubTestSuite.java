package org.nanopub.testsuite;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import org.eclipse.rdf4j.model.IRI;
import org.eclipse.rdf4j.model.Model;
import org.eclipse.rdf4j.model.Resource;
import org.eclipse.rdf4j.model.Statement;
import org.eclipse.rdf4j.model.impl.LinkedHashModel;
import org.eclipse.rdf4j.model.util.Values;
import org.eclipse.rdf4j.model.vocabulary.RDF;
import org.eclipse.rdf4j.rio.RDFFormat;
import org.eclipse.rdf4j.rio.RDFHandlerException;
import org.eclipse.rdf4j.rio.RDFParseException;
import org.eclipse.rdf4j.rio.RDFParser;
import org.eclipse.rdf4j.rio.Rio;
import org.eclipse.rdf4j.rio.helpers.StatementCollector;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.trustyuri.ArtifactCode;
import net.trustyuri.TrustyUriUtils;

/**
 * Represents a local copy of the nanopub test suite, which is downloaded on
 * demand from GitHub Test Suite repository.
 */
public class NanopubTestSuite {

    private static final Map<String, NanopubTestSuite> instances = new ConcurrentHashMap<>();
    private final static Logger logger = LoggerFactory.getLogger(NanopubTestSuite.class);

    /**
     * The system property that names a local copy of the testsuite to use in place of
     * the latest version.
     */
    public static final String LOCAL_DIRECTORY_PROPERTY = "nanopub.testsuite.dir";

    /**
     * The environment variable that names a local copy of the testsuite to use in place
     * of the latest version, if {@link #LOCAL_DIRECTORY_PROPERTY} is not set.
     */
    public static final String LOCAL_DIRECTORY_ENV = "NANOPUB_TESTSUITE_DIR";

    private static final Pattern ARTIFACT_CODE = Pattern.compile("RA[A-Za-z0-9_-]{43}");

    /**
     * Uses the latest version of the testsuite (main branch).
     * <p>
     * If the system property {@value #LOCAL_DIRECTORY_PROPERTY} or the environment
     * variable {@value #LOCAL_DIRECTORY_ENV} names a directory, that local copy of the
     * testsuite is used instead and nothing is downloaded. This is how test cases can be
     * tried out before they are on the main branch, and how tests run without a
     * connection.
     */
    public static NanopubTestSuite getLatest() {
        String localDirectory = getLocalDirectory(System.getProperty(LOCAL_DIRECTORY_PROPERTY), System.getenv(LOCAL_DIRECTORY_ENV));
        if (localDirectory != null) {
            return fromDirectory(Path.of(localDirectory));
        }
        return instances.computeIfAbsent("main", NanopubTestSuite::new);
    }

    /**
     * The local directory to use out of what the system property and the environment
     * variable give, or null if neither names one. Package-private so that the choice can
     * be tested without changing the environment of the JVM.
     */
    static String getLocalDirectory(String property, String env) {
        if (property != null && !property.isBlank()) {
            return property;
        }
        if (env != null && !env.isBlank()) {
            return env;
        }
        return null;
    }

    /**
     * Uses a local copy of the testsuite, such as a checkout of its repository. Nothing
     * is downloaded, and the directory is left as it is on JVM exit. The directory is
     * indexed once per JVM lifetime.
     *
     * @param directory the root directory of the testsuite, which holds its
     *                  {@code valid}, {@code invalid} and other folders
     * @return the testsuite over that directory
     * @throws IllegalArgumentException if it is not a directory
     */
    public static NanopubTestSuite fromDirectory(Path directory) {
        if (directory == null || !Files.isDirectory(directory)) {
            throw new IllegalArgumentException("Not a directory: " + directory);
        }
        Path root = directory.toAbsolutePath().normalize();
        return instances.computeIfAbsent("dir:" + root, key -> {
            logger.info("Using the local testsuite at {}", root);
            return new NanopubTestSuite(root.toString(), root);
        });
    }

    /**
     * Uses a specific commit SHA, downloaded once per JVM lifetime.
     */
    public static NanopubTestSuite getAtCommit(String commitSha) {
        if (commitSha == null || commitSha.isBlank()) {
            throw new IllegalArgumentException("Commit SHA must not be blank");
        }
        return instances.computeIfAbsent(commitSha, NanopubTestSuite::new);
    }

    private final String version;
    private final Path root;

    private final List<TestSuiteEntry> valid = new ArrayList<>();
    private final List<TestSuiteEntry> invalid = new ArrayList<>();
    private final List<TransformTestCase> transformCases = new ArrayList<>();
    private final List<TestSuiteEntry> compliant = new ArrayList<>();
    private final List<TestSuiteEntry> noncompliant = new ArrayList<>();
    private final List<TestSuiteEntry> templateNanopubs = new ArrayList<>();
    private final List<QueryTestCase> queryCases = new ArrayList<>();
    private final Map<ArtifactCode, List<TestSuiteEntry>> byArtifactCode = new HashMap<>();
    private final Map<String, List<TestSuiteEntry>> byNanopubUri = new HashMap<>();

    private NanopubTestSuite(String version) {
        this(version, TestSuiteDownloader.download(version));
    }

    /**
     * Builds a suite over an already-extracted tree instead of downloading one.
     * Package-private: it exists so tests can index a fixture directory, including
     * the malformed trees that exercise this class's failure paths.
     */
    NanopubTestSuite(String version, Path root) {
        this.version = version;
        this.root = root;
        buildIndex();
    }

    private void buildIndex() {
        for (TestSuiteSubfolder sub : TestSuiteSubfolder.values()) {
            loadEntries(root.resolve("valid").resolve(sub.name().toLowerCase()), TestSuiteCategory.VALID, sub, valid);
            loadEntries(root.resolve("invalid").resolve(sub.name().toLowerCase()), TestSuiteCategory.INVALID, sub, invalid);
        }
        loadTransformCases();
        Path templates = root.resolve("templates");
        loadEntries(templates.resolve("compliant"), TestSuiteCategory.COMPLIANT, null, compliant);
        loadEntries(templates.resolve("noncompliant"), TestSuiteCategory.NONCOMPLIANT, null, noncompliant);
        loadEntries(templates.resolve("nanopubs"), TestSuiteCategory.TEMPLATE_NANOPUB, null, templateNanopubs);
        loadQueryCases();
    }

    private void loadQueryCases() {
        Path dir = root.resolve("queries");
        if (!Files.exists(dir)) {
            return;
        }
        try (Stream<Path> paths = Files.list(dir)) {
            paths.filter(p -> p.getFileName().toString().endsWith(QueryTestCase.EXTENSION))
                    .sorted()
                    .forEach(p -> queryCases.add(new QueryTestCase(p)));
        } catch (IOException e) {
            throw new RuntimeException("Failed to list: " + dir, e);
        }
    }

    private void loadEntries(Path dir, TestSuiteCategory cat, TestSuiteSubfolder sub, List<TestSuiteEntry> target) {
        if (!Files.exists(dir)) {
            return;
        }
        try (Stream<Path> paths = Files.list(dir)) {
            paths.filter(p -> isNanopubFile(p.getFileName().toString()))
                    .sorted()
                    .forEach(p -> target.add(buildEntry(p, cat, sub)));
        } catch (IOException e) {
            throw new RuntimeException("Failed to list: " + dir, e);
        }
    }

    private void loadTransformCases() {
        List<TestSuiteEntry> plains = new ArrayList<>();
        loadEntries(root.resolve("transform").resolve("plain"), TestSuiteCategory.TRANSFORM, TestSuiteSubfolder.PLAIN, plains);

        Path signedRoot = root.resolve("transform").resolve("signed");
        if (!Files.exists(signedRoot)) {
            return;
        }
        try (Stream<Path> keyDirs = Files.list(signedRoot)) {
            keyDirs.filter(Files::isDirectory).forEach(keyDir -> {
                String keyName = keyDir.getFileName().toString();
                plains.forEach(plain -> {
                    String baseName = plain.getName().replaceFirst("\\.in\\.trig$", "");
                    Path codePath = keyDir.resolve(baseName + ".out.code");
                    Path trigPath = keyDir.resolve(baseName + ".out.trig");
                    String code = readFile(codePath);
                    if (code == null) {
                        return;
                    }
                    TestSuiteEntry signedEntry = buildEntry(trigPath, TestSuiteCategory.TRANSFORM, TestSuiteSubfolder.SIGNED);
                    transformCases.add(new TransformTestCase(plain, signedEntry, keyName, code.strip()));
                });
            });
        } catch (IOException e) {
            throw new RuntimeException("Failed to list signing key directories: " + signedRoot, e);
        }
    }

    private TestSuiteEntry buildEntry(Path path, TestSuiteCategory cat, TestSuiteSubfolder sub) {
        String name = path.getFileName().toString();
        String nanopubUri = extractNanopubUri(path);
        // isPotentialTrustyUri takes an Object and calls toString() on it, so the null
        // extractNanopubUri returns for a file it cannot read has to be caught here first.
        ArtifactCode artifactCode = nanopubUri != null && TrustyUriUtils.isPotentialTrustyUri(nanopubUri)
                ? ArtifactCode.of(TrustyUriUtils.getArtifactCode(nanopubUri))
                : null;
        logger.debug("Indexing entry: {} | category: {} | subfolder: {} | nanopub URI: {} | artifact code: {}", name, cat, sub, nanopubUri, artifactCode);
        TestSuiteEntry entry = new TestSuiteEntry(name, path, cat, sub, nanopubUri, artifactCode);
        if (nanopubUri != null) {
            byNanopubUri.computeIfAbsent(nanopubUri, k -> new ArrayList<>()).add(entry);
        }
        if (artifactCode != null) {
            byArtifactCode.computeIfAbsent(artifactCode, k -> new ArrayList<>()).add(entry);
        }
        return entry;
    }

    /**
     * All valid entries across all subfolders.
     */
    public List<TestSuiteEntry> getValid() {
        return Collections.unmodifiableList(valid);
    }

    /**
     * Valid entries in a specific subfolder (PLAIN, SIGNED, TRUSTY).
     */
    public List<TestSuiteEntry> getValid(TestSuiteSubfolder subfolder) {
        return valid.stream().filter(e -> e.getSubfolder() == subfolder).toList();
    }

    /**
     * All invalid entries across all subfolders.
     */
    public List<TestSuiteEntry> getInvalid() {
        return Collections.unmodifiableList(invalid);
    }

    /**
     * Invalid entries in a specific subfolder.
     */
    public List<TestSuiteEntry> getInvalid(TestSuiteSubfolder subfolder) {
        return invalid.stream().filter(e -> e.getSubfolder() == subfolder).toList();
    }

    /**
     * All transform test cases across both signing keys.
     */
    public List<TransformTestCase> getTransformCases() {
        return Collections.unmodifiableList(transformCases);
    }

    /**
     * Transform test cases for a specific signing key, e.g. "rsa-key1".
     */
    public List<TransformTestCase> getTransformCases(String keyName) {
        return transformCases.stream().filter(tc -> tc.getKeyName().equals(keyName)).toList();
    }

    /**
     * The nanopublications that comply with the templates they name (folder
     * {@code templates/compliant}). The templates are among
     * {@link #getTemplateNanopubs()}.
     */
    public List<TestSuiteEntry> getCompliant() {
        return Collections.unmodifiableList(compliant);
    }

    /**
     * The nanopublications that do not comply with the templates they name (folder
     * {@code templates/noncompliant}).
     */
    public List<TestSuiteEntry> getNoncompliant() {
        return Collections.unmodifiableList(noncompliant);
    }

    /**
     * The nanopublications that can be retrieved when a template case is checked (folder
     * {@code templates/nanopubs}): the templates, and the nanopublications that templates
     * take possible values from. A nanopublication that is not among them is to be
     * treated as one that cannot be retrieved.
     */
    public List<TestSuiteEntry> getTemplateNanopubs() {
        return Collections.unmodifiableList(templateNanopubs);
    }

    /**
     * Looks up one of {@link #getTemplateNanopubs()}, the way a template case retrieves a
     * nanopublication.
     *
     * @param uriOrArtifactCode the URI of the nanopublication, an IRI within it (a
     *                          template can be referred to by a node of its own), or its
     *                          artifact code
     * @return the entry, or empty if the nanopublication is not among them
     */
    public Optional<TestSuiteEntry> getTemplateNanopub(String uriOrArtifactCode) {
        if (uriOrArtifactCode == null) {
            return Optional.empty();
        }
        Optional<TestSuiteEntry> byUri = getByNanopubUri(uriOrArtifactCode, TestSuiteCategory.TEMPLATE_NANOPUB);
        if (byUri.isPresent()) {
            return byUri;
        }
        Matcher m = ARTIFACT_CODE.matcher(uriOrArtifactCode);
        if (!m.find()) {
            return Optional.empty();
        }
        return getByArtifactCode(ArtifactCode.of(m.group()), TestSuiteCategory.TEMPLATE_NANOPUB);
    }

    /**
     * The cases for query templates (folder {@code queries}), sorted by name.
     */
    public List<QueryTestCase> getQueryCases() {
        return Collections.unmodifiableList(queryCases);
    }

    /**
     * Looks up a query case by its name, which is its file name without the extension.
     */
    public Optional<QueryTestCase> getQueryCase(String name) {
        return queryCases.stream().filter(c -> c.getName().equals(name)).findFirst();
    }

    /**
     * Look up any indexed entry by its artifact code.
     */
    public List<TestSuiteEntry> getByArtifactCode(ArtifactCode artifactCode) {
        return Collections.unmodifiableList(byArtifactCode.getOrDefault(artifactCode, Collections.emptyList()));
    }

    public Optional<TestSuiteEntry> getByArtifactCode(ArtifactCode artifactCode, TestSuiteCategory category) {
        return getByArtifactCode(artifactCode).stream()
                .filter(e -> e.getCategory() == category)
                .findFirst();
    }

    /**
     * Look up any indexed entry by its artifact code, given as a string.
     *
     * @param artifactCode the artifact code, such as {@code RA...}
     * @return the entries for that artifact code, which is none if the string is not an
     * artifact code
     */
    public List<TestSuiteEntry> getByArtifactCode(String artifactCode) {
        ArtifactCode code = toArtifactCode(artifactCode);
        return code == null ? Collections.emptyList() : getByArtifactCode(code);
    }

    /**
     * Look up a single entry by its artifact code, given as a string, filtered to a
     * specific category.
     *
     * @param artifactCode the artifact code, such as {@code RA...}
     * @param category     the category of the entry
     * @return the first entry for that artifact code in that category, if there is one
     */
    public Optional<TestSuiteEntry> getByArtifactCode(String artifactCode, TestSuiteCategory category) {
        return getByArtifactCode(artifactCode).stream()
                .filter(e -> e.getCategory() == category)
                .findFirst();
    }

    // The artifact code a string stands for, or null if it stands for none.
    private static ArtifactCode toArtifactCode(String artifactCode) {
        if (artifactCode == null) {
            return null;
        }
        try {
            return ArtifactCode.of(artifactCode);
        } catch (RuntimeException e) {
            return null;
        }
    }

    /**
     * Look up all indexed entries sharing a nanopub URI (may span multiple
     * categories).
     */
    public List<TestSuiteEntry> getByNanopubUri(String nanopubUri) {
        return Collections.unmodifiableList(byNanopubUri.getOrDefault(nanopubUri, Collections.emptyList()));
    }

    /**
     * Look up a single entry by nanopub URI, filtered to a specific category.
     * Returns empty if no match exists for that URI + category combination.
     */
    public Optional<TestSuiteEntry> getByNanopubUri(String nanopubUri, TestSuiteCategory category) {
        return getByNanopubUri(nanopubUri).stream()
                .filter(e -> e.getCategory() == category)
                .findFirst();
    }

    /**
     * Available signing key names, e.g. ["rsa-key1", "rsa-key2"].
     */
    public List<String> getKeyNames() {
        return transformCases.stream().map(TransformTestCase::getKeyName).distinct().toList();
    }

    /**
     * Access the signing key pair for a given key name.
     */
    public SigningKeyPair getSigningKey(String keyName) {
        Path keyDir = root.resolve("transform").resolve("signed").resolve(keyName).resolve("key");
        return new SigningKeyPair(keyName, keyDir.resolve("id_rsa"), keyDir.resolve("id_rsa.pub"));
    }

    /**
     * Returns the version string this instance was created with: {@code main}, a commit
     * SHA, or the path of the local directory.
     */
    public String getVersion() {
        return version;
    }

    /**
     * Returns true if this instance is tracking main rather than a pinned
     * commit.
     */
    public boolean isLatest() {
        return version.equals("main");
    }

    private static String extractNanopubUri(Path path) {
        try {
            // Test suite files are small, so they are read in one go: a stream here would
            // have to be closed, and nothing else in this method needs one.
            Model model = new LinkedHashModel();
            RDFFormat format = resolveFormat(path.getFileName().toString());
            RDFParser parser = Rio.createParser(format);
            parser.setRDFHandler(new StatementCollector(model));
            parser.parse(new ByteArrayInputStream(Files.readAllBytes(path)), path.toUri().toString());

            IRI candidateUri = Values.iri("http://www.nanopub.org/nschema#Nanopublication");
            for (Resource ctx : model.contexts()) {
                if (!(ctx instanceof IRI)) {
                    continue;
                }
                for (Statement st : model.filter(null, RDF.TYPE, candidateUri, ctx)) {
                    return st.getSubject().stringValue();
                }
            }
            return null;
        } catch (IOException | RDFParseException | RDFHandlerException e) {
            return null;
        }
    }

    /**
     * Resolves the RDF format from a testsuite file name.
     * <p>
     * The extension is mapped explicitly rather than via
     * {@link Rio#getParserFormatForFileName}, because {@code .xml} is
     * ambiguous: both RDF/XML and TriX register it, so which parser wins
     * depends on classpath/registration order. In this testsuite {@code .xml}
     * files are TriX, so we pin that mapping to keep parsing deterministic
     * regardless of the RDF4J parsers on the classpath.
     * <p>
     * Package-private so the mapping can be tested directly: indexing only ever
     * reaches it with the extensions {@code isNanopubFile} lets through.
     */
    static RDFFormat resolveFormat(String fileName) {
        String lower = fileName.toLowerCase(Locale.ROOT);
        if (lower.endsWith(".trig")) {
            return RDFFormat.TRIG;
        }
        if (lower.endsWith(".nq")) {
            return RDFFormat.NQUADS;
        }
        if (lower.endsWith(".xml") || lower.endsWith(".trix")) {
            return RDFFormat.TRIX;
        }
        return Rio.getParserFormatForFileName(fileName).orElse(RDFFormat.TRIG);
    }

    private static String readFile(Path path) {
        if (!Files.exists(path)) {
            return null;
        }
        try {
            return Files.readString(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read: " + path, e);
        }
    }

    private static boolean isNanopubFile(String name) {
        return name.endsWith(".trig") || name.endsWith(".nq") || name.endsWith(".xml");
    }

    /**
     * Returns the transform profile YAML file, which contains the expected RDF
     * transformations for each test case.
     *
     * @return the transform profile file
     */
    public File getTransformProfile() {
        Path profile = root.resolve("transform").resolve("profile.yaml");
        if (!Files.exists(profile)) {
            throw new IllegalStateException("profile.yaml not found in testsuite @ " + version);
        }
        return profile.toFile();
    }

}
