package com.jugclass.arrays;

import com.jugclass.Lesson;
import java.util.Arrays;

/*
 * ╔══════════════════════════════════════════════════════════════════════════╗
 * ║  MODULE 1 — Arrays                                                       ║
 * ║                                                                          ║
 * ║  WHY ARRAYS FIRST?                                                       ║
 * ║  Arrays are the simplest data structure in Java — a fixed-size,          ║
 * ║  ordered block of memory. Every higher-level structure (ArrayList,        ║
 * ║  HashMap, Stream) is built ON TOP of arrays internally.                  ║
 * ║  Understanding arrays builds the mental model needed for everything       ║
 * ║  that follows.                                                            ║
 * ╚══════════════════════════════════════════════════════════════════════════╝
 *
 * LESSON ORDER:
 *   1. Declaration & Initialisation     — how memory is allocated
 *   2. Traversal & Manipulation         — reading and writing elements
 *   3. Sorting & Searching              — Arrays utility class
 *   4. Multidimensional Arrays          — 2D grids / matrices
 *   5. Common Array Algorithms          — real interview-level patterns
 */
public class ArraysLesson {

    /** Lesson titles shown in the sub-menu — index must match run() switch. */
    public static final String[] LESSONS = {
        "[Beginner]      Declaration & Initialisation",
        "[Beginner]      Traversal & Manipulation",
        "[Intermediate]  Sorting & Searching (Arrays utility class)",
        "[Intermediate]  Multidimensional Arrays & Matrices",
        "[Advanced]      Common Array Algorithms (reverse, rotate, two-sum)"
    };

    /** Dispatch: called by Main with the index the student chose. */
    public static void run(int index) {
        switch (index) {
            case 0 -> lesson1_Declaration();
            case 1 -> lesson2_Traversal();
            case 2 -> lesson3_SortingSearching();
            case 3 -> lesson4_Multidimensional();
            case 4 -> lesson5_Algorithms();
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 1 — Declaration & Initialisation
    //
    // KEY CONCEPTS:
    //   • An array is a FIXED-SIZE, ordered sequence of same-type elements.
    //   • Size is set at creation time and CANNOT change later.
    //   • Indices run from 0 to length-1.
    //   • Default values: 0 for int, false for boolean, null for objects.
    // ════════════════════════════════════════════════════════════════
    static void lesson1_Declaration() {
        Lesson.header(
            "ARRAYS — Lesson 1: Declaration & Initialisation",
            "Understand how arrays are declared, created and initialised in Java."
        );

        Lesson.section("1A — Three ways to declare and initialise an array");

        // Way 1: declare the reference, then allocate with 'new'
        // At this point every element defaults to 0 (for int[])
        int[] scores = new int[5];
        System.out.println("  Way 1 — new int[5], all zeros by default:");
        System.out.println("          " + Arrays.toString(scores));

        // Way 2: declare and initialise with an array literal (inline)
        // The size is inferred from the number of values you provide
        int[] primes = {2, 3, 5, 7, 11};
        System.out.println("\n  Way 2 — array literal {2,3,5,7,11}:");
        System.out.println("          " + Arrays.toString(primes));

        // Way 3: new int[] {...} — useful when passing an array directly to a method
        System.out.println("\n  Way 3 — new int[]{10,20,30} (anonymous array):");
        printArray(new int[]{10, 20, 30});

        // ── Default values for different types ───────────────────
        Lesson.section("1B — Default values (before you assign anything)");

        boolean[] flags   = new boolean[3];   // defaults to false
        String[]  names   = new String[3];    // defaults to null
        double[]  prices  = new double[3];    // defaults to 0.0

        System.out.println("  boolean[] → " + Arrays.toString(flags));
        System.out.println("  String[]  → " + Arrays.toString(names)
                         + "  (null means no object yet)");
        System.out.println("  double[]  → " + Arrays.toString(prices));

        // ── length property ──────────────────────────────────────
        Lesson.section("1C — The 'length' property");

        Lesson.note("'length' is a FIELD on the array object, NOT a method call.");
        Lesson.note("Correct: primes.length   Wrong: primes.length()");
        Lesson.out("primes.length", primes.length);

        // ── ArrayIndexOutOfBoundsException ───────────────────────
        Lesson.section("1D — What happens with a bad index?");
        Lesson.note("Valid indices for int[5] are 0, 1, 2, 3, 4.");
        Lesson.compileError("scores[5]", "Index 5 on a length-5 array → ArrayIndexOutOfBoundsException at runtime");

        try {
            int bad = scores[10]; // deliberately bad — we catch it to teach
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("\n  ✓ Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
            System.out.println("    Always validate indices before accessing!");
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 2 — Traversal & Manipulation
    //
    // KEY CONCEPTS:
    //   • Three loop styles: classic for, enhanced for-each, Arrays.stream
    //   • Read: array[i]      Write: array[i] = value
    //   • Arrays are PASS BY REFERENCE — methods can mutate them
    // ════════════════════════════════════════════════════════════════
    static void lesson2_Traversal() {
        Lesson.header(
            "ARRAYS — Lesson 2: Traversal & Manipulation",
            "Read, write, and loop over arrays using three different styles."
        );

        int[] data = {10, 30, 50, 70, 90};

        Lesson.section("2A — Classic for-loop (best when you need the INDEX)");
        System.out.println("  Use this when index matters (e.g. comparing adjacent elements).");
        System.out.print("  data = [ ");
        for (int i = 0; i < data.length; i++) {
            System.out.print("data[" + i + "]=" + data[i] + " ");
        }
        System.out.println("]");

        Lesson.section("2B — Enhanced for-each loop (best when you only need the VALUE)");
        Lesson.note("No index available in for-each. Cannot write back to the array.");
        System.out.print("  values: ");
        for (int val : data) {
            System.out.print(val + " ");
        }
        System.out.println();

        Lesson.section("2C — Writing / mutating elements");
        int[] marks = {55, 42, 78, 91, 60};
        System.out.println("  Before: " + Arrays.toString(marks));
        // Add 5 bonus marks to everyone using a classic for-loop
        for (int i = 0; i < marks.length; i++) {
            marks[i] += 5;
        }
        System.out.println("  After +5 bonus: " + Arrays.toString(marks));

        Lesson.section("2D — Arrays are REFERENCE types — methods can mutate them");
        Lesson.note("When you pass an array to a method, the method gets the SAME array.");
        Lesson.note("Changes inside the method are visible outside.");
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("  Before doubleAll(): " + Arrays.toString(arr));
        doubleAll(arr);  // mutates arr in place
        System.out.println("  After  doubleAll(): " + Arrays.toString(arr));

        Lesson.section("2E — Copying arrays (avoid aliasing mistakes)");
        Lesson.note("assignment 'b = a' does NOT copy — both variables point to the SAME array.");
        int[] original = {1, 2, 3};
        int[] alias    = original;        // same array!
        int[] copy     = Arrays.copyOf(original, original.length); // real copy

        alias[0] = 99;   // mutates original too
        System.out.println("  original after alias[0]=99: " + Arrays.toString(original));
        System.out.println("  copy (unaffected):           " + Arrays.toString(copy));

        int[] partial = Arrays.copyOfRange(original, 1, 3); // indices 1..2
        System.out.println("  copyOfRange(1,3):            " + Arrays.toString(partial));
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 3 — Sorting & Searching
    //
    // KEY CONCEPTS:
    //   • Arrays.sort()         O(n log n) dual-pivot quicksort
    //   • Arrays.binarySearch() O(log n)  — ARRAY MUST BE SORTED FIRST
    //   • Arrays.fill()         fill every cell with one value
    //   • Arrays.equals()       compare two arrays by content
    // ════════════════════════════════════════════════════════════════
    static void lesson3_SortingSearching() {
        Lesson.header(
            "ARRAYS — Lesson 3: Sorting & Searching",
            "Use the Arrays utility class to sort and search efficiently."
        );

        Lesson.section("3A — Arrays.sort() — ascending order");
        int[] nums = {64, 25, 12, 22, 11};
        System.out.println("  Before sort: " + Arrays.toString(nums));
        Arrays.sort(nums);                      // sorts the array IN PLACE
        System.out.println("  After  sort: " + Arrays.toString(nums));

        Lesson.section("3B — Arrays.sort() on Strings — lexicographic order");
        String[] cities = {"Lagos", "Abuja", "Kano", "Ibadan", "Benin"};
        System.out.println("  Before: " + Arrays.toString(cities));
        Arrays.sort(cities);
        System.out.println("  After:  " + Arrays.toString(cities));

        Lesson.section("3C — Arrays.binarySearch() — REQUIRES a sorted array");
        Lesson.note("Binary search only works correctly on a SORTED array.");
        Lesson.note("It returns the index of the element, or a negative value if not found.");
        int[] sorted = {2, 5, 8, 12, 16, 23, 38, 56};
        System.out.println("  Array: " + Arrays.toString(sorted));
        int idx = Arrays.binarySearch(sorted, 23);
        System.out.println("  binarySearch(23) → index " + idx);
        int missing = Arrays.binarySearch(sorted, 10);
        System.out.println("  binarySearch(10) → " + missing + "  (negative = not found)");

        Lesson.section("3D — Arrays.fill()");
        int[] filled = new int[6];
        Arrays.fill(filled, 7);
        System.out.println("  Arrays.fill(arr, 7): " + Arrays.toString(filled));
        Arrays.fill(filled, 2, 5, 99); // fill index 2..4 with 99
        System.out.println("  fill(2, 5, 99):      " + Arrays.toString(filled));

        Lesson.section("3E — Arrays.equals() vs ==");
        Lesson.note("== on arrays checks if they are the SAME OBJECT (same reference).");
        Lesson.note("Arrays.equals() checks if they have the SAME CONTENT.");
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        int[] c = a;
        System.out.println("  a == b (same ref?):       " + (a == b));    // false
        System.out.println("  a == c (same ref?):       " + (a == c));    // true
        System.out.println("  Arrays.equals(a, b):      " + Arrays.equals(a, b)); // true

        Lesson.section("3F — Sorting objects with a custom Comparator");
        String[] words = {"banana", "fig", "apple", "elderberry", "date"};
        System.out.println("  Before: " + Arrays.toString(words));
        Arrays.sort(words, (x, y) -> x.length() - y.length()); // sort by length
        System.out.println("  By length: " + Arrays.toString(words));
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 4 — Multidimensional Arrays
    //
    // KEY CONCEPTS:
    //   • A 2D array is an "array of arrays" — each row is its own object
    //   • int[rows][cols] is the most common form
    //   • Jagged arrays: rows can have different lengths
    // ════════════════════════════════════════════════════════════════
    static void lesson4_Multidimensional() {
        Lesson.header(
            "ARRAYS — Lesson 4: Multidimensional Arrays",
            "Declare and navigate 2D arrays (matrices) and jagged arrays."
        );

        Lesson.section("4A — Declaring and initialising a 2D array");
        // 3 rows, 4 columns — think of it as a spreadsheet grid
        int[][] matrix = {
            {1,  2,  3,  4},
            {5,  6,  7,  8},
            {9, 10, 11, 12}
        };
        Lesson.note("matrix[row][col] — row first, column second.");
        Lesson.out("matrix[0][0] (top-left)", matrix[0][0]);
        Lesson.out("matrix[1][2] (row 1, col 2)", matrix[1][2]);
        Lesson.out("matrix[2][3] (bottom-right)", matrix[2][3]);

        Lesson.section("4B — Printing a 2D array as a grid");
        System.out.println("  Grid layout:");
        for (int[] row : matrix) {
            System.out.print("    ");
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }

        Lesson.section("4C — Row and column length");
        System.out.println("  matrix.length        = " + matrix.length    + "  (rows)");
        System.out.println("  matrix[0].length     = " + matrix[0].length + "  (columns in row 0)");

        Lesson.section("4D — Jagged arrays — rows with different lengths");
        int[][] triangle = new int[4][];
        for (int i = 0; i < triangle.length; i++) {
            triangle[i] = new int[i + 1]; // row 0 has 1 cell, row 3 has 4 cells
            Arrays.fill(triangle[i], i + 1);
        }
        System.out.println("  Triangle (jagged):");
        for (int[] row : triangle) {
            System.out.println("    " + Arrays.toString(row));
        }

        Lesson.section("4E — Sum of all elements in a 2D array");
        int total = 0;
        for (int[] row : matrix) {
            for (int val : row) {
                total += val;
            }
        }
        System.out.println("  Sum of all elements in matrix: " + total);

        Lesson.section("4F — Transposing a matrix (rows ↔ columns)");
        int rows = matrix.length, cols = matrix[0].length;
        int[][] transposed = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                transposed[c][r] = matrix[r][c];
            }
        }
        System.out.println("  Transposed (4×3 from 3×4):");
        for (int[] row : transposed) {
            System.out.print("    ");
            for (int val : row) System.out.printf("%4d", val);
            System.out.println();
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 5 — Common Array Algorithms
    //
    // KEY CONCEPTS:
    //   • Reverse in-place using two-pointer technique
    //   • Rotate right by k positions using reverse trick
    //   • Two-Sum using a nested loop (brute force → then discuss O(n))
    //   • Find max and min without sorting
    //   • Remove duplicates from a sorted array
    // ════════════════════════════════════════════════════════════════
    static void lesson5_Algorithms() {
        Lesson.header(
            "ARRAYS — Lesson 5: Common Array Algorithms",
            "Implement classic array patterns used in interviews and real code."
        );

        Lesson.section("5A — Reverse an array in-place (two-pointer)");
        Lesson.note("Use two pointers: one at the start, one at the end. Swap and move inward.");
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println("  Original: " + Arrays.toString(arr));
        reverseInPlace(arr);
        System.out.println("  Reversed: " + Arrays.toString(arr));

        Lesson.section("5B — Rotate array right by k positions (reverse trick)");
        Lesson.note("Step 1: reverse whole array. Step 2: reverse first k. Step 3: reverse rest.");
        int[] rot = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        System.out.println("  Original:        " + Arrays.toString(rot));
        rotateRight(rot, k);
        System.out.println("  Rotated right " + k + ": " + Arrays.toString(rot));

        Lesson.section("5C — Find max and min without sorting");
        int[] vals = {34, 7, 23, 32, 5, 62, 1, 88, 45};
        int max = vals[0], min = vals[0];
        for (int v : vals) {
            if (v > max) max = v;
            if (v < min) min = v;
        }
        System.out.println("  Array: " + Arrays.toString(vals));
        Lesson.out("Max", max);
        Lesson.out("Min", min);

        Lesson.section("5D — Two-Sum: find two indices that add to a target");
        Lesson.note("Brute force O(n²): check every pair. Better: use a Set for O(n).");
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        System.out.println("  Array: " + Arrays.toString(nums) + "  target=" + target);
        int[] result = twoSum(nums, target);
        if (result != null) {
            System.out.println("  Found at indices: [" + result[0] + ", " + result[1] + "]"
                + "  (" + nums[result[0]] + " + " + nums[result[1]] + " = " + target + ")");
        }

        Lesson.section("5E — Count occurrences of each element");
        int[] data = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
        System.out.println("  Array: " + Arrays.toString(data));
        // Sort first, then count runs — O(n log n)
        int[] copy = data.clone();
        Arrays.sort(copy);
        System.out.println("  Sorted: " + Arrays.toString(copy));
        System.out.println("  Counts:");
        int count = 1;
        for (int i = 1; i < copy.length; i++) {
            if (copy[i] == copy[i - 1]) {
                count++;
            } else {
                System.out.println("    " + copy[i - 1] + " → " + count + " time(s)");
                count = 1;
            }
        }
        System.out.println("    " + copy[copy.length - 1] + " → " + count + " time(s)");

        Lesson.section("5F — Second largest element (single pass)");
        int[] sample = {12, 35, 1, 10, 34, 1};
        System.out.println("  Array: " + Arrays.toString(sample));
        System.out.println("  Second largest: " + secondLargest(sample));
    }

    // ── Private helper methods ───────────────────────────────────────────────

    private static void printArray(int[] arr) {
        System.out.println("          " + Arrays.toString(arr));
    }

    private static void doubleAll(int[] arr) {
        for (int i = 0; i < arr.length; i++) arr[i] *= 2;
    }

    private static void reverseInPlace(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int tmp = arr[left]; arr[left] = arr[right]; arr[right] = tmp;
            left++; right--;
        }
    }

    private static void rotateRight(int[] arr, int k) {
        int n = arr.length;
        k = k % n;                          // handle k > n
        reverse(arr, 0, n - 1);             // 1. reverse whole
        reverse(arr, 0, k - 1);             // 2. reverse first k
        reverse(arr, k, n - 1);             // 3. reverse rest
    }

    private static void reverse(int[] arr, int lo, int hi) {
        while (lo < hi) {
            int tmp = arr[lo]; arr[lo++] = arr[hi]; arr[hi--] = tmp;
        }
    }

    private static int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) return new int[]{i, j};
            }
        }
        return null;
    }

    private static int secondLargest(int[] arr) {
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int v : arr) {
            if (v > first) { second = first; first = v; }
            else if (v > second && v != first) { second = v; }
        }
        return second;
    }
}
