package com.jugclass.functional;

import com.jugclass.Lesson;
import java.util.*;
import java.util.function.*;

/*
 * ╔══════════════════════════════════════════════════════════════════════════╗
 * ║  MODULE 5 — Functional Programming & Lambdas                             ║
 * ║                                                                          ║
 * ║  WHY FUNCTIONAL FIFTH?                                                   ║
 * ║  Lambdas are the engine of the Streams API (Module 6).                   ║
 * ║  You must understand Function, Predicate, Consumer, Supplier, and         ║
 * ║  method references before Streams click.                                 ║
 * ╚══════════════════════════════════════════════════════════════════════════╝
 */
public class FunctionalLesson {

    public static final String[] LESSONS = {
        "[Beginner]      Lambda Syntax — anonymous functions in 5 forms",
        "[Beginner]      Built-in Functional Interfaces (Function, Predicate, Consumer, Supplier)",
        "[Intermediate]  Method References — all 4 kinds",
        "[Intermediate]  Composing Functions and Predicates",
        "[Advanced]      Higher-Order Functions & Strategy Pattern"
    };

    public static void run(int index) {
        switch (index) {
            case 0 -> lesson1_LambdaSyntax();
            case 1 -> lesson2_BuiltInInterfaces();
            case 2 -> lesson3_MethodReferences();
            case 3 -> lesson4_Composition();
            case 4 -> lesson5_HigherOrder();
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 1 — Lambda Syntax
    // ════════════════════════════════════════════════════════════════
    static void lesson1_LambdaSyntax() {
        Lesson.header(
            "FUNCTIONAL — Lesson 1: Lambda Syntax",
            "Write anonymous functions concisely using the -> arrow operator."
        );

        Lesson.section("1A — What is a lambda?");
        System.out.println("  A lambda is an ANONYMOUS FUNCTION — a function with no name.");
        System.out.println("  It can be assigned to a variable, passed as an argument, or returned.");
        System.out.println("  A lambda implements a FUNCTIONAL INTERFACE (one with exactly 1 method).");

        Lesson.section("1B — Before Java 8: anonymous class (verbose)");
        Runnable oldWay = new Runnable() {
            @Override public void run() {
                System.out.println("    Running via anonymous class");
            }
        };
        oldWay.run();

        Lesson.section("1C — After Java 8: lambda (concise)");
        Runnable newWay = () -> System.out.println("    Running via lambda!");
        newWay.run();

        Lesson.section("1D — The five lambda forms");
        System.out.println();
        System.out.println("  Form 1 — no parameters:");
        System.out.println("    Runnable r = () -> System.out.println(\"Hello\");");
        Runnable r = () -> System.out.println("    Hello from Form 1");
        r.run();

        System.out.println("\n  Form 2 — one parameter (parentheses optional):");
        System.out.println("    Consumer<String> c = s -> System.out.println(s);");
        Consumer<String> c = s -> System.out.println("    Value: " + s);
        c.accept("Lambda");

        System.out.println("\n  Form 3 — one parameter with explicit type:");
        System.out.println("    Consumer<String> c = (String s) -> System.out.println(s);");
        Consumer<String> c2 = (String s) -> System.out.println("    Typed: " + s);
        c2.accept("Explicit");

        System.out.println("\n  Form 4 — two parameters:");
        System.out.println("    BiFunction<Integer,Integer,Integer> add = (a, b) -> a + b;");
        BiFunction<Integer,Integer,Integer> add = (a, b) -> a + b;
        System.out.println("    add(3, 4) = " + add.apply(3, 4));

        System.out.println("\n  Form 5 — block body (multiple statements, explicit return):");
        System.out.println("    BiFunction<Integer,Integer,String> classify = (a, b) -> {");
        System.out.println("        int sum = a + b;");
        System.out.println("        return sum > 10 ? \"big\" : \"small\";");
        System.out.println("    };");
        BiFunction<Integer,Integer,String> classify = (a, b) -> {
            int sum = a + b;
            return sum > 10 ? "big" : "small";
        };
        System.out.println("    classify(3,4) = " + classify.apply(3, 4));
        System.out.println("    classify(7,8) = " + classify.apply(7, 8));

        Lesson.section("1E — Lambdas as Comparators for sorting");
        List<String> names = new ArrayList<>(List.of("Zara","Alice","Mike","Bob","Carol"));
        System.out.println("  Before: " + names);
        names.sort((a, b) -> a.length() - b.length());          // sort by length
        System.out.println("  By length: " + names);
        names.sort((a, b) -> a.compareTo(b));                   // alphabetic
        System.out.println("  Alphabetic: " + names);
        names.sort(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println("  Length then alpha: " + names);

        Lesson.section("1F — Effectively final: closure captures");
        Lesson.note("A lambda can capture local variables, but they must be 'effectively final'.");
        Lesson.note("'Effectively final' = never reassigned after initialisation.");
        String greeting = "Hello";                // effectively final
        Consumer<String> greet = name -> System.out.println("  " + greeting + ", " + name + "!");
        greet.accept("World");
        greet.accept("jugClass");
        // greeting = "Hi";  // WOULD make the capture fail to compile
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 2 — Built-in Functional Interfaces
    // ════════════════════════════════════════════════════════════════
    static void lesson2_BuiltInInterfaces() {
        Lesson.header(
            "FUNCTIONAL — Lesson 2: Built-in Functional Interfaces",
            "Use the java.util.function package — the standard toolkit for lambdas."
        );

        Lesson.section("2A — Function<T, R>  :  T → R  (transform a value)");
        Function<String, Integer> strLen  = s -> s.length();
        Function<Integer, String> asLabel = n -> "Length=" + n;
        Function<String, Boolean> isLong  = s -> s.length() > 5;

        Lesson.out("strLen.apply(\"Hello\")", strLen.apply("Hello"));
        Lesson.out("isLong.apply(\"elephant\")", isLong.apply("elephant"));
        // andThen: chain — apply strLen, then pass result to asLabel
        Function<String, String> strLenLabel = strLen.andThen(asLabel);
        Lesson.out("strLen.andThen(asLabel).apply(\"Java\")", strLenLabel.apply("Java"));

        Lesson.section("2B — Consumer<T>  :  T → void  (side effect — no return)");
        Consumer<String> log   = s -> System.out.println("  [LOG]   " + s);
        Consumer<String> audit = s -> System.out.println("  [AUDIT] " + s);
        Consumer<String> both  = log.andThen(audit);  // chain — both fire in order
        log.accept("User logged in");
        both.accept("Payment processed");

        Lesson.section("2C — Supplier<T>  :  () → T  (produce / factory / lazy)");
        Supplier<List<String>> listFactory = ArrayList::new;
        Supplier<Double>       random      = Math::random;
        Supplier<String>       greeting    = () -> "Hello at " + System.currentTimeMillis();

        Lesson.out("listFactory.get().class", listFactory.get().getClass().getSimpleName());
        Lesson.out("random.get()", String.format("%.4f", random.get()));
        System.out.println("  Supplier defers execution until .get() is called (lazy evaluation).");

        Lesson.section("2D — Predicate<T>  :  T → boolean  (test a condition)");
        Predicate<String> notEmpty = s -> !s.isEmpty();
        Predicate<String> hasAt    = s -> s.contains("@");
        Predicate<String> hasDot   = s -> s.contains(".");
        Predicate<String> validEmail = notEmpty.and(hasAt).and(hasDot);

        List<String> emails = List.of("alice@mail.com", "badformat", "", "bob@", "carol@test.org");
        System.out.println("  Email validation:");
        emails.forEach(e -> System.out.printf("    %-20s %s%n", e, validEmail.test(e) ? "✓ valid" : "✗ invalid"));

        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> isPos  = n -> n > 0;
        System.out.println("  isEven.and(isPos).test(4):  " + isEven.and(isPos).test(4));
        System.out.println("  isEven.or(isPos).test(-3):  " + isEven.or(isPos).test(-3));
        System.out.println("  isEven.negate().test(3):    " + isEven.negate().test(3));

        Lesson.section("2E — BiFunction, BinaryOperator, UnaryOperator");
        BiFunction<String, Integer, String> repeat = (s, n) -> s.repeat(n);
        BinaryOperator<Integer>             sum    = Integer::sum;
        UnaryOperator<Integer>              square = n -> n * n;

        Lesson.out("repeat.apply(\"Go! \", 3)", repeat.apply("Go! ", 3));
        Lesson.out("sum.apply(10, 20)",         sum.apply(10, 20));
        Lesson.out("square.apply(7)",            square.apply(7));

        Lesson.section("2F — Quick reference table");
        System.out.println("  ┌──────────────────────────────────────────────────────────────┐");
        System.out.println("  │  Interface           Signature        Typical use            │");
        System.out.println("  ├──────────────────────────────────────────────────────────────┤");
        System.out.println("  │  Function<T,R>       T → R            Transform a value      │");
        System.out.println("  │  Consumer<T>         T → void         Print, save, log       │");
        System.out.println("  │  Supplier<T>         () → T           Factory, lazy value    │");
        System.out.println("  │  Predicate<T>        T → boolean      Filter condition       │");
        System.out.println("  │  BiFunction<T,U,R>   (T,U) → R        Two inputs, one out   │");
        System.out.println("  │  UnaryOperator<T>    T → T            Transform, same type   │");
        System.out.println("  │  BinaryOperator<T>   (T,T) → T        Combine, same type     │");
        System.out.println("  └──────────────────────────────────────────────────────────────┘");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 3 — Method References
    // ════════════════════════════════════════════════════════════════
    static void lesson3_MethodReferences() {
        Lesson.header(
            "FUNCTIONAL — Lesson 3: Method References",
            "Use the :: operator to reference an existing method as a lambda."
        );

        Lesson.note("A method reference is shorthand for a lambda that ONLY calls one method.");
        Lesson.note("  lambda:    s -> s.toUpperCase()");
        Lesson.note("  reference: String::toUpperCase    (shorter and more readable)");

        Lesson.section("3A — Kind 1: Static method reference   ClassName::staticMethod");
        System.out.println("  lambda:    x -> Integer.parseInt(x)");
        System.out.println("  reference: Integer::parseInt");
        Function<String, Integer>  parse   = Integer::parseInt;
        Function<Integer, Integer> abs     = Math::abs;
        Function<Double, Double>   sqrt    = Math::sqrt;

        Lesson.out("parse.apply(\"42\")", parse.apply("42"));
        Lesson.out("abs.apply(-7)", abs.apply(-7));
        Lesson.out("sqrt.apply(16.0)", sqrt.apply(16.0));

        Lesson.section("3B — Kind 2: Instance method on arbitrary instance   ClassName::method");
        System.out.println("  lambda:    s -> s.toUpperCase()");
        System.out.println("  reference: String::toUpperCase");
        Function<String, String>    upper    = String::toUpperCase;
        Predicate<String>           isEmpty  = String::isEmpty;
        BiPredicate<String, String> contains = String::contains;

        Lesson.out("upper.apply(\"java\")", upper.apply("java"));
        Lesson.out("isEmpty.test(\"\")", isEmpty.test(""));
        Lesson.out("contains.test(\"java\",\"av\")", contains.test("java", "av"));

        List<String> words = new ArrayList<>(List.of("Banana","apple","CHERRY","date"));
        words.replaceAll(String::toLowerCase);
        words.sort(String::compareToIgnoreCase);
        System.out.println("  replaceAll(toLowerCase) + sort(ignoreCase): " + words);

        Lesson.section("3C — Kind 3: Instance method on specific object   instance::method");
        System.out.println("  lambda:    x -> myList.contains(x)");
        System.out.println("  reference: myList::contains");
        List<String>       allowed   = List.of("Java", "Python", "Kotlin");
        Predicate<String>  isAllowed = allowed::contains;
        String prefix = ">>> ";
        Function<String, String> addPrefix = prefix::concat;

        List<String> langs = List.of("Java","Ruby","Python","Go");
        System.out.println("  Allowed languages: " + allowed);
        langs.forEach(lang -> System.out.println("    " + lang + " → " + (isAllowed.test(lang) ? "✓" : "✗")));
        System.out.println("  addPrefix('important'): " + addPrefix.apply("important"));

        Lesson.section("3D — Kind 4: Constructor reference   ClassName::new");
        System.out.println("  lambda:    () -> new ArrayList<>()");
        System.out.println("  reference: ArrayList::new");
        Supplier<List<String>>          listMaker = ArrayList::new;
        Function<String, StringBuilder> sbMaker   = StringBuilder::new;
        IntFunction<int[]>              arrMaker  = int[]::new;

        List<String> fresh = listMaker.get();
        fresh.add("Made by constructor ref");
        System.out.println("  listMaker.get(): " + fresh);
        System.out.println("  sbMaker.apply(\"Hello\"): " + sbMaker.apply("Hello"));
        System.out.println("  arrMaker.apply(5).length: " + arrMaker.apply(5).length);

        Lesson.section("3E — Summary: when to use each kind");
        System.out.println("  ClassName::staticMethod   → wraps a static utility method");
        System.out.println("  ClassName::instanceMethod → applies a method of the parameter itself");
        System.out.println("  object::instanceMethod    → captures a specific object and its state");
        System.out.println("  ClassName::new            → creates new instances (factory pattern)");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 4 — Composing Functions and Predicates
    // ════════════════════════════════════════════════════════════════
    static void lesson4_Composition() {
        Lesson.header(
            "FUNCTIONAL — Lesson 4: Composing Functions and Predicates",
            "Build complex logic by chaining simple functions — no nesting required."
        );

        Lesson.section("4A — Function.andThen() — apply f, then g");
        Lesson.note("f.andThen(g) means: apply f first, pass result to g.");
        Function<Integer, Integer> times2 = n -> n * 2;
        Function<Integer, Integer> plus3  = n -> n + 3;
        Function<Integer, String>  label  = n -> "result=" + n;

        Function<Integer, String> pipeline = times2.andThen(plus3).andThen(label);
        System.out.println("  times2.andThen(plus3).andThen(label).apply(5):");
        System.out.println("    5 × 2 = 10  →  10 + 3 = 13  →  result=13");
        System.out.println("    = " + pipeline.apply(5));

        Lesson.section("4B — Function.compose() — apply g first, then f");
        Lesson.note("f.compose(g) means: apply g first, then f. Opposite of andThen.");
        Function<Integer, Integer> addFirst  = n -> n + 3;
        Function<Integer, Integer> thenDouble = n -> n * 2;
        Function<Integer, Integer> composed  = thenDouble.compose(addFirst);
        System.out.println("  thenDouble.compose(addFirst).apply(5):");
        System.out.println("    5 + 3 = 8  →  8 × 2 = 16");
        System.out.println("    = " + composed.apply(5));

        Lesson.section("4C — Predicate composition: and / or / negate");
        Predicate<String> notBlank = s -> !s.isBlank();
        Predicate<String> hasAt    = s -> s.contains("@");
        Predicate<String> hasDot   = s -> s.contains(".");
        Predicate<String> shortStr = s -> s.length() < 6;
        Predicate<String> validEmail = notBlank.and(hasAt).and(hasDot);

        List<String> inputs = List.of("a@b.c", "hello@world.com", "bad", "x@y.io", "");
        System.out.println("  Email validation pipeline (notBlank AND hasAt AND hasDot):");
        inputs.forEach(s -> System.out.printf("    %-18s valid=%-5b  short=%b%n",
            "\"" + s + "\"", validEmail.test(s), shortStr.test(s)));

        Lesson.section("4D — Chained Comparator (the most common real-world composition)");
        record Employee(String name, String dept, int salary) {}
        List<Employee> employees = List.of(
            new Employee("Alice", "Engineering", 90000),
            new Employee("Bob",   "Engineering", 80000),
            new Employee("Carol", "Marketing",   70000),
            new Employee("Dave",  "Engineering", 80000),
            new Employee("Eve",   "Marketing",   75000)
        );

        Comparator<Employee> byDept   = Comparator.comparing(Employee::dept);
        Comparator<Employee> bySalary = Comparator.comparingInt(Employee::salary).reversed();
        Comparator<Employee> byName   = Comparator.comparing(Employee::name);

        System.out.println("  Sorted: department ASC → salary DESC → name ASC:");
        employees.stream()
            .sorted(byDept.thenComparing(bySalary).thenComparing(byName))
            .forEach(e -> System.out.printf("    %-8s %-12s $%,d%n",
                e.name(), e.dept(), e.salary()));

        Lesson.section("4E — Text processing pipeline using andThen");
        Function<String, String> trim    = String::trim;
        Function<String, String> lower   = String::toLowerCase;
        Function<String, String> noPunct = s -> s.replaceAll("[^a-z0-9 ]", "");
        Function<String, String[]> splitWords = s -> s.split("\\s+");
        Function<String[], String> joinDash   = arr -> String.join("-", arr);
        Function<String, String> slugify =
            trim.andThen(lower).andThen(noPunct).andThen(joinDash.compose(splitWords));

        String[] titles = {"  Hello, World! ", "Java 17 Features & Updates", "jugClass — Module 5"};
        System.out.println("  URL slug generator:");
        for (String t : titles) {
            System.out.println("    \"" + t.trim() + "\" → " + slugify.apply(t));
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 5 — Higher-Order Functions & Strategy Pattern
    // ════════════════════════════════════════════════════════════════
    static void lesson5_HigherOrder() {
        Lesson.header(
            "FUNCTIONAL — Lesson 5: Higher-Order Functions & Strategy Pattern",
            "Accept and return functions to build flexible, reusable code."
        );

        Lesson.section("5A — Higher-Order Functions: map, filter, reduce from scratch");
        Lesson.note("A Higher-Order Function (HOF) takes a function OR returns a function.");
        Lesson.note("This is exactly what the Streams API does internally — we build it manually.");
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("  map(n → n²):         " + map(nums, n -> n * n));
        System.out.println("  filter(even):        " + filter(nums, n -> n % 2 == 0));
        int sum     = reduce(nums, 0, Integer::sum);
        int product = reduce(List.of(1,2,3,4,5), 1, (a,b) -> a*b);
        System.out.println("  reduce(sum):         " + sum);
        System.out.println("  reduce(product 1-5): " + product);

        Lesson.section("5B — Returning a function (factory pattern)");
        Lesson.note("A method can return a Function — the caller gets a ready-made tool.");
        Function<Integer, Integer> add10  = adder(10);
        Function<Integer, Integer> times3 = multiplier(3);

        System.out.println("  adder(10).apply(5):    " + add10.apply(5));
        System.out.println("  multiplier(3).apply(7): " + times3.apply(7));

        // Build a custom greeting factory
        Function<String, Function<String, String>> greetFactory =
            greeting -> name -> greeting + ", " + name + "!";
        Function<String, String> hello   = greetFactory.apply("Hello");
        Function<String, String> welcome = greetFactory.apply("Welcome");
        System.out.println("  hello.apply('Alice'):   " + hello.apply("Alice"));
        System.out.println("  welcome.apply('class'): " + welcome.apply("class"));

        Lesson.section("5C — Strategy Pattern: swap algorithms at runtime with lambdas");
        Lesson.note("The Strategy pattern lets you swap algorithms at runtime.");
        Lesson.note("With lambdas, each strategy IS a lambda — no separate class needed.");

        @FunctionalInterface interface DiscountStrategy { double apply(double price, int qty); }

        Map<String, DiscountStrategy> discounts = new LinkedHashMap<>();
        discounts.put("No discount",       (p, q) -> p * q);
        discounts.put("10% off",           (p, q) -> p * q * 0.90);
        discounts.put("Buy 2 get 1 free",  (p, q) -> p * (q - q / 3.0));
        discounts.put("Bulk ≥5 → 20% off", (p, q) -> p * q * (q >= 5 ? 0.80 : 1.0));
        discounts.put("Flat $5 off",       (p, q) -> Math.max(0, p * q - 5));

        double price = 25.0; int qty = 6;
        System.out.printf("  Price $%.2f × qty %d:%n", price, qty);
        discounts.forEach((name, s) ->
            System.out.printf("    %-22s → $%.2f%n", name, s.apply(price, qty)));

        Lesson.section("5D — Memoization: cache results with computeIfAbsent");
        Lesson.note("Memoization caches the result of a pure function — same input → cached output.");
        Lesson.note("Implemented with computeIfAbsent: compute only if the key is absent.");
        Map<Long, Long> memo = new HashMap<>();
        System.out.println("  Fibonacci (memoized):");
        for (long n : new long[]{5, 10, 20, 30, 40}) {
            System.out.printf("    fib(%2d) = %10d%n", n, fibMemo(n, memo));
        }
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    static <T, R> List<R> map(List<T> list, Function<T, R> fn) {
        List<R> r = new ArrayList<>();
        for (T t : list) r.add(fn.apply(t));
        return r;
    }

    static <T> List<T> filter(List<T> list, Predicate<T> pred) {
        List<T> r = new ArrayList<>();
        for (T t : list) if (pred.test(t)) r.add(t);
        return r;
    }

    static <T> T reduce(List<T> list, T identity, BinaryOperator<T> acc) {
        T r = identity;
        for (T t : list) r = acc.apply(r, t);
        return r;
    }

    static Function<Integer, Integer> adder(int n) { return x -> x + n; }
    static Function<Integer, Integer> multiplier(int n) { return x -> x * n; }

    static long fibMemo(long n, Map<Long, Long> memo) {
        if (n <= 1) return n;
        return memo.computeIfAbsent(n, k -> fibMemo(k - 1, memo) + fibMemo(k - 2, memo));
    }
}
