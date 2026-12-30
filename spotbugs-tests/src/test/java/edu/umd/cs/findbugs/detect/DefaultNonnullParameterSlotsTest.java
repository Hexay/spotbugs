package edu.umd.cs.findbugs.detect;

import org.junit.jupiter.api.Test;

import edu.umd.cs.findbugs.AbstractIntegrationTest;

class DefaultNonnullParameterSlotsTest extends AbstractIntegrationTest {
    private static final String BUG_TYPE = "NP_NONNULL_PARAM_VIOLATION";
    private static final String CLASS_NAME = "DefaultNonnullParameterSlots";

    @Test
    void onlySyntheticParametersAreExcludedFromTheDefaultAnnotation() {
        performAnalysis("nullnessAnnotations/DefaultNonnullParameterSlots.class",
                "nullnessAnnotations/DefaultNonnullParameterSlots$ManyParameters.class",
                "nullnessAnnotations/DefaultNonnullParameterSlots$1Local.class",
                "nullnessAnnotations/DefaultNonnullParameterSlots$2Local.class");

        assertBugInMethod(BUG_TYPE, CLASS_NAME, "nullAfterLong");
        assertBugInMethod(BUG_TYPE, CLASS_NAME, "nullInSlot33");
        assertNoBugInMethod(BUG_TYPE, CLASS_NAME, "nullCapturedVariable");
        assertNoBugInMethod(BUG_TYPE, CLASS_NAME, "nullCapturedInSlot32");
        assertBugTypeCount(BUG_TYPE, 2);
    }
}
