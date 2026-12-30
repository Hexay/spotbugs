package nullnessAnnotations;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class DefaultNonnullParameterSlots {

    static void afterLong(long id, Object value) {
        System.out.println(id + " " + value);
    }

    static void nullAfterLong() {
        afterLong(1L, null);
    }

    class ManyParameters {
        // The outer instance is in slot 1, p32 is in slot 33
        ManyParameters(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8,
                Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16,
                Object p17, Object p18, Object p19, Object p20, Object p21, Object p22, Object p23, Object p24,
                Object p25, Object p26, Object p27, Object p28, Object p29, Object p30, Object p31, Object p32) {
            System.out.println(DefaultNonnullParameterSlots.this + " " + p32);
        }
    }

    void nullInSlot33(Object o) {
        new ManyParameters(o, o, o, o, o, o, o, o, o, o, o, o, o, o, o, o,
                o, o, o, o, o, o, o, o, o, o, o, o, o, o, o, null);
    }

    static void nullCapturedVariable(Object o) {
        final Object captured = null;
        class Local {
            // javac appends a synthetic parameter for the captured variable
            Local(long id, Object value) {
                System.out.println(id + " " + value + " " + captured);
            }
        }
        new Local(1L, o);
    }

    static void nullCapturedInSlot32(Object o) {
        final Object captured = null;
        class Local {
            Local(Object p1, Object p2, Object p3, Object p4, Object p5, Object p6, Object p7, Object p8,
                    Object p9, Object p10, Object p11, Object p12, Object p13, Object p14, Object p15, Object p16,
                    Object p17, Object p18, Object p19, Object p20, Object p21, Object p22, Object p23, Object p24,
                    Object p25, Object p26, Object p27, Object p28, Object p29, Object p30, Object p31) {
                System.out.println(p31 + " " + captured);
            }
        }
        new Local(o, o, o, o, o, o, o, o, o, o, o, o, o, o, o, o,
                o, o, o, o, o, o, o, o, o, o, o, o, o, o, o);
    }
}
