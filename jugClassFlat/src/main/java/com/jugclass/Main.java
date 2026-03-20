package com.jugclass;

/*
 * ╔══════════════════════════════════════════════════════════════════════════════╗
 * ║   jugClass — FLAT VERSION                                                    ║
 * ║   All teaching examples are in this single file.                             ║
 * ║                                                                              ║
 * ║   HOW TO USE IN CLASS:                                                       ║
 * ║     1. In main() below, UNCOMMENT the runXxx() call you want to demo.        ║
 * ║     2. Comment out all others so only one runs at a time.                    ║
 * ║     3. Right-click Main.java → Run 'Main.main()'                             ║
 * ║                                                                              ║
 * ║   TEACHING ORDER (do not skip — each module builds on the previous):         ║
 * ║     MODULE 1 — Arrays          runArrays()       line ~90                    ║
 * ║     MODULE 2 — Exceptions      runExceptions()   line ~230                   ║
 * ║     MODULE 3 — Generics        runGenerics()     line ~390                   ║
 * ║     MODULE 4 — Collections     runCollections()  line ~560                   ║
 * ║     MODULE 5 — Functional      runFunctional()   line ~740                   ║
 * ║     MODULE 6 — Streams         runStreams()       line ~930                   ║
 * ╚══════════════════════════════════════════════════════════════════════════════╝
 */

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {

    // ═══════════════════════════════════════════════════════════════════════
    //  ENTRY POINT — uncomment ONE runXxx() call at a time for your lecture
    // ═══════════════════════════════════════════════════════════════════════
    public static void main(String[] args) {

        runArrays();          // MODULE 1 — start here

//        runExceptions();    // MODULE 2 — uncomment when ready
//        runGenerics();      // MODULE 3
//        runCollections();   // MODULE 4
//        runFunctional();    // MODULE 5
//        runStreams();        // MODULE 6
    }

    // ─────────────────────────────────────────────────────────────────────
    //  Shared print helpers (used by every module)
    // ─────────────────────────────────────────────────────────────────────
    static void header(String title) {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.printf( "║  %-56s║%n", title);
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }

    static void section(String label) {
        System.out.println("\n  ── " + label + " ──");
    }

    static void note(String text) {
        System.out.println("  💡 " + text);
    }

    static void out(String label, Object value) {
        System.out.printf("     %-30s → %s%n", label, value);
    }

    static void compileError(String code, String reason) {
        System.out.println("  ✗  Would NOT compile: " + code);
        System.out.println("     Reason: " + reason);
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // ░░░░░░░░░░░░░░░░░░░░  MODULE 1 — ARRAYS  ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
    // ═══════════════════════════════════════════════════════════════════════════
    //
    //  WHY FIRST?  Arrays are the simplest data structure in Java. Every
    //  higher-level structure (ArrayList, HashMap, Stream) is built on top of
    //  arrays internally. This module builds the mental model for everything else.
    //
    //  TOPICS COVERED (work through each section in order):
    //    1A — Declaration & default values
    //    1B — Traversal: classic for, for-each, forEach lambda
    //    1C — Arrays utility class: sort, binarySearch, fill, copyOf
    //    1D — Pass-by-reference: methods can mutate arrays
    //    1E — Multidimensional arrays (2D grids)
    //    1F — Common algorithms: reverse, rotate, two-sum, second-largest
    //
    //  TO RUN:  ensure main() calls runArrays() and everything else is commented.
    // ═══════════════════════════════════════════════════════════════════════════
    static void runArrays() {
        header("MODULE 1 — ARRAYS");

        // ──────────────────────────────────────────────────────────
        // 1A. DECLARATION & INITIALISATION
        //
        // Three ways to create an array:
        //   Way 1: allocate with new — all elements default to 0 / false / null
        //   Way 2: array literal     — size inferred from values
        //   Way 3: new int[]{...}    — anonymous array, useful as method argument
        // ──────────────────────────────────────────────────────────
        section("1A — Declaration & Initialisation");

        int[] scores  = new int[5];               // Way 1: all zeros
        int[] primes  = {2, 3, 5, 7, 11};         // Way 2: literal
        int[] anon    = new int[]{10, 20, 30};     // Way 3: anonymous

        System.out.println("  new int[5]   : " + Arrays.toString(scores));
        System.out.println("  {2,3,5,7,11} : " + Arrays.toString(primes));
        System.out.println("  new int[]{..}: " + Arrays.toString(anon));

        // Default values for other types
        boolean[] flags  = new boolean[3];   // false
        String[]  names  = new String[3];    // null
        System.out.println("  boolean[3]   : " + Arrays.toString(flags));
        System.out.println("  String[3]    : " + Arrays.toString(names) + "  ← null = no object yet");

        // length is a FIELD, not a method
        note("Use primes.length  NOT  primes.length()");
        out("primes.length", primes.length);

        // Accessing an invalid index → ArrayIndexOutOfBoundsException
        try {
            int bad = scores[10];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("  ✓ Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        // ──────────────────────────────────────────────────────────
        // 1B. TRAVERSAL — three loop styles
        //
        // Classic for-loop  → use when you need the INDEX
        // Enhanced for-each → use when you only need the VALUE
        // forEach lambda    → modern style, cannot break out early
        // ──────────────────────────────────────────────────────────
        section("1B — Traversal (three styles)");

        int[] data = {10, 30, 50, 70, 90};

        System.out.print("  Classic for (index visible): ");
        for (int i = 0; i < data.length; i++) {
            System.out.print("[" + i + "]=" + data[i] + " ");
        }
        System.out.println();

        System.out.print("  Enhanced for-each (value only): ");
        for (int val : data) {
            System.out.print(val + " ");
        }
        System.out.println();

        System.out.print("  forEach lambda: ");
        Arrays.stream(data).forEach(v -> System.out.print(v + " "));
        System.out.println();

        // Writing elements — must use classic for-loop
        int[] marks = {55, 42, 78, 91, 60};
        System.out.println("  Before +5 bonus: " + Arrays.toString(marks));
        for (int i = 0; i < marks.length; i++) marks[i] += 5;
        System.out.println("  After  +5 bonus: " + Arrays.toString(marks));

        // ──────────────────────────────────────────────────────────
        // 1C. ARRAYS UTILITY CLASS
        //
        // Arrays.sort()         → O(n log n), sorts IN PLACE
        // Arrays.binarySearch() → O(log n),  ARRAY MUST BE SORTED FIRST
        // Arrays.fill()         → fill all or a range with one value
        // Arrays.copyOf()       → real copy — changes won't affect original
        // Arrays.equals()       → compare content (== compares references)
        // ──────────────────────────────────────────────────────────
        section("1C — Arrays Utility Class");

        int[] nums = {64, 25, 12, 22, 11};
        System.out.println("  Before sort:    " + Arrays.toString(nums));
        Arrays.sort(nums);
        System.out.println("  After  sort:    " + Arrays.toString(nums));

        int idx = Arrays.binarySearch(nums, 22);
        System.out.println("  binarySearch(22) → index " + idx);
        note("binarySearch returns a NEGATIVE number if element not found");

        int[] filled = new int[6];
        Arrays.fill(filled, 7);
        System.out.println("  fill(arr, 7):   " + Arrays.toString(filled));
        Arrays.fill(filled, 2, 5, 99);       // fill index 2..4
        System.out.println("  fill(2,5,99):   " + Arrays.toString(filled));

        int[] orig = {1, 2, 3};
        int[] copy = Arrays.copyOf(orig, orig.length);
        copy[0] = 99;
        System.out.println("  orig after copy[0]=99: " + Arrays.toString(orig) + "  ← unchanged");
        System.out.println("  copy:                  " + Arrays.toString(copy));
        System.out.println("  orig == copy  : " + (orig == copy));            // false — different objects
        System.out.println("  Arrays.equals : " + Arrays.equals(new int[]{1,2,3}, copy)); // false

        // ──────────────────────────────────────────────────────────
        // 1D. PASS BY REFERENCE
        //
        // Arrays are OBJECTS. Passing an array to a method passes
        // a REFERENCE — the method works on the SAME array.
        // ──────────────────────────────────────────────────────────
        section("1D — Arrays are Pass-by-Reference");

        note("When you pass an array to a method, the method gets the SAME array.");
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("  Before doubleAll(): " + Arrays.toString(arr));
        doubleAll(arr);
        System.out.println("  After  doubleAll(): " + Arrays.toString(arr));

        // ──────────────────────────────────────────────────────────
        // 1E. MULTIDIMENSIONAL ARRAYS
        //
        // int[rows][cols] — an "array of arrays"
        // Access: matrix[row][col]  — row first, column second
        // ──────────────────────────────────────────────────────────
        section("1E — Multidimensional (2D) Arrays");

        int[][] matrix = {
            {1,  2,  3,  4},
            {5,  6,  7,  8},
            {9, 10, 11, 12}
        };
        note("matrix[row][col] — ROW first, COLUMN second");
        out("matrix[0][0]", matrix[0][0]);
        out("matrix[1][2]", matrix[1][2]);
        out("matrix[2][3]", matrix[2][3]);
        System.out.println("  Rows:    " + matrix.length);
        System.out.println("  Cols:    " + matrix[0].length);
        System.out.println("  Grid:");
        for (int[] row : matrix) {
            System.out.print("    ");
            for (int v : row) System.out.printf("%4d", v);
            System.out.println();
        }
        int total = 0;
        for (int[] row : matrix) for (int v : row) total += v;
        System.out.println("  Sum of all elements: " + total);

        // ──────────────────────────────────────────────────────────
        // 1F. COMMON ALGORITHMS
        //
        // These appear constantly in coding interviews and real code:
        //   Reverse    — two-pointer swap
        //   Rotate     — reverse trick (3 reverses = 1 rotation)
        //   Two-Sum    — find two indices that add to a target
        //   Second max — single pass, track top two values
        // ──────────────────────────────────────────────────────────
        section("1F — Common Algorithms");

        // Reverse
        int[] rev = {1, 2, 3, 4, 5, 6};
        System.out.println("  Original:        " + Arrays.toString(rev));
        reverseInPlace(rev);
        System.out.println("  Reversed:        " + Arrays.toString(rev));

        // Rotate right by k
        int[] rot = {1, 2, 3, 4, 5, 6, 7};
        rotateRight(rot, 3);
        System.out.println("  Rotated right 3: " + Arrays.toString(rot));

        // Two-sum
        int[] ts = {2, 7, 11, 15};
        int[] result = twoSum(ts, 9);
        System.out.println("  twoSum({2,7,11,15}, 9): indices [" + result[0] + "," + result[1] + "]");

        // Second largest
        int[] sample = {12, 35, 1, 10, 34, 1};
        System.out.println("  secondLargest({12,35,1,10,34,1}): " + secondLargest(sample));
    }

    // ── Array helper methods ────────────────────────────────────────────────
    static void doubleAll(int[] arr)          { for (int i = 0; i < arr.length; i++) arr[i] *= 2; }
    static void reverseInPlace(int[] arr)     { int l=0,r=arr.length-1; while(l<r){int t=arr[l];arr[l++]=arr[r];arr[r--]=t;} }
    static void rotateRight(int[] arr, int k) { int n=arr.length; k%=n; rev(arr,0,n-1); rev(arr,0,k-1); rev(arr,k,n-1); }
    static void rev(int[] a, int l, int r)    { while(l<r){int t=a[l];a[l++]=a[r];a[r--]=t;} }
    static int[] twoSum(int[] nums, int target) {
        for (int i=0;i<nums.length;i++) for(int j=i+1;j<nums.length;j++) if(nums[i]+nums[j]==target) return new int[]{i,j};
        return null;
    }
    static int secondLargest(int[] a) {
        int first=Integer.MIN_VALUE, second=Integer.MIN_VALUE;
        for(int v:a){if(v>first){second=first;first=v;}else if(v>second&&v!=first)second=v;}
        return second;
    }


    // ═══════════════════════════════════════════════════════════════════════════
    // ░░░░░░░░░░░░░░░░░░░░  MODULE 2 — EXCEPTIONS  ░░░░░░░░░░░░░░░░░░░░░░░░░░░░
    // ═══════════════════════════════════════════════════════════════════════════
    //
    //  WHY SECOND?  Before tackling complex APIs, students must understand
    //  how Java handles runtime failures. Every subsequent module throws or
    //  catches exceptions — seeing them early prevents confusion later.
    //
    //  TOPICS COVERED:
    //    2A — The exception hierarchy (checked vs unchecked vs Error)
    //    2B — try-catch-finally basics
    //    2C — try-with-resources (Java 7+)
    //    2D — throw & throws — signalling your own errors
    //    2E — Multi-catch (Java 7+) and the subclass rule
    //    2F — Exception chaining — preserving root cause
    //    2G — Custom exceptions
    //
    //  TO RUN:  comment out runArrays(), uncomment runExceptions() in main().
    // ═══════════════════════════════════════════════════════════════════════════
    static void runExceptions() {
        header("MODULE 2 — EXCEPTIONS");

        // ──────────────────────────────────────────────────────────
        // 2A. THE EXCEPTION HIERARCHY
        //
        // Throwable
        //   ├── Error               ← JVM failure, NEVER catch
        //   └── Exception
        //         ├── RuntimeException (UNCHECKED — optional to handle)
        //         │     ├── NullPointerException
        //         │     ├── ArrayIndexOutOfBoundsException
        //         │     ├── ClassCastException
        //         │     ├── IllegalArgumentException
        //         │     │     └── NumberFormatException  ← subclass of IAE!
        //         │     └── ArithmeticException
        //         └── (checked — compiler FORCES you to handle)
        //               ├── IOException
        //               └── FileNotFoundException  ← subclass of IOException
        // ──────────────────────────────────────────────────────────
        section("2A — Exception Hierarchy");

        note("CHECKED   = compiler forces you to handle it (IOException, SQLException)");
        note("UNCHECKED = RuntimeException subclasses, usually a programming bug");
        note("ERROR     = JVM-level crash (OutOfMemoryError), NEVER catch");

        // Common unchecked exceptions demonstrated live:
        try { String s = null; s.length(); } catch (NullPointerException e)    { System.out.println("  NPE caught: calling method on null"); }
        try { Integer.parseInt("abc");      } catch (NumberFormatException e)   { System.out.println("  NFE caught: 'abc' is not a number"); }
        try { Object o="str"; Integer i=(Integer)o; } catch (ClassCastException e) { System.out.println("  CCE caught: cannot cast String to Integer"); }
        try { int r = 10/0;                 } catch (ArithmeticException e)     { System.out.println("  AE  caught: " + e.getMessage()); }

        // ──────────────────────────────────────────────────────────
        // 2B. try-catch-finally
        //
        // finally ALWAYS runs — even if there is a return in try or catch.
        // Use it for cleanup: close files, release DB connections, free locks.
        // ──────────────────────────────────────────────────────────
        section("2B — try-catch-finally");

        note("'finally' runs whether an exception occurred or not.");
        for (int divisor : new int[]{5, 0, 2}) {
            try {
                int result = 100 / divisor;
                System.out.println("  100 / " + divisor + " = " + result);
            } catch (ArithmeticException e) {
                System.out.println("  ERROR: divide by zero (divisor=" + divisor + ")");
            } finally {
                System.out.println("  [finally] cleanup runs here regardless");
            }
        }

        // ──────────────────────────────────────────────────────────
        // 2C. try-with-resources (Java 7+)
        //
        // Any class implementing AutoCloseable is closed automatically
        // when the try block exits — even if an exception occurs.
        // Eliminates the need for an explicit finally { resource.close(); }
        // ──────────────────────────────────────────────────────────
        section("2C — try-with-resources");

        note("Resource is closed automatically — no need for finally { close(); }");
        System.out.println("  Syntax:");
        System.out.println("    try (FileReader r = new FileReader(\"file.txt\")) {");
        System.out.println("        // use r — automatically closed when block ends");
        System.out.println("    }");

        try (java.io.StringReader reader = new java.io.StringReader("Hello jugClass")) {
            char[] buf = new char[14];
            reader.read(buf);
            System.out.println("  Read: " + new String(buf));
        } catch (java.io.IOException e) {
            System.out.println("  IO Error: " + e.getMessage());
        }

        // ──────────────────────────────────────────────────────────
        // 2D. throw & throws
        //
        // throw  — creates and hurls an exception from your code
        // throws — declares on a method signature that it MAY throw a
        //          CHECKED exception; callers must handle or propagate it
        // ──────────────────────────────────────────────────────────
        section("2D — throw & throws");

        note("'throw new X()' fires an exception from your own code.");
        note("'throws X' on the method signature warns callers about checked exceptions.");

        int[] testAges = {25, -1, 200};
        for (int age : testAges) {
            try {
                validateAge(age);
                System.out.println("  Age " + age + " — valid");
            } catch (IllegalArgumentException e) {
                System.out.println("  Age " + age + " — rejected: " + e.getMessage());
            }
        }

        // ──────────────────────────────────────────────────────────
        // 2E. Multi-catch (Java 7+) and the subclass rule
        //
        // RULE: types in a multi-catch must be UNRELATED — no
        // subclassing between them.
        //
        // WRONG:  catch (NumberFormatException | IllegalArgumentException e)
        //         NumberFormatException IS-A IllegalArgumentException → compile error
        //
        // CORRECT: use unrelated types, OR use ordered separate blocks
        // ──────────────────────────────────────────────────────────
        section("2E — Multi-catch & the subclass rule");

        compileError("catch (NumberFormatException | IllegalArgumentException e)",
                     "NFE is a subclass of IAE — types must be UNRELATED");

        // Valid multi-catch — ArithmeticException and IOException are unrelated
        System.out.println("\n  Valid multi-catch (unrelated types):");
        for (String op : new String[]{"ok", "divzero", "ioerr"}) {
            try {
                if (op.equals("divzero")) throw new ArithmeticException("/ by zero");
                if (op.equals("ioerr"))  throw new java.io.IOException("file missing");
                System.out.println("    OK: " + op);
            } catch (ArithmeticException | java.io.IOException e) {
                System.out.println("    Multi-catch [" + e.getClass().getSimpleName() + "]: " + e.getMessage());
            }
        }

        // Related types — separate ordered blocks (specific → general)
        System.out.println("\n  Related types — separate ordered blocks (specific first):");
        for (String s : new String[]{"123", "abc", "-5", null}) {
            try {
                int v = Integer.parseInt(s);          // may throw NFE or NPE
                if (v < 0) throw new IllegalArgumentException("negative: " + v);
                System.out.println("    OK: " + v);
            } catch (NumberFormatException e) {
                System.out.println("    NFE (specific): " + e.getMessage());  // catches FIRST
            } catch (IllegalArgumentException e) {
                System.out.println("    IAE (general):  " + e.getMessage());  // catches SECOND
            } catch (NullPointerException e) {
                System.out.println("    NPE: input was null");
            }
        }

        // ──────────────────────────────────────────────────────────
        // 2F. Exception chaining
        //
        // When you catch exception A and throw exception B, attach A
        // as the CAUSE so the full diagnostic trail is preserved.
        // new RuntimeException("msg", originalException)
        // ──────────────────────────────────────────────────────────
        section("2F — Exception chaining (preserving root cause)");

        note("Always attach the original exception as the cause — vital for debugging.");
        try {
            loadConfig("missing.properties");
        } catch (RuntimeException e) {
            System.out.println("  Caught:     " + e.getMessage());
            System.out.println("  Caused by:  " + e.getCause().getClass().getSimpleName()
                             + " — " + e.getCause().getMessage());
        }

        // ──────────────────────────────────────────────────────────
        // 2G. Custom exceptions
        //
        // Extend RuntimeException for unchecked (caller decides to catch).
        // Extend Exception for checked (caller MUST handle).
        // Custom exceptions make your API's error conditions self-documenting.
        // ──────────────────────────────────────────────────────────
        section("2G — Custom Exceptions");

        note("Custom exceptions make error conditions explicit and readable.");
        BankAccount account = new BankAccount("Alice", 500.00);
        for (double amount : new double[]{200.00, 400.00, 50.00}) {
            try {
                account.withdraw(amount);
                System.out.printf("  Withdrew $%.2f — Balance: $%.2f%n", amount, account.balance);
            } catch (InsufficientFundsException e) {
                System.out.printf("  DENIED $%.2f — %s%n", amount, e.getMessage());
            }
        }
    }

    // ── Exception helper methods & inner types ──────────────────────────────
    static void validateAge(int age) {
        if (age < 0 || age > 150) throw new IllegalArgumentException("Age must be 0-150, got: " + age);
    }
    static void loadConfig(String filename) {
        try { throw new java.io.FileNotFoundException("Cannot open: " + filename); }
        catch (java.io.FileNotFoundException e) { throw new RuntimeException("Config failed", e); }
    }
    static class InsufficientFundsException extends RuntimeException {
        InsufficientFundsException(double shortfall) {
            super(String.format("Insufficient funds — short by $%.2f", shortfall));
        }
    }
    static class BankAccount {
        String owner; double balance;
        BankAccount(String o, double b) { owner=o; balance=b; }
        void withdraw(double amount) {
            if (amount > balance) throw new InsufficientFundsException(amount - balance);
            balance -= amount;
        }
    }


    // ═══════════════════════════════════════════════════════════════════════════
    // ░░░░░░░░░░░░░░░░░░░░  MODULE 3 — GENERICS  ░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░
    // ═══════════════════════════════════════════════════════════════════════════
    //
    //  WHY THIRD?  Collections, Streams and Functional interfaces all use
    //  generics. Learning generics before those modules makes the syntax readable.
    //
    //  SOURCE: Your uploaded GenericDemo2–5 are fully incorporated here.
    //
    //  TOPICS COVERED:
    //    3A — Generic class Box<T>           (from GenericDemo3)
    //    3B — Bounded type params maxValue() (from GenericDemo2)
    //    3C — Generic methods: swap, clamp, zip
    //    3D — Wildcards: ?, extends, super   (from GenericDemo4)
    //    3E — Type erasure & raw types       (from GenericDemo5)
    //
    //  TO RUN:  uncomment runGenerics() in main().
    // ═══════════════════════════════════════════════════════════════════════════
    static void runGenerics() {
        header("MODULE 3 — GENERICS");

        // ──────────────────────────────────────────────────────────
        // 3A. GENERIC CLASS Box<T>   [from your GenericDemo3]
        //
        // WITHOUT generics you would use Object and need explicit casts.
        // WITH generics the compiler enforces the type at compile time.
        // ──────────────────────────────────────────────────────────
        section("3A — Generic Class Box<T>  [GenericDemo3]");

        note("T is a TYPE PARAMETER — a placeholder filled in at compile time.");

        Box<Integer> integerBox = new Box<Integer>();
        Box<String>  stringBox  = new Box<>();          // diamond <> infers String

        integerBox.set(10);
        // integerBox.set("ten");  // ← COMPILE ERROR — compiler enforces Integer
        stringBox.set("Hello World");
        // stringBox.set(10);      // ← COMPILE ERROR — compiler enforces String

        Integer integer = integerBox.get();  // NO CAST needed
        String  string  = stringBox.get();   // NO CAST needed

        System.out.printf("  Integer Value : %d%n", integer);
        System.out.printf("  String  Value : %s%n", string);

        compileError("integerBox.set(\"text\")", "incompatible types: String cannot be converted to Integer");

        // ──────────────────────────────────────────────────────────
        // 3B. BOUNDED TYPE PARAMETER <T extends Comparable<T>>  [GenericDemo2]
        //
        // Restricts T so we can call compareTo() inside the method.
        // Works for Integer, Double, String — anything Comparable.
        // ──────────────────────────────────────────────────────────
        section("3B — Bounded Type Params  [GenericDemo2]");

        note("<T extends Comparable<T>> unlocks compareTo() on T inside the method.");

        // Exactly from your GenericDemo2:
        System.out.printf("  Max of %d, %d, %d     = %d%n",       1, 2, 3,     maxValue(1, 2, 3));
        System.out.printf("  Max of %.1f, %.1f, %.1f = %.1f%n",   1.1, 2.2, 3.3, maxValue(1.1, 2.2, 3.3));
        System.out.printf("  Max of %s, %s, %s = %s%n",           "Audi","Acura","Aston Martin", maxValue("Audi","Acura","Aston Martin"));

        compileError("<T> T maxValue(T x,T y,T z) using compareTo()",
                     "T is just Object without the bound — no compareTo method");

        // ──────────────────────────────────────────────────────────
        // 3C. GENERIC METHODS
        //
        // The <T> before the return type is the method's OWN type param.
        // The compiler INFERS T from the arguments you pass at the call site.
        // ──────────────────────────────────────────────────────────
        section("3C — Generic Methods");

        String[]  sa = {"Apple","Banana","Cherry","Date"};
        Integer[] ia = {10, 20, 30, 40};
        System.out.println("  Before swap: " + Arrays.toString(sa));
        genericSwap(sa, 0, 3);
        System.out.println("  After swap(0,3): " + Arrays.toString(sa));

        System.out.println("  clamp(15, 1, 10) = " + clamp(15, 1, 10));
        System.out.println("  clamp(5,  1, 10) = " + clamp(5,  1, 10));
        System.out.println("  clamp(-3, 1, 10) = " + clamp(-3, 1, 10));

        // ──────────────────────────────────────────────────────────
        // 3D. WILDCARDS  [from GenericDemo4]
        //
        // IMPORTANT: List<Child> is NOT a subtype of List<Parent>!
        //
        // ? extends Parent (upper bounded) — PRODUCER: you READ from it
        // ? super Child    (lower bounded) — CONSUMER: you WRITE to it
        // ?                (unbounded)     — you only read as Object
        //
        // Mnemonic: PECS — Producer Extends, Consumer Super
        // ──────────────────────────────────────────────────────────
        section("3D — Wildcards  [GenericDemo4]");

        note("List<Child> is NOT a List<Parent> even though Child extends Parent.");
        compileError("processParentElements(List<Child>)",
                     "List<Child> cannot be passed to List<Parent> parameter");

        List<Child> children = new ArrayList<>(List.of(new Child(), new Child()));
        processElements(children);     // List<? extends Parent> — OK
        System.out.println("  processElements(List<Child>) accepted ✓");

        List<Parent>    parents     = new ArrayList<>();
        List<Child>     children2   = new ArrayList<>();
        processElements2(parents);    // List<? super Child> — OK
        processElements2(children2);  // List<? super Child> — OK
        System.out.println("  processElements2(List<Parent>) accepted ✓");
        System.out.println("  processElements2(List<Child>)  accepted ✓");

        compileError("processElements2(List<Grandchild>)",
                     "Grandchild is a subtype of Child, not a supertype");

        // ──────────────────────────────────────────────────────────
        // 3E. TYPE ERASURE & RAW TYPES  [from GenericDemo5]
        //
        // Generic info is ERASED at compile time.
        // List<String> and List<Integer> are both just List at runtime.
        // RAW TYPES bypass the compiler's type checks → ClassCastException!
        // ──────────────────────────────────────────────────────────
        section("3E — Type Erasure & Raw Types  [GenericDemo5]");

        note("After compilation, <String>, <Integer> are ALL erased to Object.");
        note("RAW TYPE = generic class used WITHOUT its type parameter.");

        List<Integer> integers = new ArrayList<>();
        integers.add(42);

        @SuppressWarnings({"unchecked","rawtypes"})
        List list = new ArrayList();   // raw type — exactly GenericDemo5
        list = integers;
        list.add("some string");       // bypasses generics — corrupts the list!

        try {
            Integer corrupted = integers.get(1);  // "some string" cast to Integer → CCE
        } catch (ClassCastException e) {
            System.out.println("  ✓ ClassCastException — exactly as GenericDemo5 demonstrates.");
            System.out.println("    This is the runtime penalty for using raw types.");
        }

        compileError("strList instanceof List<String>",
                     "Cannot use generic type in instanceof — erased at runtime");
    }

    // ── Generics helper classes & methods ──────────────────────────────────
    static class Box<T> {
        private T t;
        public void set(T t) { this.t = t; }
        public T    get()    { return t; }
    }
    static class Parent    {}
    static class Child     extends Parent { void childSpecificMethod() {} }
    static class Grandchild extends Child {}

    // GenericDemo2 — verbatim
    public static <T extends Comparable<T>> T maxValue(T x, T y, T z) {
        T max = x;
        if (y.compareTo(max) > 0) max = y;
        if (z.compareTo(max) > 0) max = z;
        return max;
    }
    static <T> void genericSwap(T[] arr, int i, int j) { T t=arr[i]; arr[i]=arr[j]; arr[j]=t; }
    static <T extends Comparable<T>> T clamp(T val, T lo, T hi) {
        if (val.compareTo(lo) < 0) return lo;
        if (val.compareTo(hi) > 0) return hi;
        return val;
    }
    // GenericDemo4 — verbatim
    static void processParentElements(List<Parent> parents) {}
    static void processElements(List<? extends Parent> elements) {
        Parent p = elements.get(0);  // OK — reading as Parent
        // elements.add(new Child()); // COMPILE ERROR
        elements.add(null);
    }
    static void processElements2(List<? super Child> elements) {
        Object e = elements.get(0);  // only Object on read
        elements.add(new Child());
        elements.add(new Grandchild());
    }


    // ═══════════════════════════════════════════════════════════════════════════
    // ░░░░░░░░░░░░░░░░  MODULE 4 — COLLECTIONS FRAMEWORK  ░░░░░░░░░░░░░░░░░░░░░
    // ═══════════════════════════════════════════════════════════════════════════
    //
    //  WHY FOURTH?  Students now understand generics, so List<String> and
    //  Map<K,V> are readable. Collections are the everyday data structures
    //  of real Java code. Streams (next module) operate ON collections.
    //
    //  HIERARCHY:
    //    Iterable → Collection → List   (ArrayList, LinkedList)
    //                          → Set    (HashSet, LinkedHashSet, TreeSet)
    //                          → Queue  (LinkedList, PriorityQueue, ArrayDeque)
    //    Map (NOT a Collection): HashMap, TreeMap, LinkedHashMap
    //
    //  TOPICS COVERED:
    //    4A — List (ArrayList, LinkedList, sort)
    //    4B — Set  (HashSet, TreeSet, set operations)
    //    4C — Map  (HashMap, TreeMap, merge, computeIfAbsent)
    //    4D — Queue, Deque, Stack (FIFO / LIFO), PriorityQueue
    //    4E — Collections utility class + choosing the right structure
    //
    //  TO RUN:  uncomment runCollections() in main().
    // ═══════════════════════════════════════════════════════════════════════════
    static void runCollections() {
        header("MODULE 4 — COLLECTIONS FRAMEWORK");

        // ──────────────────────────────────────────────────────────
        // 4A. LIST — ordered, index-based, allows duplicates
        //
        // ArrayList:   O(1) random access. DEFAULT CHOICE.
        // LinkedList:  O(1) insert at ends — use only when you need that.
        // ──────────────────────────────────────────────────────────
        section("4A — List (ArrayList + LinkedList)");

        List<String> fruits = new ArrayList<>();
        fruits.add("Mango"); fruits.add("Banana"); fruits.add("Guava");
        fruits.add("Banana");          // duplicates ALLOWED
        fruits.add(1, "Pineapple");   // insert at index 1
        System.out.println("  List: " + fruits);
        System.out.println("  get(0): " + fruits.get(0));
        fruits.remove("Banana");       // remove first occurrence
        fruits.remove(0);              // remove by index
        System.out.println("  After removes: " + fruits);
        Collections.sort(fruits);
        System.out.println("  Sorted: " + fruits);
        fruits.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println("  By length+alpha: " + fruits);

        // ──────────────────────────────────────────────────────────
        // 4B. SET — unique elements, no duplicates
        //
        // HashSet:       O(1), no order.
        // LinkedHashSet: O(1), insertion order.
        // TreeSet:       O(log n), always sorted.
        // ──────────────────────────────────────────────────────────
        section("4B — Set (HashSet, LinkedHashSet, TreeSet)");

        Set<String> hash   = new HashSet<>(List.of("Lagos","Abuja","Kano","Lagos")); // dup ignored
        Set<String> linked = new LinkedHashSet<>(List.of("Cherry","Apple","Banana","Apple"));
        TreeSet<Integer> tree = new TreeSet<>(List.of(50,10,40,20,30));
        System.out.println("  HashSet (no order): " + hash);
        System.out.println("  LinkedHashSet:      " + linked);
        System.out.println("  TreeSet (sorted):   " + tree);
        System.out.println("  first()=" + tree.first() + "  last()=" + tree.last() + "  floor(35)=" + tree.floor(35));

        // Set operations
        Set<Integer> a = new HashSet<>(Set.of(1,2,3,4,5));
        Set<Integer> b = new HashSet<>(Set.of(3,4,5,6,7));
        Set<Integer> union = new HashSet<>(a); union.addAll(b);
        Set<Integer> inter = new HashSet<>(a); inter.retainAll(b);
        Set<Integer> diff  = new HashSet<>(a); diff.removeAll(b);
        System.out.println("  A=" + new TreeSet<>(a) + " B=" + new TreeSet<>(b));
        System.out.println("  Union: " + new TreeSet<>(union) + "  Intersection: " + inter + "  Diff: " + diff);

        // ──────────────────────────────────────────────────────────
        // 4C. MAP — key-value pairs, keys unique
        //
        // NOTE: Map is NOT part of the Collection hierarchy.
        //
        // HashMap:    O(1), no key order.
        // TreeMap:    O(log n), keys sorted.
        // put() on an existing key OVERWRITES the value.
        // ──────────────────────────────────────────────────────────
        section("4C — Map (HashMap, TreeMap)");

        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 88); scores.put("Bob", 75); scores.put("Carol", 92);
        scores.put("Alice", 95);   // overwrites 88
        System.out.println("  HashMap: " + scores);
        System.out.println("  get('Alice'): " + scores.get("Alice"));
        System.out.println("  getOrDefault('Eve',0): " + scores.getOrDefault("Eve", 0));
        scores.putIfAbsent("Eve", 78);
        scores.merge("Alice", 5, Integer::sum);  // Alice += 5
        System.out.println("  After putIfAbsent(Eve) & merge(Alice+5): " + scores);
        System.out.println("  TreeMap (sorted keys): " + new TreeMap<>(scores));
        System.out.println("  Iterating with forEach:");
        new TreeMap<>(scores).forEach((k,v) -> System.out.printf("    %-7s → %d%n",k,v));

        // ──────────────────────────────────────────────────────────
        // 4D. QUEUE / DEQUE / STACK / PRIORITYQUEUE
        //
        // Queue     → FIFO (First In, First Out): offer / poll / peek
        // ArrayDeque→ LIFO stack: push / pop       (prefer over Stack class)
        // PriorityQueue → min-heap: poll() returns SMALLEST element
        // ──────────────────────────────────────────────────────────
        section("4D — Queue, Deque, Stack, PriorityQueue");

        Queue<String> q = new LinkedList<>();
        q.offer("Task-A"); q.offer("Task-B"); q.offer("Task-C");
        System.out.println("  Queue: " + q + "  peek: " + q.peek() + "  poll: " + q.poll());
        System.out.println("  After poll: " + q);

        Deque<String> stack = new ArrayDeque<>();
        stack.push("A"); stack.push("B"); stack.push("C");
        System.out.println("  Stack: " + stack + "  pop: " + stack.pop() + "  pop: " + stack.pop());

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(List.of(5,1,3,2,4));
        System.out.print("  MinHeap poll order: ");
        while (!minHeap.isEmpty()) System.out.print(minHeap.poll() + " ");
        System.out.println();

        // ──────────────────────────────────────────────────────────
        // 4E. COLLECTIONS UTILITY + CHOOSING THE RIGHT STRUCTURE
        // ──────────────────────────────────────────────────────────
        section("4E — Collections Utility & Choosing the Right Structure");

        List<Integer> nums = new ArrayList<>(List.of(64,25,12,22,11));
        Collections.sort(nums);         System.out.println("  sort:    " + nums);
        Collections.reverse(nums);      System.out.println("  reverse: " + nums);
        Collections.shuffle(nums, new Random(0)); System.out.println("  shuffle: " + nums);
        System.out.println("  min=" + Collections.min(nums) + "  max=" + Collections.max(nums));

        System.out.println("""
          Decision guide:
            Ordered list, index access       → ArrayList
            Fast insert at front             → LinkedList
            Fast lookup, no duplicates       → HashSet
            Unique + sorted                  → TreeSet
            Key → value                      → HashMap
            Key → value, sorted keys         → TreeMap
            FIFO queue                       → LinkedList (as Queue)
            LIFO stack                       → ArrayDeque
            Priority processing              → PriorityQueue""");
    }


    // ═══════════════════════════════════════════════════════════════════════════
    // ░░░░░░░░░░░░░░  MODULE 5 — FUNCTIONAL PROGRAMMING & LAMBDAS  ░░░░░░░░░░░░
    // ═══════════════════════════════════════════════════════════════════════════
    //
    //  WHY FIFTH?  Lambdas are the engine of the Streams API (Module 6).
    //  You must understand Function, Predicate, Consumer, Supplier and method
    //  references before Streams make sense.
    //
    //  TOPICS COVERED:
    //    5A — Lambda syntax (5 forms) + closures
    //    5B — Built-in interfaces: Function, Consumer, Supplier, Predicate
    //    5C — Method references (all 4 kinds)
    //    5D — Composing: andThen, compose, and/or/negate
    //    5E — Higher-order functions + Strategy Pattern + Memoization
    //
    //  TO RUN:  uncomment runFunctional() in main().
    // ═══════════════════════════════════════════════════════════════════════════
    static void runFunctional() {
        header("MODULE 5 — FUNCTIONAL PROGRAMMING & LAMBDAS");

        // ──────────────────────────────────────────────────────────
        // 5A. LAMBDA SYNTAX
        //
        // A lambda = anonymous function. It implements a Functional
        // Interface (interface with exactly ONE abstract method).
        //
        // Form 1: () -> expr                 no parameters
        // Form 2: x  -> expr                 one parameter (parens optional)
        // Form 3: (Type x) -> expr           typed parameter
        // Form 4: (x, y) -> expr             two parameters
        // Form 5: (x, y) -> { stmts; return; } block body
        // ──────────────────────────────────────────────────────────
        section("5A — Lambda Syntax (5 forms)");

        Runnable r1 = new Runnable() { public void run() { System.out.println("  Old: anonymous class"); } };
        Runnable r2 = () -> System.out.println("  New: lambda!");
        r1.run(); r2.run();

        Consumer<String>              form2 = s        -> System.out.println("  Form2: " + s);
        Consumer<String>              form3 = (String s) -> System.out.println("  Form3: " + s);
        BiFunction<Integer,Integer,Integer> form4 = (a, b) -> a + b;
        BiFunction<Integer,Integer,String>  form5 = (a, b) -> {
            int sum = a + b;
            return sum > 10 ? "big" : "small";
        };
        form2.accept("hello"); form3.accept("typed");
        System.out.println("  form4(3,4)=" + form4.apply(3,4) + "  form5(7,8)=" + form5.apply(7,8));

        // Closures — captured variable must be effectively final
        String greeting = "Hello";   // effectively final — never reassigned
        Consumer<String> greet = name -> System.out.println("  " + greeting + ", " + name + "!");
        greet.accept("World"); greet.accept("jugClass");
        note("Captured variable must be EFFECTIVELY FINAL — never reassigned after init.");

        // ──────────────────────────────────────────────────────────
        // 5B. BUILT-IN FUNCTIONAL INTERFACES  (java.util.function)
        //
        // Function<T,R>       T → R           transform a value
        // Consumer<T>         T → void         side effect (print, save)
        // Supplier<T>         () → T           produce / factory / lazy
        // Predicate<T>        T → boolean      test a condition
        // BiFunction<T,U,R>   (T,U) → R        two inputs
        // UnaryOperator<T>    T → T            same-type transform
        // BinaryOperator<T>   (T,T) → T        same-type combine
        // ──────────────────────────────────────────────────────────
        section("5B — Built-in Functional Interfaces");

        Function<String,Integer>  strlen  = String::length;
        Function<Integer,String>  asLabel = n -> "len=" + n;
        Function<String,Boolean>  isLong  = s -> s.length() > 5;
        out("strlen.apply(\"Hello\")",    strlen.apply("Hello"));
        out("isLong.apply(\"elephant\")", isLong.apply("elephant"));
        out("strlen.andThen(asLabel)", strlen.andThen(asLabel).apply("Java"));

        Predicate<String> hasAt  = s -> s.contains("@");
        Predicate<String> hasDot = s -> s.contains(".");
        Predicate<String> valid  = hasAt.and(hasDot);
        List.of("a@b.com","noat","x@y").forEach(e ->
            System.out.printf("    %-12s %s%n", e, valid.test(e) ? "✓" : "✗"));

        Supplier<List<String>> factory = ArrayList::new;
        System.out.println("  Supplier: " + factory.get().getClass().getSimpleName());

        UnaryOperator<Integer>  square = n -> n * n;
        BinaryOperator<Integer> add    = Integer::sum;
        out("square.apply(7)", square.apply(7));
        out("add.apply(10,20)", add.apply(10,20));

        // ──────────────────────────────────────────────────────────
        // 5C. METHOD REFERENCES (4 kinds)
        //
        // Kind 1: ClassName::staticMethod         Integer::parseInt
        // Kind 2: ClassName::instanceMethod        String::toUpperCase
        // Kind 3: object::instanceMethod           myList::contains
        // Kind 4: ClassName::new                   ArrayList::new
        // ──────────────────────────────────────────────────────────
        section("5C — Method References (4 kinds)");

        Function<String,Integer>  parse  = Integer::parseInt;                  // K1 static
        Function<String,String>   upper  = String::toUpperCase;                // K2 instance
        List<String> allowed = List.of("Java","Kotlin","Python");
        Predicate<String> ok  = allowed::contains;                             // K3 specific obj
        Supplier<List<String>>    make   = ArrayList::new;                     // K4 constructor

        out("Integer::parseInt (\"42\")", parse.apply("42"));
        out("String::toUpperCase (\"java\")", upper.apply("java"));
        out("allowed::contains (\"Java\")",  ok.test("Java"));
        out("ArrayList::new class", make.get().getClass().getSimpleName());

        List<String> words = new ArrayList<>(List.of("Banana","apple","CHERRY","date"));
        words.replaceAll(String::toLowerCase);   // K2 on all elements
        words.sort(String::compareToIgnoreCase); // K2 as Comparator
        System.out.println("  replaceAll+sort: " + words);

        // ──────────────────────────────────────────────────────────
        // 5D. COMPOSING FUNCTIONS & PREDICATES
        //
        // f.andThen(g) → apply f THEN g           (left to right)
        // f.compose(g) → apply g THEN f           (right to left)
        // p.and(q)   / p.or(q) / p.negate()
        // ──────────────────────────────────────────────────────────
        section("5D — Composing Functions & Predicates");

        Function<Integer,Integer> times2 = n -> n * 2;
        Function<Integer,Integer> plus3  = n -> n + 3;
        Function<Integer,String>  label  = n -> "result=" + n;

        // andThen: 5 × 2 = 10, then 10 + 3 = 13
        System.out.println("  times2.andThen(plus3).andThen(label).apply(5) = "
            + times2.andThen(plus3).andThen(label).apply(5));

        // compose: plus3 runs FIRST (5+3=8), then times2 (8×2=16)
        System.out.println("  times2.compose(plus3).apply(5) = "
            + times2.compose(plus3).apply(5));

        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPos  = n -> n > 0;
        System.out.println("  isEven.and(isPos).test(4):   " + isEven.and(isPos).test(4));
        System.out.println("  isEven.or(isPos).test(-3):   " + isEven.or(isPos).test(-3));
        System.out.println("  isEven.negate().test(3):     " + isEven.negate().test(3));

        // ──────────────────────────────────────────────────────────
        // 5E. HIGHER-ORDER FUNCTIONS & STRATEGY PATTERN
        //
        // A HOF takes a function OR returns a function.
        // Strategy pattern: each algorithm IS a lambda — no subclasses needed.
        // ──────────────────────────────────────────────────────────
        section("5E — Higher-Order Functions & Strategy Pattern");

        List<Integer> nums = List.of(1,2,3,4,5,6,7,8,9,10);
        System.out.println("  map(n²):     " + mapList(nums, n -> n*n));
        System.out.println("  filter(>5):  " + filterList(nums, n -> n>5));
        System.out.println("  reduce(sum): " + reduceList(nums, 0, Integer::sum));

        @FunctionalInterface interface Discount { double apply(double p, int q); }
        Map<String, Discount> strategies = new LinkedHashMap<>();
        strategies.put("No discount",  (p,q) -> p*q);
        strategies.put("10% off",      (p,q) -> p*q*0.90);
        strategies.put("Bulk ≥5→20%",  (p,q) -> p*q*(q>=5?0.80:1.0));

        double price=25.0; int qty=6;
        System.out.printf("  Price $%.2f × qty %d:%n", price, qty);
        strategies.forEach((name, s) ->
            System.out.printf("    %-18s → $%.2f%n", name, s.apply(price, qty)));

        // Memoization: computeIfAbsent caches — body runs only once per unique input
        Map<Long,Long> memo = new HashMap<>();
        System.out.println("  Fibonacci (memoized):");
        for (long n : new long[]{5,10,20,30,40})
            System.out.printf("    fib(%2d) = %d%n", n, fibMemo(n, memo));
    }

    // ── Functional helper methods ───────────────────────────────────────────
    static <T,R> List<R> mapList(List<T> l, Function<T,R> f)      { List<R> r=new ArrayList<>(); for(T t:l) r.add(f.apply(t)); return r; }
    static <T> List<T>   filterList(List<T> l, Predicate<T> p)    { List<T> r=new ArrayList<>(); for(T t:l) if(p.test(t)) r.add(t); return r; }
    static <T> T         reduceList(List<T> l, T id, BinaryOperator<T> acc) { T r=id; for(T t:l) r=acc.apply(r,t); return r; }
    static long fibMemo(long n, Map<Long,Long> memo) {
        if (n<=1) return n;
        return memo.computeIfAbsent(n, k -> fibMemo(k-1,memo) + fibMemo(k-2,memo));
    }


    // ═══════════════════════════════════════════════════════════════════════════
    // ░░░░░░░░░░░░░░░░░░░░  MODULE 6 — STREAMS API  ░░░░░░░░░░░░░░░░░░░░░░░░░░░
    // ═══════════════════════════════════════════════════════════════════════════
    //
    //  WHY LAST?  Streams combine everything: lambdas (Module 5), generics
    //  (Module 3), and Collections (Module 4). They only make full sense after
    //  the earlier modules.
    //
    //  PIPELINE MODEL:
    //    SOURCE → [intermediate ops (LAZY)] → TERMINAL OP (triggers execution)
    //
    //  KEY RULES:
    //    • Streams are LAZY — nothing runs until a terminal op fires
    //    • Streams are SINGLE USE — cannot be reused after terminal op
    //    • Streams do NOT store data — they process data from a source
    //
    //  TOPICS COVERED:
    //    6A — Creating streams (6 sources)
    //    6B — filter, map, collect — the core pipeline
    //    6C — flatMap, distinct, sorted, limit, skip, peek
    //    6D — Terminal ops: reduce, min, max, count, match, findFirst
    //    6E — Collectors: groupingBy, partitioningBy, joining, statistics
    //    6F — Optional — safe null handling
    //    6G — Real-world pipeline
    //
    //  TO RUN:  uncomment runStreams() in main().
    // ═══════════════════════════════════════════════════════════════════════════
    static void runStreams() {
        header("MODULE 6 — STREAMS API");

        // Domain objects used in examples
        record Student(String name, int age, String major, double gpa) {}

        // ──────────────────────────────────────────────────────────
        // 6A. CREATING STREAMS — six source types
        // ──────────────────────────────────────────────────────────
        section("6A — Creating Streams");

        System.out.print("  from List:        "); List.of("a","b","c").stream().forEach(s -> System.out.print(s+" ")); System.out.println();
        System.out.print("  Stream.of():      "); Stream.of(10,20,30).forEach(n -> System.out.print(n+" ")); System.out.println();
        System.out.print("  Arrays.stream():  "); Arrays.stream(new int[]{1,2,3}).forEach(n -> System.out.print(n+" ")); System.out.println();
        System.out.print("  iterate (first6): "); Stream.iterate(0, n->n+3).limit(6).forEach(n->System.out.print(n+" ")); System.out.println();
        System.out.print("  generate (3 rnd): "); Stream.generate(Math::random).limit(3).forEach(d->System.out.printf("%.2f ",d)); System.out.println();
        System.out.print("  rangeClosed(1,6): "); IntStream.rangeClosed(1,6).forEach(n->System.out.print(n+" ")); System.out.println();
        System.out.println("  sum 1..100 = " + IntStream.rangeClosed(1,100).sum());
        System.out.println("  10! = " + LongStream.rangeClosed(1,10).reduce(1L,(a,b)->a*b));
        note("iterate() and generate() produce INFINITE streams — ALWAYS use .limit()");

        // ──────────────────────────────────────────────────────────
        // 6B. filter / map / collect — the core pipeline
        //
        // filter(Predicate)  → keep elements matching condition
        // map(Function)      → transform each element
        // collect(Collector) → gather results into a collection
        // ──────────────────────────────────────────────────────────
        section("6B — filter, map, collect");

        List<String> fruits = List.of("apple","banana","cherry","apricot","blueberry","fig");
        List<Integer> nums  = List.of(1,2,3,4,5,6,7,8,9,10);

        System.out.println("  filter(starts 'a'):  " + fruits.stream().filter(w->w.startsWith("a")).collect(Collectors.toList()));
        System.out.println("  map(toUpperCase):    " + fruits.stream().map(String::toUpperCase).collect(Collectors.toList()));
        System.out.println("  map(length):         " + fruits.stream().map(String::length).collect(Collectors.toList()));
        System.out.println("  filter(even):        " + nums.stream().filter(n->n%2==0).collect(Collectors.toList()));
        System.out.println("  filter(a*)+upper:    " + fruits.stream().filter(w->w.startsWith("a")).map(String::toUpperCase).collect(Collectors.toList()));
        System.out.println("  joining(', '):       " + fruits.stream().collect(Collectors.joining(", ")));
        System.out.println("  joining wrapped:     " + fruits.stream().collect(Collectors.joining(" | ","[","]")));
        Map<String,Integer> lenMap = fruits.stream().collect(Collectors.toMap(Function.identity(), String::length));
        System.out.println("  toMap:               " + new TreeMap<>(lenMap));

        // ──────────────────────────────────────────────────────────
        // 6C. flatMap / distinct / sorted / limit / skip / peek
        //
        // flatMap:  Stream<List<T>> → Stream<T>   (flatten one level)
        // distinct: remove duplicates using .equals()
        // sorted:   natural order or custom Comparator
        // limit(n): take first n elements
        // skip(n):  discard first n elements
        // peek:     inspect without consuming — DEBUGGING ONLY
        // ──────────────────────────────────────────────────────────
        section("6C — flatMap, distinct, sorted, limit, skip, peek");

        List<List<Integer>> nested = List.of(List.of(1,2,3), List.of(4,5), List.of(6,7,8));
        System.out.println("  flatMap:     " + nested.stream().flatMap(Collection::stream).collect(Collectors.toList()));

        List<String> sentences = List.of("the quick brown", "the lazy dog");
        System.out.println("  flatMap words distinct sorted: " +
            sentences.stream().flatMap(s->Arrays.stream(s.split(" "))).distinct().sorted().collect(Collectors.toList()));

        List<Integer> dupes = List.of(3,1,4,1,5,9,2,6,5,3);
        System.out.println("  distinct+sorted: " + dupes.stream().distinct().sorted().collect(Collectors.toList()));

        System.out.println("  limit(3): " + nums.stream().limit(3).collect(Collectors.toList()));
        System.out.println("  skip(7):  " + nums.stream().skip(7).collect(Collectors.toList()));
        System.out.println("  Page 2 (skip 3, limit 3): " + nums.stream().skip(3).limit(3).collect(Collectors.toList()));

        System.out.println("  peek trace:");
        List.of("apple","banana","fig").stream()
            .peek(s -> System.out.println("    [before filter] " + s))
            .filter(s -> s.length() > 3)
            .peek(s -> System.out.println("    [after  filter] " + s))
            .map(String::toUpperCase)
            .collect(Collectors.toList());

        // ──────────────────────────────────────────────────────────
        // 6D. TERMINAL OPERATIONS
        //
        // Terminal ops TRIGGER the pipeline. Stream is consumed after.
        // Short-circuit ops stop early: findFirst, anyMatch, allMatch...
        // ──────────────────────────────────────────────────────────
        section("6D — Terminal Operations");

        List<Integer> data = List.of(5,3,8,1,9,2,7,4,6,10);
        note("Streams are LAZY — nothing runs until a terminal op fires.");

        System.out.println("  count(>5):      " + data.stream().filter(n->n>5).count());
        System.out.println("  min:            " + data.stream().min(Integer::compareTo).orElseThrow());
        System.out.println("  max:            " + data.stream().max(Integer::compareTo).orElseThrow());
        System.out.println("  reduce(sum):    " + data.stream().reduce(0, Integer::sum));
        System.out.println("  reduce(product):" + data.stream().reduce(1, (a,b)->a*b));
        System.out.println("  findFirst(>7):  " + data.stream().filter(n->n>7).findFirst());
        System.out.println("  anyMatch(>9):   " + data.stream().anyMatch(n->n>9));
        System.out.println("  allMatch(>0):   " + data.stream().allMatch(n->n>0));
        System.out.println("  noneMatch(<0):  " + data.stream().noneMatch(n->n<0));

        System.out.print("  Short-circuit — elements examined before findFirst(>8): ");
        data.stream().peek(n->System.out.print(n+"→")).filter(n->n>8).findFirst();
        System.out.println(" (stopped early)");

        // ──────────────────────────────────────────────────────────
        // 6E. COLLECTORS
        //
        // groupingBy(classifier)       → Map<K, List<V>>
        // groupingBy(c, downstream)    → with a second aggregation
        // partitioningBy(predicate)    → Map<Boolean, List<V>>
        // summarizingDouble(fn)        → all stats in one pass
        // ──────────────────────────────────────────────────────────
        section("6E — Collectors");

        List<Student> students = List.of(
            new Student("Alice",21,"CS",3.9), new Student("Bob",22,"Math",3.5),
            new Student("Carol",20,"CS",3.7), new Student("Dave",23,"Physics",3.2),
            new Student("Eve",21,"Math",3.8), new Student("Frank",22,"CS",3.6)
        );

        Map<String,List<Student>> byMajor = students.stream().collect(Collectors.groupingBy(Student::major));
        System.out.println("  groupingBy(major):");
        new TreeMap<>(byMajor).forEach((m,s) ->
            System.out.println("    " + m + ": " + s.stream().map(Student::name).collect(Collectors.joining(", "))));

        Map<String,Long> countByMajor = students.stream().collect(Collectors.groupingBy(Student::major, Collectors.counting()));
        System.out.println("  count by major:  " + new TreeMap<>(countByMajor));

        Map<String,Double> avgGpa = students.stream().collect(Collectors.groupingBy(Student::major, Collectors.averagingDouble(Student::gpa)));
        System.out.println("  avg GPA by major: " + new TreeMap<>(avgGpa));

        Map<Boolean,List<Student>> partition = students.stream().collect(Collectors.partitioningBy(s->s.gpa()>=3.8));
        System.out.println("  GPA >= 3.8: " + partition.get(true).stream().map(Student::name).collect(Collectors.joining(", ")));
        System.out.println("  GPA <  3.8: " + partition.get(false).stream().map(Student::name).collect(Collectors.joining(", ")));

        DoubleSummaryStatistics stats = students.stream().collect(Collectors.summarizingDouble(Student::gpa));
        System.out.printf("  GPA stats: count=%d min=%.1f max=%.1f avg=%.2f%n",
            stats.getCount(), stats.getMin(), stats.getMax(), stats.getAverage());

        // ──────────────────────────────────────────────────────────
        // 6F. OPTIONAL — safe null handling
        //
        // Terminal ops like min/max/findFirst return Optional<T>.
        // Never use .get() without checking — use orElse, map, ifPresent.
        // ──────────────────────────────────────────────────────────
        section("6F — Optional");

        note("Optional<T> replaces null — forces you to handle the absent case.");
        Optional<String> present = Optional.of("Hello");
        Optional<String> empty   = Optional.empty();

        System.out.println("  orElse:          " + empty.orElse("default"));
        System.out.println("  map:             " + present.map(String::length));
        System.out.println("  filter:          " + present.filter(s->s.startsWith("H")));
        System.out.println("  empty filter:    " + present.filter(s->s.startsWith("X")));

        Optional<String> topCS = students.stream()
            .filter(s->s.major().equals("CS") && s.gpa()>3.8)
            .findFirst().map(Student::name);
        System.out.println("  Top CS (>3.8): " + topCS.orElse("None"));

        // ──────────────────────────────────────────────────────────
        // 6G. REAL-WORLD PIPELINE
        //
        // Combines filter, map, sorted, limit, collectors and Optional
        // into a realistic use case: generating a sales report.
        // ──────────────────────────────────────────────────────────
        section("6G — Real-World Pipeline (Sales Report)");

        record Sale(String product, String region, double revenue) {}
        List<Sale> sales = List.of(
            new Sale("Laptop","North",12000), new Sale("Phone","South",6000),
            new Sale("Laptop","South",9000),  new Sale("Tablet","North",4500),
            new Sale("Phone","North",8000),   new Sale("Laptop","East",11000)
        );

        System.out.println("  Total revenue: $" + String.format("%,.0f",sales.stream().mapToDouble(Sale::revenue).sum()));

        System.out.println("  By product:");
        sales.stream()
            .collect(Collectors.groupingBy(Sale::product, Collectors.summingDouble(Sale::revenue)))
            .entrySet().stream()
            .sorted(Map.Entry.<String,Double>comparingByValue().reversed())
            .forEach(e -> System.out.printf("    %-8s $%,7.0f%n", e.getKey(), e.getValue()));

        System.out.println("  Top 2 individual sales:");
        sales.stream()
            .sorted(Comparator.comparingDouble(Sale::revenue).reversed())
            .limit(2)
            .forEach(s -> System.out.printf("    %-8s %-8s $%,7.0f%n", s.product(), s.region(), s.revenue()));
    }

}
