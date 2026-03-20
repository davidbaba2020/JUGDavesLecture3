package com.jugclass.exceptions;

import com.jugclass.Lesson;
import java.io.*;
import java.util.*;

/*
 * ╔══════════════════════════════════════════════════════════════════════════╗
 * ║  MODULE 2 — Exceptions                                                   ║
 * ║                                                                          ║
 * ║  WHY EXCEPTIONS SECOND?                                                  ║
 * ║  Before learning complex data structures and APIs, students need to       ║
 * ║  know HOW Java handles runtime failures. Every subsequent module throws   ║
 * ║  or catches exceptions — understanding them early prevents confusion.     ║
 * ╚══════════════════════════════════════════════════════════════════════════╝
 *
 * LESSON ORDER:
 *   1. Exception Hierarchy             — checked vs unchecked
 *   2. try-catch-finally               — the core syntax
 *   3. throw & throws                  — signalling errors yourself
 *   4. Multi-catch & Exception chaining
 *   5. Custom Exceptions               — domain-specific error types
 */
public class ExceptionsLesson {

    public static final String[] LESSONS = {
        "[Beginner]      The Exception Hierarchy (checked vs unchecked)",
        "[Beginner]      try-catch-finally — catching and cleaning up",
        "[Intermediate]  throw & throws — signalling errors yourself",
        "[Intermediate]  Multi-catch & Exception chaining",
        "[Advanced]      Custom Exceptions — domain-specific error types"
    };

    public static void run(int index) {
        switch (index) {
            case 0 -> lesson1_Hierarchy();
            case 1 -> lesson2_TryCatchFinally();
            case 2 -> lesson3_ThrowThrows();
            case 3 -> lesson4_MultiCatch();
            case 4 -> lesson5_CustomExceptions();
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 1 — The Exception Hierarchy
    // ════════════════════════════════════════════════════════════════
    static void lesson1_Hierarchy() {
        Lesson.header(
            "EXCEPTIONS — Lesson 1: The Exception Hierarchy",
            "Understand how Java classifies exceptions and why it matters."
        );

        Lesson.section("1A — The full hierarchy");
        System.out.println("""
              Throwable
              ├── Error                  (JVM problems — never catch these)
              │     ├── OutOfMemoryError
              │     └── StackOverflowError
              └── Exception              (things programs can handle)
                    ├── RuntimeException (UNCHECKED — compiler does NOT force you to handle)
                    │     ├── NullPointerException
                    │     ├── ArrayIndexOutOfBoundsException
                    │     ├── ClassCastException
                    │     ├── IllegalArgumentException
                    │     └── NumberFormatException
                    └── (checked exceptions — compiler FORCES handling)
                          ├── IOException
                          ├── FileNotFoundException
                          └── SQLException
            """);

        Lesson.note("CHECKED = you MUST declare 'throws X' or wrap in try-catch.");
        Lesson.note("UNCHECKED (RuntimeException) = optional to catch; usually a programming bug.");
        Lesson.note("ERROR = never catch — signals a JVM crash.");

        Lesson.section("1B — Demonstrating common unchecked exceptions");

        // NullPointerException
        try {
            String s = null;
            int len = s.length();   // NPE here
        } catch (NullPointerException e) {
            System.out.println("  NullPointerException caught: calling method on null reference.");
        }

        // NumberFormatException
        try {
            int n = Integer.parseInt("not_a_number");
        } catch (NumberFormatException e) {
            System.out.println("  NumberFormatException: cannot parse 'not_a_number' as int.");
        }

        // ClassCastException
        try {
            Object obj = "I am a String";
            Integer num = (Integer) obj;  // wrong cast
        } catch (ClassCastException e) {
            System.out.println("  ClassCastException: cannot cast String to Integer.");
        }

        // ArithmeticException
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("  ArithmeticException: " + e.getMessage());
        }

        // StackOverflowError — comment out to actually run it; demo by description
        Lesson.section("1C — StackOverflowError (demonstration only — do NOT run)");
        System.out.println("  Caused by infinite recursion, e.g.:");
        System.out.println("    void infinite() { infinite(); }   // calls itself forever");
        System.out.println("  Each call adds a frame to the call stack — eventually it runs out of space.");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 2 — try-catch-finally
    // ════════════════════════════════════════════════════════════════
    static void lesson2_TryCatchFinally() {
        Lesson.header(
            "EXCEPTIONS — Lesson 2: try-catch-finally",
            "Use try-catch-finally to handle errors and guarantee cleanup."
        );

        Lesson.section("2A — Basic try-catch");
        System.out.println("  Syntax:");
        System.out.println("    try {");
        System.out.println("      // code that might throw");
        System.out.println("    } catch (ExceptionType e) {");
        System.out.println("      // handle the exception");
        System.out.println("    }");
        System.out.println();

        String[] userInputs = {"42", "hello", "99", null};
        System.out.println("  Parsing user inputs: " + Arrays.toString(userInputs));
        for (String input : userInputs) {
            try {
                int value = Integer.parseInt(input);
                System.out.println("    OK: parsed " + input + " → " + value);
            } catch (NumberFormatException e) {
                System.out.println("    ERROR: '" + input + "' is not a valid integer.");
            } catch (NullPointerException e) {
                System.out.println("    ERROR: null input — cannot parse null.");
            }
        }

        Lesson.section("2B — finally — runs WHETHER or NOT an exception occurs");
        Lesson.note("'finally' is used for CLEANUP: closing files, DB connections, locks.");
        Lesson.note("It runs even if there is a return statement in try or catch.");
        System.out.println("  Demo with finally:");
        for (int divisor : new int[]{5, 0, 2}) {
            try {
                int result = 100 / divisor;
                System.out.println("    100 / " + divisor + " = " + result);
            } catch (ArithmeticException e) {
                System.out.println("    ERROR: divide by zero with divisor=" + divisor);
            } finally {
                System.out.println("    [finally] always executes — cleanup goes here.");
            }
        }

        Lesson.section("2C — try-with-resources (Java 7+) — automatic close()");
        Lesson.note("Any class implementing AutoCloseable is closed automatically.");
        Lesson.note("Replaces explicit finally{stream.close()} — less code, fewer bugs.");
        System.out.println("  Syntax:");
        System.out.println("    try (ResourceType res = new ResourceType()) {");
        System.out.println("      // use res — it is automatically closed when the block ends");
        System.out.println("    }");
        System.out.println();

        // Demonstrate with a StringReader (implements Closeable)
        try (StringReader reader = new StringReader("Hello jugClass")) {
            char[] buf = new char[14];
            reader.read(buf);
            System.out.println("  Read from resource: " + new String(buf));
            // reader.close() is called automatically here — even if an exception occurs
        } catch (IOException e) {
            System.out.println("  IO error: " + e.getMessage());
        }
        System.out.println("  Resource is now automatically closed.");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 3 — throw & throws
    // ════════════════════════════════════════════════════════════════
    static void lesson3_ThrowThrows() {
        Lesson.header(
            "EXCEPTIONS — Lesson 3: throw & throws",
            "Signal errors from your own code using throw and throws."
        );

        Lesson.section("3A — 'throw' — create and hurl an exception");
        System.out.println("  Syntax:  throw new SomeException(\"message\");");
        System.out.println("  Use it to SIGNAL an error condition in your method.");
        System.out.println();

        // Demonstrate validateAge
        int[] testAges = {25, -1, 200};
        for (int age : testAges) {
            try {
                validateAge(age);
                System.out.println("  Age " + age + " is valid.");
            } catch (IllegalArgumentException e) {
                System.out.println("  Invalid age " + age + ": " + e.getMessage());
            }
        }

        Lesson.section("3B — 'throws' — declaring checked exceptions on a method signature");
        System.out.println("  Syntax:  public void readFile(String path) throws IOException { ... }");
        System.out.println("  'throws' tells CALLERS: this method may throw these checked exceptions.");
        System.out.println("  Callers MUST either catch it or propagate it with their own 'throws'.");
        System.out.println();

        // Demonstrate a method that throws a checked exception
        String[] filenames = {"data.txt", "nonexistent.txt"};
        for (String filename : filenames) {
            try {
                String content = readFileSafely(filename);
                System.out.println("  Read '" + filename + "': " + content);
            } catch (IOException e) {
                System.out.println("  Could not read '" + filename + "': " + e.getMessage());
            }
        }

        Lesson.section("3C — Re-throwing exceptions");
        Lesson.note("Sometimes you catch, log, then re-throw to let the caller handle it.");
        System.out.println("  Example:");
        System.out.println("    catch (IOException e) {");
        System.out.println("      logger.error(\"File failed\", e);");
        System.out.println("      throw e;   // caller handles it");
        System.out.println("    }");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 4 — Multi-catch & Exception Chaining
    // ════════════════════════════════════════════════════════════════
    static void lesson4_MultiCatch() {
        Lesson.header(
            "EXCEPTIONS — Lesson 4: Multi-catch & Exception Chaining",
            "Handle multiple exception types cleanly and preserve root causes."
        );

        Lesson.section("4A — Multi-catch (Java 7+) — one block handles several types");
        System.out.println("  Before Java 7 you needed separate catch blocks for each type.");
        System.out.println("  Now:  catch (IOException | ArithmeticException e) { ... }");
        System.out.println();

        // ── IMPORTANT RULE ────────────────────────────────────────────────────
        // Multi-catch types MUST be unrelated (no subclassing between them).
        // NumberFormatException IS-A IllegalArgumentException, so they CANNOT
        // appear together in one multi-catch block — the compiler rejects it.
        //
        //   WRONG:  catch (NumberFormatException | IllegalArgumentException e)
        //                   ^^^^ subclass of ^^^^  → compile error
        //
        //   CORRECT: list unrelated types, e.g. IOException | ArithmeticException
        //            OR use separate catch blocks ordered specific → general
        // ─────────────────────────────────────────────────────────────────────
        Lesson.note("Multi-catch types must be UNRELATED — no subclassing between them.");
        Lesson.compileError(
            "catch (NumberFormatException | IllegalArgumentException e)",
            "NumberFormatException IS-A IllegalArgumentException — related by subclassing"
        );
        System.out.println();

        // ── Demo 1: valid multi-catch — two UNRELATED exception types ─────────
        System.out.println("  Demo 1 — valid multi-catch (IOException | ArithmeticException):");
        Object[] ops = { "10/2", "10/0", "file" };   // simulate mixed operations
        for (Object op : ops) {
            try {
                if (op.equals("10/0"))  throw new ArithmeticException("/ by zero");
                if (op.equals("file"))  throw new java.io.IOException("file not found");
                System.out.println("    OK: " + op);
            } catch (ArithmeticException | java.io.IOException e) {
                // ArithmeticException and IOException are UNRELATED → valid multi-catch
                System.out.println("    Multi-catch [" + e.getClass().getSimpleName() + "]: " + e.getMessage());
            }
        }

        // ── Demo 2: when types ARE related, use ordered separate catch blocks ──
        System.out.println("\n  Demo 2 — related types need ORDERED separate catch blocks:");
        System.out.println("    (specific NumberFormatException BEFORE general IllegalArgumentException)");
        String[] inputs = {"123", "abc", "-5", null};
        for (String s : inputs) {
            try {
                int val = parseAndValidate(s);
                System.out.println("    OK: " + val);
            } catch (NumberFormatException e) {
                // Caught FIRST — most specific subclass
                System.out.println("    NumberFormatException (specific): " + e.getMessage());
            } catch (IllegalArgumentException e) {
                // Caught SECOND — more general superclass
                System.out.println("    IllegalArgumentException (general): " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("    NullPointerException: input was null");
            }
        }

        Lesson.section("4B — Exception chaining — preserving the root cause");
        Lesson.note("When you catch exception A and throw exception B, attach A as the CAUSE.");
        Lesson.note("This preserves the full diagnostic chain — crucial for debugging.");
        System.out.println("  Syntax: throw new ServiceException(\"msg\", originalException);");
        System.out.println();

        try {
            loadConfig("missing.properties");
        } catch (RuntimeException e) {
            System.out.println("  Caught: " + e.getMessage());
            System.out.println("  Caused by: " + e.getCause().getClass().getSimpleName()
                             + " — " + e.getCause().getMessage());
        }

        Lesson.section("4C — Exception ordering in catch blocks (important!)");
        Lesson.note("Always catch MORE SPECIFIC types BEFORE more general types.");
        Lesson.note("'catch (Exception e)' catches EVERYTHING — put it LAST.");
        System.out.println("  Correct order:");
        System.out.println("    catch (FileNotFoundException e) { ... }  // specific");
        System.out.println("    catch (IOException e)           { ... }  // general");
        System.out.println("    catch (Exception e)             { ... }  // most general — last");
        Lesson.compileError("catch (Exception e) BEFORE catch (IOException e)",
                            "Unreachable catch block — IOException is a subclass of Exception");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 5 — Custom Exceptions
    // ════════════════════════════════════════════════════════════════
    static void lesson5_CustomExceptions() {
        Lesson.header(
            "EXCEPTIONS — Lesson 5: Custom Exceptions",
            "Create domain-specific exception types to make errors self-documenting."
        );

        Lesson.note("Custom exceptions make your API's error conditions explicit and readable.");
        Lesson.note("Rule: extend RuntimeException for unchecked; extend Exception for checked.");

        Lesson.section("5A — Custom unchecked exception: InsufficientFundsException");
        System.out.println("  Simulating a bank account withdrawal:");
        BankAccount account = new BankAccount("Alice", 500.00);
        double[] withdrawals = {200.00, 400.00, 50.00};
        for (double amount : withdrawals) {
            try {
                account.withdraw(amount);
                System.out.printf("  Withdrew $%.2f — Balance: $%.2f%n", amount, account.getBalance());
            } catch (InsufficientFundsException e) {
                System.out.printf("  DENIED $%.2f — %s%n", amount, e.getMessage());
            }
        }

        Lesson.section("5B — Custom checked exception: InvalidStudentException");
        Lesson.note("Checked exceptions force callers to handle them — good for business rules.");
        String[][] students = {
            {"Alice", "22"},
            {"", "19"},
            {"Bob", "-5"},
            {"Carol", "abc"}
        };
        for (String[] s : students) {
            try {
                Student student = Student.create(s[0], s[1]);
                System.out.println("  Enrolled: " + student);
            } catch (InvalidStudentException e) {
                System.out.println("  Enrollment rejected: " + e.getMessage());
            }
        }

        Lesson.section("5C — Exception hierarchy for a custom domain");
        System.out.println("  A well-structured exception hierarchy:");
        System.out.println("    AppException                    ← base for all app exceptions");
        System.out.println("    ├── DatabaseException           ← DB-related");
        System.out.println("    │     └── ConnectionException   ← can't connect");
        System.out.println("    └── ValidationException         ← input errors");
        System.out.println("          ├── InvalidStudentException");
        System.out.println("          └── InsufficientFundsException");
        Lesson.note("Hierarchy lets callers catch at the right granularity.");
    }

    // ── Helpers / inner types used by lessons ────────────────────────────────

    static void validateAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Age must be 0-150, got: " + age);
        }
    }

    static String readFileSafely(String name) throws IOException {
        if (name.equals("data.txt")) return "(simulated file content)";
        throw new FileNotFoundException("File not found: " + name);
    }

    static int parseAndValidate(String s) {
        int val = Integer.parseInt(s);  // throws NumberFormatException or NPE
        if (val < 0) throw new IllegalArgumentException("Value must be non-negative: " + val);
        return val;
    }

    static void loadConfig(String filename) {
        try {
            throw new FileNotFoundException("Cannot open: " + filename);
        } catch (FileNotFoundException e) {
            // Wrap the checked exception in a RuntimeException, preserving cause
            throw new RuntimeException("Configuration failed — service cannot start", e);
        }
    }

    // ── Custom exception classes ─────────────────────────────────────────────

    static class InsufficientFundsException extends RuntimeException {
        private final double shortfall;
        InsufficientFundsException(double shortfall) {
            super(String.format("Insufficient funds — short by $%.2f", shortfall));
            this.shortfall = shortfall;
        }
        double getShortfall() { return shortfall; }
    }

    static class InvalidStudentException extends Exception {
        InvalidStudentException(String message) { super(message); }
    }

    static class BankAccount {
        private final String owner;
        private double balance;
        BankAccount(String owner, double balance) {
            this.owner = owner; this.balance = balance;
        }
        void withdraw(double amount) {
            if (amount > balance) throw new InsufficientFundsException(amount - balance);
            balance -= amount;
        }
        double getBalance() { return balance; }
    }

    static class Student {
        private final String name;
        private final int age;
        Student(String name, int age) { this.name = name; this.age = age; }
        // Factory method — throws checked exception on bad input
        static Student create(String name, String ageStr) throws InvalidStudentException {
            if (name == null || name.isBlank())
                throw new InvalidStudentException("Name cannot be empty");
            int age;
            try { age = Integer.parseInt(ageStr); }
            catch (NumberFormatException e) {
                throw new InvalidStudentException("Age must be a number, got: " + ageStr);
            }
            if (age < 0 || age > 120)
                throw new InvalidStudentException("Age out of range: " + age);
            return new Student(name, age);
        }
        @Override public String toString() { return name + " (age " + age + ")"; }
    }
}
