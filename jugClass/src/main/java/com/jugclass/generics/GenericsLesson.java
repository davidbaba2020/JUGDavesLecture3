package com.jugclass.generics;

import com.jugclass.Lesson;
import java.util.*;

/*
 * ╔══════════════════════════════════════════════════════════════════════════╗
 * ║  MODULE 3 — Generics                                                     ║
 * ║                                                                          ║
 * ║  Content derived from your uploaded classes:                             ║
 * ║    GenericDemo2 → maxValue() with bounded type param   (Lesson 2)        ║
 * ║    GenericDemo3 → Generic Box class                    (Lesson 1)        ║
 * ║    GenericDemo4 → Wildcards extends/super, PECS        (Lesson 4)        ║
 * ║    GenericDemo5 → Type erasure and raw types           (Lesson 5)        ║
 * ║                                                                          ║
 * ║  WHY GENERICS THIRD?                                                     ║
 * ║  Collections, Streams and Functional interfaces ALL use generics.        ║
 * ║  Learning generics before those modules makes the syntax readable.       ║
 * ╚══════════════════════════════════════════════════════════════════════════╝
 */
public class GenericsLesson {

    public static final String[] LESSONS = {
        "[Beginner]      Generic Classes — the Box<T> pattern (from GenericDemo3)",
        "[Beginner]      Bounded Type Parameters — <T extends Comparable<T>> (GenericDemo2)",
        "[Intermediate]  Generic Methods — swap, max, zip",
        "[Intermediate]  Wildcards — ?, extends, super and PECS (GenericDemo4)",
        "[Advanced]      Type Erasure & Raw Types — what the JVM really sees (GenericDemo5)"
    };

    public static void run(int index) {
        switch (index) {
            case 0 -> lesson1_GenericClasses();
            case 1 -> lesson2_BoundedTypes();
            case 2 -> lesson3_GenericMethods();
            case 3 -> lesson4_Wildcards();
            case 4 -> lesson5_TypeErasure();
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 1 — Generic Classes
    //
    // SOURCE: Your GenericDemo3.java
    //
    // KEY CONCEPTS:
    //   • <T> is a TYPE PARAMETER — a placeholder filled in at compile time
    //   • Without generics you'd use Object and need explicit casting
    //   • With generics the compiler enforces the type for you
    // ════════════════════════════════════════════════════════════════
    static void lesson1_GenericClasses() {
        Lesson.header(
            "GENERICS — Lesson 1: Generic Classes (Box<T>)",
            "Write one class that safely works with any type — no casting required."
        );

        Lesson.section("1A — The problem WITHOUT generics");
        System.out.println("  Using Object — the old (unsafe) way:");
        System.out.println("    Object box = \"Hello\";");
        System.out.println("    String s = (String) box;  // cast needed — could fail at runtime");
        System.out.println("    Integer n = (Integer) box; // ClassCastException at runtime!");
        System.out.println();
        Lesson.note("The compiler has no idea what type is inside — all type errors are RUNTIME bugs.");

        Lesson.section("1B — The Box<T> generic class (your GenericDemo3)");
        System.out.println("  class Box<T> {");
        System.out.println("      private T t;");
        System.out.println("      public void set(T t)  { this.t = t; }");
        System.out.println("      public T    get()      { return t; }");
        System.out.println("  }");
        System.out.println();
        System.out.println("  T is the TYPE PARAMETER — it is filled in when you create the box:");

        // Replicated from your GenericDemo3.java
        Box<Integer> integerBox = new Box<Integer>();
        Box<String>  stringBox  = new Box<>();        // diamond <> infers String

        integerBox.set(10);
        // integerBox.set("ten");   // ← WOULD NOT COMPILE — compiler enforces Integer
        stringBox.set("Hello World");
        // stringBox.set(10);       // ← WOULD NOT COMPILE — compiler enforces String

        Integer integer = integerBox.get();   // NO CAST NEEDED
        String  string  = stringBox.get();    // NO CAST NEEDED

        System.out.printf("  Integer Value: %d%n", integer);
        System.out.printf("  String  Value: %s%n", string);

        Lesson.section("1C — Multiple type parameters — Pair<K, V>");
        Lesson.note("You can have more than one type parameter — common convention: K=Key, V=Value.");
        Pair<String, Integer> studentScore = new Pair<>("Alice", 95);
        Pair<String, Boolean> passStatus   = new Pair<>("Bob",  true);
        System.out.println("  studentScore: " + studentScore);
        System.out.println("  passStatus:   " + passStatus);

        Lesson.section("1D — Type safety comparison");
        System.out.println("  Compile-time catch (generics):");
        Lesson.compileError("integerBox.set(\"text\")",
                            "incompatible types: String cannot be converted to Integer");
        System.out.println();
        System.out.println("  Runtime catch (Object-based) — much worse:");
        System.out.println("    Compiles fine, crashes with ClassCastException when you run it.");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 2 — Bounded Type Parameters
    //
    // SOURCE: Your GenericDemo2.java  (maxValue method)
    //
    // KEY CONCEPTS:
    //   • <T extends X>  — T must be X or a subclass/implementor of X
    //   • Lets you call X's methods on T inside the generic code
    //   • Multiple bounds: <T extends Comparable<T> & Cloneable>
    // ════════════════════════════════════════════════════════════════
    static void lesson2_BoundedTypes() {
        Lesson.header(
            "GENERICS — Lesson 2: Bounded Type Parameters",
            "Restrict which types can be used as T so you can call their methods."
        );

        Lesson.section("2A — <T extends Comparable<T>> — your GenericDemo2 code");
        Lesson.note("<T extends Comparable<T>> means T must implement Comparable.");
        Lesson.note("This lets us call compareTo() on T inside the method.");
        System.out.println("  Method signature:");
        System.out.println("    public static <T extends Comparable<T>> T maxValue(T x, T y, T z)");
        System.out.println();

        // Exactly from your GenericDemo2 — works for int, double, String
        System.out.printf("  Max of %d, %d, %d     = %d%n", 1, 2, 3,     maxValue(1, 2, 3));
        System.out.printf("  Max of %.1f, %.1f, %.1f = %.1f%n", 1.1, 2.2, 3.3, maxValue(1.1, 2.2, 3.3));
        System.out.printf("  Max of %s, %s, %s = %s%n",
                "Audi", "Acura", "Aston Martin", maxValue("Audi", "Acura", "Aston Martin"));

        Lesson.section("2B — How compareTo() works under the hood");
        System.out.println("  compareTo() returns:");
        System.out.println("    < 0  → 'this' comes BEFORE the other");
        System.out.println("    = 0  → they are EQUAL");
        System.out.println("    > 0  → 'this' comes AFTER the other");
        System.out.println();
        System.out.println("  \"Audi\".compareTo(\"Acura\") = " + "Audi".compareTo("Acura"));
        System.out.println("  \"Acura\".compareTo(\"Audi\") = " + "Acura".compareTo("Audi"));

        Lesson.section("2C — Without the bound — what breaks?");
        Lesson.compileError("<T> T maxValue(T x, T y, T z) { if (x.compareTo(y) ...) }",
                            "T has no compareTo method — it is just Object");
        Lesson.note("The bound <T extends Comparable<T>> is the key that unlocks compareTo().");

        Lesson.section("2D — Upper bound on a class: NumberBox<T extends Number>");
        Lesson.note("T must be Number or a subtype: Integer, Double, Long, Float.");
        NumberBox<Integer> ib = new NumberBox<>(7);
        NumberBox<Double>  db = new NumberBox<>(3.14);
        System.out.println("  Integer box doubled: " + ib.doubled());
        System.out.println("  Double  box doubled: " + db.doubled());
        // NumberBox<String> sb = new NumberBox<>("Hi"); // WOULD NOT COMPILE
        Lesson.compileError("new NumberBox<String>(\"Hi\")",
                            "String is not a subtype of Number");

        Lesson.section("2E — Multiple bounds (comment from GenericDemo2)");
        System.out.println("  Syntax: <T extends Comparable<T> & Cloneable>");
        System.out.println("  T must implement BOTH Comparable AND Cloneable.");
        System.out.println("  Only ONE class bound allowed (first), then any number of interface bounds.");
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 3 — Generic Methods
    // ════════════════════════════════════════════════════════════════
    static void lesson3_GenericMethods() {
        Lesson.header(
            "GENERICS — Lesson 3: Generic Methods",
            "Write standalone generic methods whose type parameter is separate from the class."
        );

        Lesson.section("3A — A generic method has <T> before the return type");
        System.out.println("  static <T> void swap(T[] arr, int i, int j) { ... }");
        System.out.println("  The <T> here belongs to THIS METHOD, not to any class.");
        System.out.println("  The compiler INFERS T from the argument you pass.");
        System.out.println();

        String[]  words   = {"Apple", "Banana", "Cherry", "Date"};
        Integer[] numbers = {10, 20, 30, 40};

        System.out.println("  Before swap: " + Arrays.toString(words));
        swap(words, 0, 3);
        System.out.println("  After swap(0,3): " + Arrays.toString(words));

        System.out.println("  Before swap: " + Arrays.toString(numbers));
        swap(numbers, 1, 2);
        System.out.println("  After swap(1,2): " + Arrays.toString(numbers));

        Lesson.section("3B — Generic clamp: keep a value within [min, max]");
        System.out.println("  clamp(15, 1, 10) = " + clamp(15, 1, 10));
        System.out.println("  clamp(5,  1, 10) = " + clamp(5,  1, 10));
        System.out.println("  clamp(-3, 1, 10) = " + clamp(-3, 1, 10));
        System.out.println("  clamp('z', 'a', 'm') = " + clamp('z', 'a', 'm'));

        Lesson.section("3C — Generic zip: pair two lists element by element");
        List<String>  keys = List.of("name", "age", "city");
        List<Object>  vals = List.of("Alice", 22, "Lagos");
        List<String>  zipped = zip(keys, vals);
        System.out.println("  zip(keys, vals): " + zipped);

        Lesson.section("3D — Generic flatten: List<List<T>> → List<T>");
        List<List<Integer>> nested = List.of(List.of(1,2,3), List.of(4,5), List.of(6,7,8,9));
        System.out.println("  nested:  " + nested);
        System.out.println("  flatten: " + flatten(nested));
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 4 — Wildcards
    //
    // SOURCE: Your GenericDemo4.java  (processElements, processElements2)
    //
    // KEY CONCEPTS:
    //   • <?> — unknown type — READ ONLY
    //   • <? extends X> — X or subtype — PRODUCER (read from it)
    //   • <? super X>   — X or supertype — CONSUMER (write to it)
    //   • PECS mnemonic: Producer Extends, Consumer Super
    // ════════════════════════════════════════════════════════════════
    static void lesson4_Wildcards() {
        Lesson.header(
            "GENERICS — Lesson 4: Wildcards (?, extends, super)",
            "Use wildcards to write methods that work on collections of related types."
        );

        Lesson.section("4A — Class hierarchy used in this lesson (from GenericDemo4)");
        System.out.println("  class Parent {}");
        System.out.println("  class Child extends Parent { void childSpecificMethod() {} }");
        System.out.println("  class Grandchild extends Child {}");
        System.out.println();
        System.out.println("  Inheritance: Object ← Parent ← Child ← Grandchild");

        Lesson.section("4B — The problem: List<Child> is NOT a List<Parent>");
        Lesson.note("Even though Child extends Parent, List<Child> is NOT a subtype of List<Parent>.");
        System.out.println();
        Lesson.compileError("processParentElements(children)",
            "List<Child> cannot be passed to List<Parent> parameter (your GenericDemo4, line 10)");
        System.out.println();
        System.out.println("  Why? Imagine if it were allowed:");
        System.out.println("    List<Child> kids = new ArrayList<>();");
        System.out.println("    List<Parent> parents = kids;       // if this compiled...");
        System.out.println("    parents.add(new Parent());         // ...this would corrupt the list!");

        Lesson.section("4C — <? extends Parent> — Upper bounded wildcard (PRODUCER)");
        System.out.println("  From your GenericDemo4:");
        System.out.println("    public static void processElements(List<? extends Parent> elements) {");
        System.out.println("      Parent parent = elements.get(0);  // OK — you know it's a Parent");
        System.out.println("      // elements.add(new Child());     // COMPILE ERROR — not safe to add");
        System.out.println("    }");
        System.out.println();
        Lesson.note("extends wildcard: you can READ elements as Parent, but you CANNOT ADD.");
        Lesson.note("Mnemonic — PRODUCER Extends: the list PRODUCES elements for you to read.");
        System.out.println();

        List<ChildDemo> children = new ArrayList<>(List.of(new ChildDemo(), new ChildDemo()));
        processElements(children);   // works — mirrors GenericDemo4
        System.out.println("  processElements(List<Child>) — accepted ✓");
        // processParentElements(children);   // would fail — mirrors GenericDemo4

        Lesson.section("4D — <? super Child> — Lower bounded wildcard (CONSUMER)");
        System.out.println("  From your GenericDemo4:");
        System.out.println("    public static void processElements2(List<? super Child> elements) {");
        System.out.println("      elements.add(new Child());       // OK");
        System.out.println("      elements.add(new Grandchild());  // OK (subtype of Child)");
        System.out.println("      // elements.add(new Parent());   // COMPILE ERROR");
        System.out.println("      Object elem = elements.get(0);   // only safe as Object");
        System.out.println("    }");
        System.out.println();
        Lesson.note("super wildcard: you can ADD Child (or subtype), but READ only as Object.");
        Lesson.note("Mnemonic — CONSUMER Super: the list CONSUMES elements you write to it.");

        List<ParentDemo> parents  = new ArrayList<>();
        List<ChildDemo>  children2 = new ArrayList<>();
        processElements2(parents);     // List<Parent> — super of Child ✓
        processElements2(children2);   // List<Child> ✓
        System.out.println("  processElements2(List<Parent>) — accepted ✓");
        System.out.println("  processElements2(List<Child>)  — accepted ✓");

        List<GrandchildDemo> grandchildren = new ArrayList<>();
        // processElements2(grandchildren);  // WOULD NOT COMPILE — Grandchild is below Child
        Lesson.compileError("processElements2(List<Grandchild>)",
                            "Grandchild is a SUBTYPE of Child, not a supertype");

        Lesson.section("4E — PECS summary");
        System.out.println("  ┌─────────────────────────────────────────────────────────┐");
        System.out.println("  │  PECS = Producer Extends, Consumer Super                │");
        System.out.println("  │                                                         │");
        System.out.println("  │  ? extends T  → you READ from the collection (Producer) │");
        System.out.println("  │  ? super T    → you WRITE to the collection (Consumer)  │");
        System.out.println("  │  ?            → you only need size() or iteration       │");
        System.out.println("  └─────────────────────────────────────────────────────────┘");

        Lesson.section("4F — Unbounded wildcard <?> — printAll");
        List<Integer> ints   = List.of(1, 2, 3);
        List<String>  strs   = List.of("a", "b", "c");
        System.out.print("  printAll(ints):    "); printAll(ints);
        System.out.print("  printAll(strings): "); printAll(strs);
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 5 — Type Erasure & Raw Types
    //
    // SOURCE: Your GenericDemo5.java
    //
    // KEY CONCEPTS:
    //   • Generic info is ERASED at compile time — the JVM sees Object
    //   • Raw types bypass generics — dangerous, avoid in new code
    //   • ClassCastException at runtime is the penalty
    // ════════════════════════════════════════════════════════════════
    static void lesson5_TypeErasure() {
        Lesson.header(
            "GENERICS — Lesson 5: Type Erasure & Raw Types",
            "Understand what the JVM actually sees and why raw types are dangerous."
        );

        Lesson.section("5A — Type Erasure: generics are compile-time only");
        Lesson.note("After compilation, all <T>, <String>, <Integer> are erased to Object.");
        Lesson.note("The JVM has NO idea at runtime that List<String> was ever String.");
        System.out.println();
        System.out.println("  Source code:     List<String> names = new ArrayList<>();");
        System.out.println("  After erasure:   List         names = new ArrayList();   (JVM view)");
        System.out.println();
        System.out.println("  The compiler inserts invisible casts when you call .get():");
        System.out.println("    String s = names.get(0);");
        System.out.println("    becomes: String s = (String) names.get(0);  // inserted by compiler");

        Lesson.section("5B — Raw types — your GenericDemo5 code");
        Lesson.note("A RAW TYPE is a generic class used WITHOUT its type parameter.");
        Lesson.note("Raw types exist only for backward compatibility with pre-Java-5 code.");
        System.out.println();
        System.out.println("  From GenericDemo5:");
        System.out.println("    List<Integer> integers = new ArrayList<>();");
        System.out.println("    List list = new ArrayList();   // RAW — no <Integer>");
        System.out.println("    list = integers;               // raw List can hold a typed list");
        System.out.println("    list.add(\"some string\");       // compiles with a WARNING");
        System.out.println("                                   // but corrupts integers!");
        System.out.println();

        // Replicated from your GenericDemo5 — we catch the ClassCastException safely
        List<Integer> integers = new ArrayList<>();
        integers.add(42);

        @SuppressWarnings({"unchecked", "rawtypes"})
        List list = new ArrayList();   // raw type — this is exactly GenericDemo5
        list = integers;
        list.add("some string");       // bypasses generics — corrupt!

        try {
            Integer corrupted = integers.get(1);  // get(1) is "some string" → CCE
            System.out.println("  Got: " + corrupted);
        } catch (ClassCastException e) {
            System.out.println("  ✓ Caught ClassCastException (exactly as GenericDemo5 shows):");
            System.out.println("    This is the runtime penalty for using raw types.");
        }

        Lesson.section("5C — Why instanceof cannot check generic type at runtime");
        List<String> strList = new ArrayList<>();
        Lesson.compileError("strList instanceof List<String>",
            "Cannot use generic type in instanceof — erased at runtime");
        System.out.println("  Correct:  strList instanceof List          ← works (raw check)");
        System.out.println("  Incorrect: strList instanceof List<String> ← compile error");
        System.out.println("  Result: " + (strList instanceof List));

        Lesson.section("5D — Rules for dealing with type erasure");
        System.out.println("  1. NEVER use raw types in new code — always supply type parameters.");
        System.out.println("  2. Treat compiler 'unchecked' warnings as errors — fix them.");
        System.out.println("  3. You cannot create generic arrays: new T[] — use List<T> instead.");
        System.out.println("  4. Static fields cannot use T — T is per-instance, static is per-class.");
        Lesson.compileError("static T globalValue",
            "T is not defined in a static context");

        Lesson.section("5E — Type tokens — the runtime workaround");
        System.out.println("  Pass Class<T> explicitly when you need type info at runtime:");
        System.out.println("    <T> T convert(Object obj, Class<T> type) {");
        System.out.println("        return type.cast(obj);");
        System.out.println("    }");
        System.out.println("    convert(\"Hello\", String.class) → \"Hello\"");
        System.out.println("    convert(42, Integer.class)     → 42");
    }

    // ── Generic classes used as examples ────────────────────────────────────

    static class Box<T> {
        private T t;
        public void set(T t) { this.t = t; }
        public T    get()    { return t; }
        @Override public String toString() { return "Box[" + t + "]"; }
    }

    static class Pair<K, V> {
        private final K key; private final V value;
        Pair(K key, V value) { this.key = key; this.value = value; }
        @Override public String toString() { return "(" + key + ", " + value + ")"; }
    }

    static class NumberBox<T extends Number> {
        private final T value;
        NumberBox(T value) { this.value = value; }
        double doubled() { return value.doubleValue() * 2; }
    }

    // Hierarchy classes mirroring GenericDemo4
    static class ParentDemo    {}
    static class ChildDemo     extends ParentDemo { void childSpecificMethod() {} }
    static class GrandchildDemo extends ChildDemo {}

    // ── Generic methods ──────────────────────────────────────────────────────

    // From GenericDemo2 — finds max of three Comparable values
    public static <T extends Comparable<T>> T maxValue(T x, T y, T z) {
        T max = x;
        if (y.compareTo(max) > 0) max = y;
        if (z.compareTo(max) > 0) max = z;
        return max;
    }

    static <T> void swap(T[] arr, int i, int j) {
        T tmp = arr[i]; arr[i] = arr[j]; arr[j] = tmp;
    }

    static <T extends Comparable<T>> T clamp(T val, T lo, T hi) {
        if (val.compareTo(lo) < 0) return lo;
        if (val.compareTo(hi) > 0) return hi;
        return val;
    }

    static <A, B> List<String> zip(List<A> as, List<B> bs) {
        List<String> result = new ArrayList<>();
        int len = Math.min(as.size(), bs.size());
        for (int i = 0; i < len; i++) result.add(as.get(i) + "=" + bs.get(i));
        return result;
    }

    static <T> List<T> flatten(List<List<T>> nested) {
        List<T> flat = new ArrayList<>();
        for (List<T> inner : nested) flat.addAll(inner);
        return flat;
    }

    // Mirrors GenericDemo4
    static void processParentElements(List<ParentDemo> parents) {}

    static void processElements(List<? extends ParentDemo> elements) {
        ParentDemo parent = elements.get(0);    // OK — reading as Parent
        // elements.add(new ChildDemo());        // WOULD NOT COMPILE
        elements.add(null);                      // only null is allowed
    }

    static void processElements2(List<? super ChildDemo> elements) {
        Object element = elements.get(0);        // only Object on read
        elements.add(new ChildDemo());           // OK — writing Child
        elements.add(new GrandchildDemo());      // OK — subtype of Child
    }

    static void printAll(List<?> list) {
        for (Object o : list) System.out.print(o + " ");
        System.out.println();
    }
}
