package org.nanopub.testsuite;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * A test case for a query template: a JSON file with a SPARQL query that has
 * placeholders, the placeholders it is expected to have, and what it is expected to
 * expand to for given parameter values. The format is described in the testsuite, and
 * the JSON is left for the caller to read with the parser it has.
 */
public class QueryTestCase {

    static final String EXTENSION = ".json";

    private final String name;
    private final Path path;

    /**
     * Creates a query test case.
     *
     * @param path the JSON file of the case
     */
    QueryTestCase(Path path) {
        this.path = path;
        String fileName = path.getFileName().toString();
        this.name = fileName.substring(0, fileName.length() - EXTENSION.length());
    }

    /**
     * Gets the name of the case, which is its file name without the extension.
     *
     * @return the name of the case
     */
    public String getName() {
        return name;
    }

    /**
     * Reads the JSON of the case.
     *
     * @return the content of the file
     * @throws IOException if the file cannot be read
     */
    public String readText() throws IOException {
        return Files.readString(path, StandardCharsets.UTF_8);
    }

    /**
     * Opens an InputStream to read the JSON of the case.
     *
     * @return an InputStream for the file
     * @throws IOException if an I/O error occurs while opening the stream
     */
    public InputStream openStream() throws IOException {
        return Files.newInputStream(path);
    }

    /**
     * Converts the Path of the file to a File object.
     *
     * @return a File object representing the file of the case
     */
    public File toFile() {
        return path.toFile();
    }

    @Override
    public String toString() {
        return name;
    }

}
