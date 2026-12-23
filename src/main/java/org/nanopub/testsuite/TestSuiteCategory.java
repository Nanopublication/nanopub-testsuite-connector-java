package org.nanopub.testsuite;

/**
 * Categories of test cases in the test suite.
 */
public enum TestSuiteCategory {

    /**
     * A valid nanopublication (folder {@code valid}).
     */
    VALID,

    /**
     * An invalid nanopublication (folder {@code invalid}).
     */
    INVALID,

    /**
     * A nanopublication before or after it is made trusty and signed (folder {@code transform}).
     */
    TRANSFORM,

    /**
     * A nanopublication that complies with the templates it names (folder {@code templates/compliant}).
     */
    COMPLIANT,

    /**
     * A nanopublication that does not comply with the templates it names (folder {@code templates/noncompliant}).
     */
    NONCOMPLIANT,

    /**
     * A nanopublication that template cases can retrieve, such as a template (folder {@code templates/nanopubs}).
     */
    TEMPLATE_NANOPUB

}
