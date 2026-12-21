package com.vantersea.contracts;

import java.util.List;

/** Minimal assertions so generated tests run with plain java. */
public final class TestKit {
    private static int checks;

    private TestKit() {}

    public static int checks() { return checks; }

    public static void eq(String what, long want, long got) {
        checks++;
        if (want != got) throw new AssertionError(what + ": want " + want + " got " + got);
    }

    public static void eq(String what, double want, double got) {
        checks++;
        if (Math.abs(want - got) > 1e-9) throw new AssertionError(what + ": want " + want + " got " + got);
    }

    public static void eq(String what, boolean want, boolean got) {
        checks++;
        if (want != got) throw new AssertionError(what + ": want " + want + " got " + got);
    }

    public static void eq(String what, String want, String got) {
        checks++;
        if (!want.equals(got)) throw new AssertionError(what + ": want " + want + " got " + got);
    }

    public static void eq(String what, List<Long> want, List<Long> got) {
        checks++;
        if (!want.equals(got)) throw new AssertionError(what + ": want " + want + " got " + got);
    }

    public static void fails(String what, Runnable r) {
        checks++;
        try {
            r.run();
        } catch (RuleViolation ex) {
            return;
        }
        throw new AssertionError(what + ": expected a rule violation");
    }
}
