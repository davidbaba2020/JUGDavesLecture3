package com.jugclass;

/*
 * ─────────────────────────────────────────────────────────────────────────
 *  Lesson — shared printing utilities used by every module.
 *
 *  Keeping output formatting in one place means we can change the style of
 *  ALL lessons by editing just this file — a real-world use of DRY
 *  (Don't Repeat Yourself) principle.
 * ─────────────────────────────────────────────────────────────────────────
 */
public class Lesson {

    private static final String THICK = "══════════════════════════════════════════════════════════════";
    private static final String THIN  = "──────────────────────────────────────────────────────────────";

    /** Prints a bold lesson header with title and learning objective. */
    public static void header(String title, String objective) {
        System.out.println(THICK);
        System.out.println("  " + title);
        System.out.println(THIN);
        System.out.println("  OBJECTIVE: " + objective);
        System.out.println(THICK);
        System.out.println();
    }

    /** Prints a sub-section heading inside a lesson. */
    public static void section(String label) {
        System.out.println("\n" + THIN);
        System.out.println("  ▶  " + label);
        System.out.println(THIN);
    }

    /** Prints a single concept note — use to emphasise key ideas. */
    public static void note(String text) {
        System.out.println("  💡 NOTE: " + text);
    }

    /** Prints a compile-error explanation (for commented-out code demos). */
    public static void compileError(String code, String reason) {
        System.out.println("  ✗  Would NOT compile: " + code);
        System.out.println("     Reason: " + reason);
    }

    /** Prints a labelled output line for clear reading during live demos. */
    public static void out(String label, Object value) {
        System.out.printf("     %-30s → %s%n", label, value);
    }

    /** Prints a blank separator line. */
    public static void blank() {
        System.out.println();
    }
}
