package edu.umd.cs.findbugs.detect;

import org.junit.jupiter.api.Test;

import edu.umd.cs.findbugs.AbstractIntegrationTest;

class ServletRequestParameterTest extends AbstractIntegrationTest {
    private static final String CLASS_NAME = "ServletRequestParameter";

    @Test
    void parametersOfServletRequestAreTainted() {
        performAnalysis("xss/ServletRequestParameter.class");

        assertBugInMethod("XSS_REQUEST_PARAMETER_TO_SERVLET_WRITER", CLASS_NAME, "servletWriter");
        assertBugInMethod("HRS_REQUEST_PARAMETER_TO_HTTP_HEADER", CLASS_NAME, "httpHeader");
        assertBugInMethod("PT_ABSOLUTE_PATH_TRAVERSAL", CLASS_NAME, "path");

        assertBugTypeCount("XSS_REQUEST_PARAMETER_TO_SERVLET_WRITER", 1);
        assertBugTypeCount("HRS_REQUEST_PARAMETER_TO_HTTP_HEADER", 1);
        assertBugTypeCount("PT_ABSOLUTE_PATH_TRAVERSAL", 1);
        assertNoBugType("PT_RELATIVE_PATH_TRAVERSAL");
    }
}
