package org.nanopub.testsuite;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * The template and query cases, and the use of a local copy of the testsuite, exercised
 * against a hand-built tree: what is indexed from the {@code templates} and
 * {@code queries} folders, and how a template case finds the nanopublications it may
 * retrieve.
 */
class TemplateAndQueryCasesTest {

    private static final String NP_TYPE = "http://www.nanopub.org/nschema#Nanopublication";
    private static final String TEMPLATE_CODE = "RA" + "t".repeat(43);
    private static final String TEMPLATE_URI = "https://w3id.org/np/" + TEMPLATE_CODE;
    private static final String VALUES_CODE = "RA" + "v".repeat(43);
    private static final String VALUES_URI = "https://w3id.org/np/" + VALUES_CODE;
    private static final String CASE_CODE = "RA" + "c".repeat(43);
    private static final String CASE_URI = "https://w3id.org/np/" + CASE_CODE;
    private static final String QUERY_JSON = "{ \"sparql\": \"select ?s where { ?s ?p ?_x }\" }\n";

    private static String trig(String npUri) {
        return "<" + npUri + "/Head> {\n" +
                "  <" + npUri + "> a <" + NP_TYPE + "> .\n" +
                "}\n";
    }

    @TempDir
    static Path fixture;

    private static NanopubTestSuite suite;

    @BeforeAll
    static void buildFixture() throws IOException {
        write("templates/compliant/basic.trig", trig(CASE_URI));
        write("templates/compliant/another.trig", trig("http://example.org/np1"));
        write("templates/compliant/README.md", "not a nanopub\n");
        write("templates/noncompliant/broken.trig", trig("http://example.org/np2"));
        write("templates/nanopubs/" + TEMPLATE_CODE + ".trig", trig(TEMPLATE_URI));
        write("templates/nanopubs/" + VALUES_CODE + ".trig", trig(VALUES_URI));
        // The template is a valid nanopublication as well, so that lookups have to tell
        // the two entries apart.
        write("valid/trusty/template.trig", trig(TEMPLATE_URI));
        write("queries/literal.json", QUERY_JSON);
        write("queries/iri.json", "{}\n");
        write("queries/README.md", "not a case\n");

        suite = new NanopubTestSuite("fixture-sha", fixture);
    }

    private static void write(String relative, String content) throws IOException {
        Path target = fixture.resolve(relative);
        Files.createDirectories(target.getParent());
        Files.writeString(target, content);
    }

    @Test
    void templateCasesAreIndexedByFolder() {
        assertEquals(List.of("another.trig", "basic.trig"), suite.getCompliant().stream().map(TestSuiteEntry::getName).toList());
        assertEquals(List.of("broken.trig"), suite.getNoncompliant().stream().map(TestSuiteEntry::getName).toList());
        assertEquals(2, suite.getTemplateNanopubs().size());
    }

    @Test
    void templateCasesHaveACategoryAndNoSubfolder() {
        TestSuiteEntry compliant = suite.getCompliant().get(1);
        assertEquals(TestSuiteCategory.COMPLIANT, compliant.getCategory());
        assertNull(compliant.getSubfolder());
        assertEquals(CASE_URI, compliant.getNanopubUri());
        assertEquals(CASE_CODE, compliant.getArtifactCode().toString());

        assertEquals(TestSuiteCategory.NONCOMPLIANT, suite.getNoncompliant().get(0).getCategory());
        assertEquals(TestSuiteCategory.TEMPLATE_NANOPUB, suite.getTemplateNanopubs().get(0).getCategory());
    }

    @Test
    void templateCasesAreNotAmongTheValidAndInvalidOnes() {
        assertEquals(List.of("template.trig"), suite.getValid().stream().map(TestSuiteEntry::getName).toList());
        assertTrue(suite.getInvalid().isEmpty());
        assertTrue(suite.getValid(TestSuiteSubfolder.PLAIN).isEmpty());
    }

    @Test
    void aTemplateNanopubIsFoundByUriByIriWithinItAndByArtifactCode() {
        String fileName = TEMPLATE_CODE + ".trig";

        assertEquals(fileName, suite.getTemplateNanopub(TEMPLATE_URI).orElseThrow().getName());
        assertEquals(fileName, suite.getTemplateNanopub(TEMPLATE_URI + "/templateVersion").orElseThrow().getName());
        assertEquals(fileName, suite.getTemplateNanopub(TEMPLATE_CODE).orElseThrow().getName());
        // Another address of the same nanopublication:
        assertEquals(fileName, suite.getTemplateNanopub("http://purl.org/np/" + TEMPLATE_CODE).orElseThrow().getName());
        assertEquals(VALUES_CODE + ".trig", suite.getTemplateNanopub(VALUES_URI).orElseThrow().getName());
    }

    @Test
    void aTemplateNanopubLookupGivesTheEntryOfThatFolder() {
        // The valid folder has the same nanopublication:
        assertEquals(2, suite.getByNanopubUri(TEMPLATE_URI).size());
        assertEquals(TestSuiteCategory.TEMPLATE_NANOPUB, suite.getTemplateNanopub(TEMPLATE_URI).orElseThrow().getCategory());
    }

    @Test
    void anArtifactCodeCanBeGivenAsAString() {
        assertEquals(2, suite.getByArtifactCode(TEMPLATE_CODE).size());
        assertEquals(suite.getByArtifactCode(net.trustyuri.ArtifactCode.of(TEMPLATE_CODE)), suite.getByArtifactCode(TEMPLATE_CODE));
        assertEquals("template.trig", suite.getByArtifactCode(TEMPLATE_CODE, TestSuiteCategory.VALID).orElseThrow().getName());
        assertEquals("basic.trig", suite.getByArtifactCode(CASE_CODE, TestSuiteCategory.COMPLIANT).orElseThrow().getName());
        assertTrue(suite.getByArtifactCode(CASE_CODE, TestSuiteCategory.VALID).isEmpty());
    }

    @Test
    void aStringThatIsNoArtifactCodeFindsNothing() {
        assertTrue(suite.getByArtifactCode((String) null).isEmpty());
        assertTrue(suite.getByArtifactCode("").isEmpty());
        assertTrue(suite.getByArtifactCode("not an artifact code").isEmpty());
        assertTrue(suite.getByArtifactCode("not an artifact code", TestSuiteCategory.VALID).isEmpty());
        assertTrue(suite.getByArtifactCode("RA" + "x".repeat(43)).isEmpty());
    }

    @Test
    void whatIsNotAmongTheTemplateNanopubsIsNotFound() {
        assertTrue(suite.getTemplateNanopub(null).isEmpty());
        assertTrue(suite.getTemplateNanopub("https://w3id.org/np/RA" + "x".repeat(43)).isEmpty());
        assertTrue(suite.getTemplateNanopub("http://example.org/no-artifact-code").isEmpty());
        // A case is not something a case can retrieve:
        assertTrue(suite.getTemplateNanopub(CASE_URI).isEmpty());
    }

    @Test
    void queryCasesAreTheJsonFilesSortedByName() {
        assertEquals(List.of("iri", "literal"), suite.getQueryCases().stream().map(QueryTestCase::getName).toList());
        assertEquals("literal", suite.getQueryCases().get(1).toString());
    }

    @Test
    void aQueryCaseExposesItsJson() throws IOException {
        QueryTestCase literal = suite.getQueryCase("literal").orElseThrow();

        assertEquals(QUERY_JSON, literal.readText());
        assertEquals(fixture.resolve("queries/literal.json").toFile(), literal.toFile());
        try (var in = literal.openStream()) {
            assertEquals(QUERY_JSON, new String(in.readAllBytes(), StandardCharsets.UTF_8));
        }
        assertTrue(suite.getQueryCase("unknown").isEmpty());
    }

    @Test
    void aTreeWithoutTheFoldersHasNoSuchCases(@TempDir Path empty) {
        NanopubTestSuite bare = new NanopubTestSuite("empty", empty);

        assertTrue(bare.getCompliant().isEmpty());
        assertTrue(bare.getNoncompliant().isEmpty());
        assertTrue(bare.getTemplateNanopubs().isEmpty());
        assertTrue(bare.getQueryCases().isEmpty());
    }

    @Test
    void aQueriesFolderThatIsNotADirectoryIsReported(@TempDir Path root) throws IOException {
        Files.writeString(root.resolve("queries"), "not a directory\n");

        RuntimeException e = assertThrows(RuntimeException.class, () -> new NanopubTestSuite("broken", root));
        assertTrue(e.getMessage().startsWith("Failed to list: "), e.getMessage());
        assertInstanceOf(IOException.class, e.getCause());
    }

    // ---------- a local copy of the testsuite ----------

    @Test
    void aLocalDirectoryIsIndexedWithoutADownload() {
        NanopubTestSuite local = NanopubTestSuite.fromDirectory(fixture);

        assertEquals(2, local.getCompliant().size());
        assertEquals(fixture.toAbsolutePath().normalize().toString(), local.getVersion());
        assertFalse(local.isLatest());
        assertSame(local, NanopubTestSuite.fromDirectory(fixture.resolve("templates/..")), "A directory is indexed once per JVM");
    }

    @Test
    void whatIsNotADirectoryIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> NanopubTestSuite.fromDirectory(null));
        assertThrows(IllegalArgumentException.class, () -> NanopubTestSuite.fromDirectory(fixture.resolve("missing")));
        assertThrows(IllegalArgumentException.class, () -> NanopubTestSuite.fromDirectory(fixture.resolve("queries/literal.json")));
    }

    @Test
    void theSystemPropertyGoesBeforeTheEnvironmentVariable() {
        assertEquals("/a", NanopubTestSuite.getLocalDirectory("/a", "/b"));
        assertEquals("/b", NanopubTestSuite.getLocalDirectory(null, "/b"));
        assertEquals("/b", NanopubTestSuite.getLocalDirectory(" ", "/b"));
        assertNull(NanopubTestSuite.getLocalDirectory(null, null));
        assertNull(NanopubTestSuite.getLocalDirectory("", " "));
    }

    @Test
    void theLatestVersionIsTheLocalDirectoryIfOneIsNamed() {
        String before = System.getProperty(NanopubTestSuite.LOCAL_DIRECTORY_PROPERTY);
        System.setProperty(NanopubTestSuite.LOCAL_DIRECTORY_PROPERTY, fixture.toString());
        try {
            assertSame(NanopubTestSuite.fromDirectory(fixture), NanopubTestSuite.getLatest());
        } finally {
            if (before == null) {
                System.clearProperty(NanopubTestSuite.LOCAL_DIRECTORY_PROPERTY);
            } else {
                System.setProperty(NanopubTestSuite.LOCAL_DIRECTORY_PROPERTY, before);
            }
        }
    }

}
