package com.jugclass;

/*
 * ╔══════════════════════════════════════════════════════════════════════════╗
 * ║                jugClass — Java University Group Class                    ║
 * ║                  Interactive Teaching Console App                        ║
 * ╠══════════════════════════════════════════════════════════════════════════╣
 * ║                                                                          ║
 * ║  Learning Path (recommended order):                                      ║
 * ║                                                                          ║
 * ║   MODULE 1 — Arrays          (foundation of all data structures)         ║
 * ║   MODULE 2 — Exceptions      (writing robust, error-safe code)           ║
 * ║   MODULE 3 — Generics        (type-safe code that works with any type)   ║
 * ║   MODULE 4 — Collections     (JCF: List, Set, Map, Queue and more)       ║
 * ║   MODULE 5 — Functional      (lambdas, method refs, functional ifaces)   ║
 * ║   MODULE 6 — Streams         (declarative data pipelines)                ║
 * ║                                                                          ║
 * ║  HOW TO RUN IN IntelliJ:                                                 ║
 * ║    Right-click Main.java → Run 'Main.main()'                             ║
 * ║                                                                          ║
 * ║  HOW TO RUN FROM TERMINAL:                                               ║
 * ║    mvn exec:java                   (run directly)                        ║
 * ║    mvn package && java -jar target/jugClass.jar  (run packaged jar)      ║
 * ║    mvn test                        (run all JUnit tests)                 ║
 * ╚══════════════════════════════════════════════════════════════════════════╝
 */

import com.jugclass.arrays.ArraysLesson;
import com.jugclass.exceptions.ExceptionsLesson;
import com.jugclass.generics.GenericsLesson;
import com.jugclass.collections.CollectionsLesson;
import com.jugclass.functional.FunctionalLesson;
import com.jugclass.streams.StreamsLesson;

import java.util.Scanner;

public class Main {

    // Divider used in all lesson headers — centralised so it's easy to change
    public static final String DIVIDER =
        "══════════════════════════════════════════════════════════════";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("\n" + DIVIDER);
        System.out.println("  Welcome to jugClass — Java Teaching Console");
        System.out.println("  Work through the modules in order for best results.");
        System.out.println(DIVIDER);

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> runModuleMenu(scanner, "ARRAYS",      ArraysLesson.LESSONS,      ArraysLesson::run);
                case "2" -> runModuleMenu(scanner, "EXCEPTIONS",  ExceptionsLesson.LESSONS,  ExceptionsLesson::run);
                case "3" -> runModuleMenu(scanner, "GENERICS",    GenericsLesson.LESSONS,    GenericsLesson::run);
                case "4" -> runModuleMenu(scanner, "COLLECTIONS", CollectionsLesson.LESSONS, CollectionsLesson::run);
                case "5" -> runModuleMenu(scanner, "FUNCTIONAL",  FunctionalLesson.LESSONS,  FunctionalLesson::run);
                case "6" -> runModuleMenu(scanner, "STREAMS",     StreamsLesson.LESSONS,     StreamsLesson::run);
                case "0" -> { System.out.println("\n  Thanks for using jugClass. Keep coding! ☕\n"); running = false; }
                default  -> System.out.println("\n  ⚠  Please enter a number from the menu.\n");
            }
        }
        scanner.close();
    }

    // ── Reusable per-module sub-menu ─────────────────────────────────────────
    // Each module passes its own String[] lesson titles and a runner function.
    // This avoids copy-pasting identical menu logic six times.
    private static void runModuleMenu(Scanner sc, String moduleName,
                                      String[] lessons, LessonRunner runner) {
        boolean inModule = true;
        while (inModule) {
            System.out.println("\n" + DIVIDER);
            System.out.println("  MODULE: " + moduleName);
            System.out.println(DIVIDER);
            for (int i = 0; i < lessons.length; i++) {
                System.out.printf("  %2d.  %s%n", i + 1, lessons[i]);
            }
            System.out.println("   0.  ← Back to main menu");
            System.out.print("\n  Choose a lesson: ");

            String input = sc.nextLine().trim();
            if (input.equals("0")) {
                inModule = false;
            } else {
                try {
                    int idx = Integer.parseInt(input) - 1;
                    if (idx >= 0 && idx < lessons.length) {
                        System.out.println();
                        runner.run(idx);
                        System.out.println("\n  ↵  Press ENTER to continue...");
                        sc.nextLine();
                    } else {
                        System.out.println("  ⚠  Number out of range.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("  ⚠  Please enter a valid number.");
                }
            }
        }
    }

    // ── Main menu print ──────────────────────────────────────────────────────
    private static void printMainMenu() {
        System.out.println("\n" + DIVIDER);
        System.out.println("  MAIN MENU — Choose a Module");
        System.out.println(DIVIDER);
        System.out.println("  1.  Arrays          (start here — foundation of all data structures)");
        System.out.println("  2.  Exceptions      (write crash-proof code)");
        System.out.println("  3.  Generics        (type parameters, bounds, wildcards)");
        System.out.println("  4.  Collections     (List, Set, Map, Queue & more)");
        System.out.println("  5.  Functional      (lambdas, method refs, functional interfaces)");
        System.out.println("  6.  Streams         (declarative data pipelines)");
        System.out.println("  0.  Exit");
        System.out.print("\n  Enter choice: ");
    }

    // ── Functional interface for the lesson runner (used above) ──────────────
    // A FunctionalInterface with one method: run(int lessonIndex)
    @FunctionalInterface
    public interface LessonRunner {
        void run(int lessonIndex);
    }
}
