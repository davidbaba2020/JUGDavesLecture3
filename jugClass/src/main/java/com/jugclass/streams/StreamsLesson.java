package com.jugclass.streams;

import com.jugclass.Lesson;
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/*
 * ╔══════════════════════════════════════════════════════════════════════════╗
 * ║  MODULE 6 — Streams API                                                  ║
 * ║                                                                          ║
 * ║  WHY STREAMS LAST?                                                       ║
 * ║  Streams combine everything: lambdas (Module 5), generics (Module 3),    ║
 * ║  and Collections (Module 4). They make sense only after the others.      ║
 * ║                                                                          ║
 * ║  PIPELINE MODEL:                                                         ║
 * ║    SOURCE → [intermediate ops (lazy)] → TERMINAL OP (triggers it all)    ║
 * ╚══════════════════════════════════════════════════════════════════════════╝
 */
public class StreamsLesson {

    // Domain objects used across lessons
    record Student(String name, int age, String major, double gpa) {}
    record Sale(String product, String region, double revenue, int year) {}

    public static final String[] LESSONS = {
        "[Beginner]      Creating Streams — 6 source types",
        "[Beginner]      filter, map, collect — the core pipeline",
        "[Intermediate]  flatMap, distinct, sorted, limit, skip",
        "[Intermediate]  Terminal ops: reduce, min, max, count, match, findFirst",
        "[Advanced]      Collectors — groupingBy, partitioningBy, joining, statistics"
    };

    public static void run(int index) {
        switch (index) {
            case 0 -> lesson1_Creating();
            case 1 -> lesson2_FilterMapCollect();
            case 2 -> lesson3_IntermediateOps();
            case 3 -> lesson4_TerminalOps();
            case 4 -> lesson5_Collectors();
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 1 — Creating Streams
    // ════════════════════════════════════════════════════════════════
    static void lesson1_Creating() {
        Lesson.header(
            "STREAMS — Lesson 1: Creating Streams",
            "Understand what a Stream is and the six ways to create one."
        );

        Lesson.section("1A — What is a Stream?");
        System.out.println("  A Stream is a SEQUENCE OF ELEMENTS + a pipeline of operations.");
        System.out.println("  Key properties:");
        System.out.println("    • LAZY     — intermediate ops run only when a terminal op fires");
        System.out.println("    • ONCE     — a stream cannot be reused after the terminal op");
        System.out.println("    • NO STORE — streams process data, they do not store it");
        System.out.println();
        Lesson.note("Think of a stream like an assembly line: items flow through, each station transforms them.");

        Lesson.section("1B — Source 1: from a Collection");
        List<String> names = List.of("Alice", "Bob", "Carol", "Dave");
        System.out.print("  names.stream(): ");
        names.stream().forEach(n -> System.out.print(n + " "));
        System.out.println();

        Lesson.section("1C — Source 2: Stream.of() — from individual values");
        System.out.print("  Stream.of(10,20,30): ");
        Stream.of(10, 20, 30).forEach(n -> System.out.print(n + " "));
        System.out.println();

        Lesson.section("1D — Source 3: Arrays.stream()");
        int[] arr = {5, 10, 15, 20};
        System.out.print("  Arrays.stream(arr): ");
        Arrays.stream(arr).forEach(n -> System.out.print(n + " "));
        System.out.println();

        Lesson.section("1E — Source 4: Stream.iterate() — infinite sequence (use limit!)");
        Lesson.note("iterate() produces an infinite stream — ALWAYS add .limit().");
        System.out.print("  iterate(0, n→n+3) first 6: ");
        Stream.iterate(0, n -> n + 3).limit(6).forEach(n -> System.out.print(n + " "));
        System.out.println();
        // Java 9+ form: iterate with a predicate (like a for-loop)
        System.out.print("  iterate(1, n<50, n→n*2):   ");
        Stream.iterate(1, n -> n < 50, n -> n * 2).forEach(n -> System.out.print(n + " "));
        System.out.println();

        Lesson.section("1F — Source 5: Stream.generate() — infinite factory");
        System.out.print("  generate(random) first 5: ");
        Stream.generate(Math::random).limit(5).forEach(d -> System.out.printf("%.2f ", d));
        System.out.println();

        Lesson.section("1G — Source 6: IntStream.range / rangeClosed");
        System.out.print("  IntStream.range(1, 6):       ");
        IntStream.range(1, 6).forEach(n -> System.out.print(n + " "));  // 1..5
        System.out.println();
        System.out.print("  IntStream.rangeClosed(1, 6): ");
        IntStream.rangeClosed(1, 6).forEach(n -> System.out.print(n + " ")); // 1..6
        System.out.println();

        System.out.println("  Sum 1..100 = " + IntStream.rangeClosed(1, 100).sum());
        System.out.println("  10! = " + LongStream.rangeClosed(1, 10).reduce(1L, (a, b) -> a * b));

        Lesson.section("1H — Stream.concat() and Stream.empty()");
        Stream<String> merged = Stream.concat(Stream.of("A","B"), Stream.of("C","D"));
        System.out.println("  concat: " + merged.collect(Collectors.toList()));
        System.out.println("  empty stream count: " + Stream.empty().count());
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 2 — filter, map, collect
    // ════════════════════════════════════════════════════════════════
    static void lesson2_FilterMapCollect() {
        Lesson.header(
            "STREAMS — Lesson 2: filter, map, collect",
            "Master the three most fundamental stream operations."
        );

        List<String> words = List.of("apple","banana","cherry","apricot","blueberry","avocado","fig");
        List<Integer> nums = List.of(1,2,3,4,5,6,7,8,9,10);

        Lesson.section("2A — filter(Predicate) — keep only matching elements");
        Lesson.note("filter does NOT modify the stream — it creates a new filtered stream.");
        System.out.println("  Start: " + words);
        System.out.println("  filter(starts 'a'): " +
            words.stream().filter(w -> w.startsWith("a")).collect(Collectors.toList()));
        System.out.println("  filter(length > 6): " +
            words.stream().filter(w -> w.length() > 6).collect(Collectors.toList()));
        System.out.println("  filter(even):       " +
            nums.stream().filter(n -> n % 2 == 0).collect(Collectors.toList()));

        Lesson.section("2B — map(Function) — transform every element");
        Lesson.note("map changes the TYPE or VALUE of each element.");
        System.out.println("  map(toUpperCase): " +
            words.stream().map(String::toUpperCase).collect(Collectors.toList()));
        System.out.println("  map(length):      " +
            words.stream().map(String::length).collect(Collectors.toList()));
        System.out.println("  map(n → n²):      " +
            nums.stream().map(n -> n * n).collect(Collectors.toList()));

        Lesson.section("2C — Chaining filter + map");
        List<String> result = words.stream()
            .filter(w -> w.startsWith("a"))
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("  filter(a*) → map(upper): " + result);

        Lesson.section("2D — collect() — terminal op that gathers results");
        System.out.println("  → toList:  " + words.stream().collect(Collectors.toList()));
        System.out.println("  → toSet:   " +
            new TreeSet<>(words.stream().filter(w -> w.length() < 5).collect(Collectors.toSet())));

        Map<String, Integer> lengths = words.stream()
            .collect(Collectors.toMap(Function.identity(), String::length));
        System.out.println("  → toMap (word → length):");
        new TreeMap<>(lengths).forEach((k, v) -> System.out.printf("    %-12s → %d%n", k, v));

        Lesson.section("2E — Collectors.joining() — for String output");
        System.out.println("  joining(','):         " + words.stream().collect(Collectors.joining(", ")));
        System.out.println("  joining with wrapper: " +
            words.stream().collect(Collectors.joining(" | ", "[", "]")));

        Lesson.section("2F — Full pipeline on real data");
        Lesson.note("This is the Streams API in everyday practice.");
        List<Student> students = sampleStudents();
        List<String> honourRoll = students.stream()
            .filter(s -> s.gpa() >= 3.8)
            .sorted(Comparator.comparingDouble(Student::gpa).reversed())
            .map(s -> s.name() + " (" + s.gpa() + ")")
            .collect(Collectors.toList());
        System.out.println("  Honour roll (GPA ≥ 3.8): " + honourRoll);
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 3 — flatMap, distinct, sorted, limit, skip
    // ════════════════════════════════════════════════════════════════
    static void lesson3_IntermediateOps() {
        Lesson.header(
            "STREAMS — Lesson 3: flatMap, distinct, sorted, limit, skip",
            "Master the intermediate operations that shape and transform stream pipelines."
        );

        Lesson.section("3A — flatMap — flatten nested structures");
        Lesson.note("map produces Stream<Stream<T>> for nested input; flatMap flattens to Stream<T>.");
        List<List<Integer>> matrix = List.of(List.of(1,2,3), List.of(4,5), List.of(6,7,8,9));
        System.out.println("  matrix: " + matrix);
        List<Integer> flat = matrix.stream().flatMap(Collection::stream).collect(Collectors.toList());
        System.out.println("  flatMap: " + flat);

        // flatMap on sentences → words
        List<String> sentences = List.of("the quick brown fox", "jumps over the lazy dog");
        List<String> allWords = sentences.stream()
            .flatMap(s -> Arrays.stream(s.split(" ")))
            .distinct().sorted()
            .collect(Collectors.toList());
        System.out.println("  Words (distinct, sorted): " + allWords);

        // flatMap on Optional (Java 9+)
        List<Optional<String>> opts = List.of(Optional.of("Alice"), Optional.empty(), Optional.of("Bob"));
        List<String> present = opts.stream().flatMap(Optional::stream).collect(Collectors.toList());
        System.out.println("  flatMap(Optional::stream): " + present);

        Lesson.section("3B — distinct() and sorted()");
        List<Integer> dupes = List.of(3,1,4,1,5,9,2,6,5,3,5);
        System.out.println("  Original: " + dupes);
        System.out.println("  distinct: " + dupes.stream().distinct().collect(Collectors.toList()));
        System.out.println("  distinct+sorted: " +
            dupes.stream().distinct().sorted().collect(Collectors.toList()));

        List<String> mixed = List.of("Bob","alice","CAROL","dave","Eve");
        System.out.println("  Natural sort:    " + mixed.stream().sorted().collect(Collectors.toList()));
        System.out.println("  Ignore-case:     " +
            mixed.stream().sorted(String.CASE_INSENSITIVE_ORDER).collect(Collectors.toList()));
        System.out.println("  Length reversed: " +
            mixed.stream().sorted(Comparator.comparingInt(String::length).reversed()).collect(Collectors.toList()));

        Lesson.section("3C — limit() and skip() — pagination");
        Lesson.note("limit(n): take first n.  skip(n): discard first n.  Together = pagination.");
        List<Integer> all = IntStream.rangeClosed(1, 20).boxed().collect(Collectors.toList());
        int pageSize = 5;
        for (int page = 0; page < 3; page++) {
            List<Integer> pageData = all.stream()
                .skip((long) page * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
            System.out.println("  Page " + (page + 1) + ": " + pageData);
        }

        Lesson.section("3D — peek() — inspect without consuming (debugging tool)");
        Lesson.note("peek() is for DEBUGGING — it looks at elements but does not change them.");
        System.out.println("  Pipeline trace with peek:");
        List<String> traced = List.of("apple","banana","cherry","fig").stream()
            .peek(s -> System.out.println("    [1-input]   " + s))
            .filter(s -> s.length() > 4)
            .peek(s -> System.out.println("    [2-filtered] " + s))
            .map(String::toUpperCase)
            .peek(s -> System.out.println("    [3-mapped]   " + s))
            .collect(Collectors.toList());
        System.out.println("  Final: " + traced);

        Lesson.section("3E — mapToInt / mapToDouble — avoiding boxing overhead");
        Lesson.note("mapToInt converts Stream<T> to IntStream — works directly on primitives.");
        List<Student> students = sampleStudents();
        double avgGpa = students.stream().mapToDouble(Student::gpa).average().orElse(0);
        int    minAge = students.stream().mapToInt(Student::age).min().orElse(0);
        System.out.printf("  Average GPA: %.2f%n", avgGpa);
        System.out.println("  Minimum age: " + minAge);
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 4 — Terminal Operations
    // ════════════════════════════════════════════════════════════════
    static void lesson4_TerminalOps() {
        Lesson.header(
            "STREAMS — Lesson 4: Terminal Operations",
            "Trigger the pipeline and retrieve a result — streams run ONLY when you call a terminal op."
        );

        Lesson.note("Intermediate ops (filter, map, sorted) are LAZY — nothing executes until a terminal op.");

        List<Integer> nums = List.of(5,3,8,1,9,2,7,4,6,10);

        Lesson.section("4A — count, min, max");
        System.out.println("  count() > 5:      " + nums.stream().filter(n -> n > 5).count());
        System.out.println("  min():            " + nums.stream().min(Integer::compareTo).orElseThrow());
        System.out.println("  max():            " + nums.stream().max(Integer::compareTo).orElseThrow());
        Lesson.note("min/max return Optional<T> because the stream might be empty.");

        Lesson.section("4B — reduce — fold all elements into one value");
        Lesson.note("reduce(identity, BinaryOperator): identity is the starting value.");
        int sum     = nums.stream().reduce(0, Integer::sum);
        int product = nums.stream().reduce(1, (a, b) -> a * b);
        Optional<Integer> max = nums.stream().reduce((a, b) -> a > b ? a : b); // no identity
        System.out.println("  reduce(0, Integer::sum) = " + sum);
        System.out.println("  reduce(1, ×)            = " + product);
        System.out.println("  reduce(max) Optional    = " + max);

        Lesson.section("4C — Matching: anyMatch, allMatch, noneMatch");
        Lesson.note("Short-circuit: stop as soon as the result is determined.");
        System.out.println("  anyMatch(n > 9):  " + nums.stream().anyMatch(n -> n > 9));
        System.out.println("  allMatch(n > 0):  " + nums.stream().allMatch(n -> n > 0));
        System.out.println("  allMatch(n > 5):  " + nums.stream().allMatch(n -> n > 5));
        System.out.println("  noneMatch(n < 0): " + nums.stream().noneMatch(n -> n < 0));

        Lesson.section("4D — findFirst and findAny");
        System.out.println("  findFirst(even): " + nums.stream().filter(n -> n%2==0).findFirst());
        System.out.println("  findAny( > 7):   " + nums.stream().filter(n -> n > 7).findAny());
        Lesson.note("findFirst is deterministic. findAny may return any element (useful in parallel streams).");

        Lesson.section("4E — Short-circuit demonstration (not all elements processed)");
        System.out.println("  Finding first > 8 — which elements are examined?");
        Optional<Integer> firstBig = nums.stream()
            .peek(n -> System.out.print("    check " + n + " → "))
            .filter(n -> n > 8)
            .peek(n -> System.out.println("MATCH"))
            .findFirst();
        System.out.println("    Result: " + firstBig.get());
        Lesson.note("findFirst stopped as soon as it found the first match — lazy evaluation at work.");

        Lesson.section("4F — toArray");
        Object[] arr   = nums.stream().filter(n -> n < 4).toArray();
        Integer[] typed = nums.stream().filter(n -> n < 4).toArray(Integer[]::new);
        System.out.println("  toArray (< 4): " + Arrays.toString(arr));
        System.out.println("  typed array:   " + Arrays.toString(typed));

        Lesson.section("4G — forEach vs forEachOrdered");
        List<Integer> small = List.of(1,2,3,4,5);
        System.out.print("  sequential forEach:       ");
        small.stream().forEach(n -> System.out.print(n + " "));
        System.out.println();
        System.out.print("  parallel forEachOrdered:  ");
        small.parallelStream().forEachOrdered(n -> System.out.print(n + " "));
        System.out.println();
        Lesson.note("Use forEachOrdered in parallel streams when order matters.");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 5 — Collectors
    // ════════════════════════════════════════════════════════════════
    static void lesson5_Collectors() {
        Lesson.header(
            "STREAMS — Lesson 5: Collectors — groupingBy, partitioningBy, statistics",
            "Use the Collectors factory to produce Maps, statistics, and grouped results."
        );

        List<Student> students = sampleStudents();

        Lesson.section("5A — groupingBy — bucket elements by a classifier");
        Lesson.note("groupingBy(classifier) → Map<K, List<V>>");
        Map<String, List<Student>> byMajor = students.stream()
            .collect(Collectors.groupingBy(Student::major));
        System.out.println("  By major:");
        new TreeMap<>(byMajor).forEach((major, sts) ->
            System.out.println("    " + major + ": " +
                sts.stream().map(Student::name).collect(Collectors.joining(", "))));

        Lesson.section("5B — groupingBy with downstream collectors");
        Map<String, Long> countByMajor = students.stream()
            .collect(Collectors.groupingBy(Student::major, Collectors.counting()));
        System.out.println("  Count per major:   " + new TreeMap<>(countByMajor));

        Map<String, Double> avgGpa = students.stream()
            .collect(Collectors.groupingBy(Student::major,
                Collectors.averagingDouble(Student::gpa)));
        System.out.println("  Avg GPA per major:");
        new TreeMap<>(avgGpa).forEach((m, g) -> System.out.printf("    %-10s %.2f%n", m, g));

        Map<String, Optional<Student>> topPerMajor = students.stream()
            .collect(Collectors.groupingBy(Student::major,
                Collectors.maxBy(Comparator.comparingDouble(Student::gpa))));
        System.out.println("  Top student per major:");
        new TreeMap<>(topPerMajor).forEach((m, s) ->
            System.out.printf("    %-10s %s (%.1f)%n", m,
                s.map(Student::name).orElse("?"), s.map(Student::gpa).orElse(0.0)));

        Lesson.section("5C — partitioningBy — split into true / false buckets");
        Lesson.note("partitioningBy always produces exactly two buckets: true and false.");
        Map<Boolean, List<Student>> highLow = students.stream()
            .collect(Collectors.partitioningBy(s -> s.gpa() >= 3.8));
        System.out.println("  GPA ≥ 3.8: " +
            highLow.get(true).stream().map(Student::name).collect(Collectors.joining(", ")));
        System.out.println("  GPA < 3.8: " +
            highLow.get(false).stream().map(Student::name).collect(Collectors.joining(", ")));

        Lesson.section("5D — summarizingDouble — all statistics in one pass");
        DoubleSummaryStatistics stats = students.stream()
            .collect(Collectors.summarizingDouble(Student::gpa));
        System.out.printf("  GPA stats → count:%d  min:%.1f  max:%.1f  avg:%.2f  sum:%.1f%n",
            stats.getCount(), stats.getMin(), stats.getMax(), stats.getAverage(), stats.getSum());

        Lesson.section("5E — Real-world pipeline: Sales analysis");
        List<Sale> sales = List.of(
            new Sale("Laptop","North", 12000, 2024), new Sale("Phone","South",  6000, 2024),
            new Sale("Laptop","South",  9000, 2024), new Sale("Tablet","North", 4500, 2023),
            new Sale("Phone","North",  8000, 2023),  new Sale("Laptop","East", 11000, 2024),
            new Sale("Tablet","East",  3000, 2024),  new Sale("Phone","East",   5000, 2023)
        );

        System.out.println("  Total revenue: $" +
            String.format("%,.0f", sales.stream().mapToDouble(Sale::revenue).sum()));

        System.out.println("  Revenue by product:");
        sales.stream()
            .collect(Collectors.groupingBy(Sale::product, Collectors.summingDouble(Sale::revenue)))
            .entrySet().stream()
            .sorted(Map.Entry.<String,Double>comparingByValue().reversed())
            .forEach(e -> System.out.printf("    %-8s $%,7.0f%n", e.getKey(), e.getValue()));

        System.out.println("  Top 3 individual sales:");
        sales.stream()
            .sorted(Comparator.comparingDouble(Sale::revenue).reversed())
            .limit(3)
            .forEach(s -> System.out.printf("    %-7s %-7s $%,7.0f (%d)%n",
                s.product(), s.region(), s.revenue(), s.year()));

        System.out.println("  Revenue by year:");
        sales.stream()
            .collect(Collectors.groupingBy(Sale::year, Collectors.summingDouble(Sale::revenue)))
            .entrySet().stream().sorted(Map.Entry.comparingByKey())
            .forEach(e -> System.out.printf("    %d: $%,.0f%n", e.getKey(), e.getValue()));

        Lesson.section("5F — Optional — safe null handling in pipelines");
        Lesson.note("Terminal ops like min/max/findFirst return Optional<T> — never null.");
        Optional<Student> topStudent = students.stream()
            .max(Comparator.comparingDouble(Student::gpa));

        topStudent.ifPresent(s ->
            System.out.println("  Top student: " + s.name() + " GPA=" + s.gpa()));
        System.out.println("  orElse:     " +
            students.stream().filter(s -> s.gpa() > 4.0).findFirst()
                .map(Student::name).orElse("No student with GPA > 4.0"));
        System.out.println("  map chain:  " +
            topStudent.map(Student::name).map(String::toUpperCase).orElse("none"));
    }

    // ── Sample data helpers ──────────────────────────────────────────────────
    private static List<Student> sampleStudents() {
        return List.of(
            new Student("Alice",   21, "CS",      3.9),
            new Student("Bob",     22, "Math",    3.5),
            new Student("Carol",   20, "CS",      3.7),
            new Student("Dave",    23, "Physics", 3.2),
            new Student("Eve",     21, "Math",    3.8),
            new Student("Frank",   22, "CS",      3.6),
            new Student("Grace",   20, "Physics", 3.4),
            new Student("Hank",    24, "Math",    3.1)
        );
    }
}
