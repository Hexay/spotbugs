package edu.umd.cs.findbugs.detect;

import org.junit.jupiter.api.Test;

import edu.umd.cs.findbugs.AbstractIntegrationTest;

class UselessFloatArrayTest extends AbstractIntegrationTest {
    private static final String BUG_TYPE = "UC_USELESS_OBJECT";

    @Test
    void onlyUnusedFloatArraysAreUseless() {
        performAnalysis("UselessFloatArray.class");

        assertBugInMethod(BUG_TYPE, "UselessFloatArray", "onlyWritten");
        assertBugInMethod(BUG_TYPE, "UselessFloatArray", "readBackIntoItself");
        assertBugTypeCount(BUG_TYPE, 2);
    }
}
