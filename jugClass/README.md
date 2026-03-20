# jugClass — Java Teaching Console Application

An interactive, menu-driven console application built for teaching Java in a
university or user group setting. Students navigate lessons at their own pace;
lecturers can live-code alongside the output.

---

## Quick Start

### Requirements
- **Java 17+** (uses `record`, text blocks, pattern variables)
- **Maven 3.8+**
- **IntelliJ IDEA** (Community or Ultimate) — recommended

### Open in IntelliJ
1. Unzip `jugClass.zip`
2. **File → Open** → select the `jugClass` folder
3. IntelliJ detects `pom.xml` automatically → click **Trust Project**
4. **File → Project Structure → SDK** → choose Java 17 or later
5. Right-click `src/main/java/com/jugclass/Main.java` → **Run 'Main.main()'**

### Run from Terminal
```bash
# Navigate to project folder
cd jugClass

# Run directly (no jar needed)
mvn exec:java

# Build and run the jar
mvn package
java -jar target/jugClass.jar

# Run all 35 unit tests
mvn test

# Clean build
mvn clean package
```

---

## Project Structure

```
jugClass/
├── pom.xml                                         ← Maven build file
├── README.md                                       ← this file
└── src/
    ├── main/java/com/jugclass/
    │   ├── Main.java                               ← entry point + menu system
    │   ├── Lesson.java                             ← shared print utilities
    │   ├── arrays/
    │   │   └── ArraysLesson.java                   ← Module 1 (5 lessons)
    │   ├── exceptions/
    │   │   └── ExceptionsLesson.java               ← Module 2 (5 lessons)
    │   ├── generics/
    │   │   └── GenericsLesson.java                 ← Module 3 (5 lessons)
    │   ├── collections/
    │   │   └── CollectionsLesson.java              ← Module 4 (5 lessons)
    │   ├── functional/
    │   │   └── FunctionalLesson.java               ← Module 5 (5 lessons)
    │   └── streams/
    │       └── StreamsLesson.java                  ← Module 6 (5 lessons)
    └── test/java/com/jugclass/
        └── jugClassTest.java                       ← 35 JUnit 5 tests
```

---

## Learning Path & Module Guide

Work through modules **in order** — each one builds on the previous.

---

### Module 1 — Arrays
**Why first?** Arrays are the simplest data structure in Java. Every higher-level
structure (ArrayList, HashMap, Stream) is built on top of arrays internally.
Understanding arrays builds the mental model for everything that follows.

| Lesson | Level | Topic |
|--------|-------|-------|
| 1 | Beginner | Declaration & Initialisation — memory allocation, default values, `length` |
| 2 | Beginner | Traversal & Manipulation — read, write, classic for, for-each, mutation |
| 3 | Intermediate | Sorting & Searching — `Arrays.sort`, `binarySearch`, `fill`, `equals` |
| 4 | Intermediate | Multidimensional Arrays — 2D grids, jagged arrays, transpose |
| 5 | Advanced | Common Algorithms — reverse (two-pointer), rotate, two-sum, second-largest |

**Key facts:**
- Array size is fixed at creation — use `ArrayList` if you need dynamic sizing
- Indices: `0` to `length - 1` — `arr[length]` throws `ArrayIndexOutOfBoundsException`
- Arrays are reference types — assigning `b = a` does NOT copy; use `Arrays.copyOf()`
- `Arrays.binarySearch()` requires the array to be **sorted first**

---

### Module 2 — Exceptions
**Why second?** Before learning complex APIs, students need to understand how Java
handles runtime failures. Every subsequent module throws or catches exceptions —
understanding them early prevents confusion.

| Lesson | Level | Topic |
|--------|-------|-------|
| 1 | Beginner | Exception Hierarchy — checked vs unchecked, Error vs Exception |
| 2 | Beginner | try-catch-finally — catching, multiple catches, try-with-resources |
| 3 | Intermediate | throw & throws — signalling errors from your own code |
| 4 | Intermediate | Multi-catch & Exception chaining — `catch (A | B e)`, preserving root cause |
| 5 | Advanced | Custom Exceptions — domain-specific types, checked vs unchecked design |

**Key facts:**
- **Checked exceptions**: compiler forces you to handle them (`IOException`, `SQLException`)
- **Unchecked (RuntimeException)**: optional to catch; usually a programming bug (`NPE`, `CCE`)
- **Error**: never catch — JVM-level failure (`OutOfMemoryError`, `StackOverflowError`)
- `finally` always runs — use it for cleanup (close files, release locks)
- `try-with-resources` (Java 7+) is the modern way to close `AutoCloseable` resources
- When chaining: `throw new ServiceException("msg", originalException)` — always attach cause

---

### Module 3 — Generics
**Why third?** Collections, Streams, and Functional interfaces all use generics.
Learning generics before those modules makes the `<T>`, `<K,V>` syntax readable.

> **Note:** This module directly incorporates content from your uploaded classes:
> - `GenericDemo3` → **Lesson 1** (generic Box class)
> - `GenericDemo2` → **Lesson 2** (bounded `maxValue` method)
> - `GenericDemo4` → **Lesson 4** (wildcards, extends/super, PECS)
> - `GenericDemo5` → **Lesson 5** (type erasure, raw types)

| Lesson | Level | Topic |
|--------|-------|-------|
| 1 | Beginner | Generic Classes — `Box<T>`, `Pair<K,V>`, type safety vs Object |
| 2 | Beginner | Bounded Type Parameters — `<T extends Comparable<T>>`, `maxValue` |
| 3 | Intermediate | Generic Methods — `swap`, `clamp`, `zip`, `flatten` |
| 4 | Intermediate | Wildcards — `?`, `? extends`, `? super`, PECS (GenericDemo4) |
| 5 | Advanced | Type Erasure & Raw Types — JVM view, ClassCastException trap (GenericDemo5) |

**Key facts:**
- `<T>` is a placeholder replaced at compile time — the JVM sees `Object` after erasure
- `<T extends X>` lets you call X's methods on T inside the generic code
- **PECS**: *Producer Extends* (read from collection), *Consumer Super* (write to collection)
- Raw types (no `<T>`) bypass generics — compile with warnings and crash at runtime
- `List<Child>` is **not** a subtype of `List<Parent>` — this is why wildcards exist

**Wildcard rules:**

| Wildcard | Meaning | Can read as | Can add |
|----------|---------|------------|---------|
| `<?>` | any type | `Object` | only `null` |
| `<? extends T>` | T or subtype | `T` | only `null` |
| `<? super T>` | T or supertype | `Object` | `T` and subtypes |

---

### Module 4 — Collections Framework (JCF)
**Why fourth?** Students now know generics, so `List<String>` and `Map<K,V>` are
readable. Collections are the everyday data structures of real Java code.
Streams (next module) operate on collections.

| Lesson | Level | Topic |
|--------|-------|-------|
| 1 | Beginner | List — ArrayList, LinkedList, sort, iterate, immutable |
| 2 | Beginner | Set — HashSet, TreeSet, LinkedHashSet, set operations |
| 3 | Intermediate | Map — HashMap, TreeMap, merge, computeIfAbsent, frequency counting |
| 4 | Intermediate | Queue, Deque & Stack — FIFO, LIFO, balanced brackets, PriorityQueue |
| 5 | Advanced | Collections utility class & choosing the right data structure |

**Choosing the right structure:**

| I need... | Use |
|-----------|-----|
| Ordered list with index access | `ArrayList` |
| Fast insert/delete at front | `LinkedList` |
| Fast membership test, no duplicates | `HashSet` |
| Unique elements, always sorted | `TreeSet` |
| Unique elements, insertion order | `LinkedHashSet` |
| Key → value lookup | `HashMap` |
| Key → value, sorted keys | `TreeMap` |
| FIFO processing / task queue | `Queue` → `LinkedList` |
| LIFO / undo stack | `Deque` → `ArrayDeque` |
| Priority-based processing | `PriorityQueue` |

**Performance at a glance:**

| Operation | ArrayList | HashSet | TreeSet | HashMap |
|-----------|-----------|---------|---------|---------|
| get/contains | O(n)/O(1) | O(1)* | O(log n) | O(1)* |
| add | O(1)* | O(1)* | O(log n) | O(1)* |
| remove | O(n) | O(1)* | O(log n) | O(1)* |

*amortised

---

### Module 5 — Functional Programming & Lambdas
**Why fifth?** Lambdas are the engine of the Streams API (Module 6). You must
understand `Function`, `Predicate`, `Consumer`, `Supplier`, and method references
before Streams click into place.

| Lesson | Level | Topic |
|--------|-------|-------|
| 1 | Beginner | Lambda Syntax — 5 forms, closures, effectively final |
| 2 | Beginner | Built-in Interfaces — Function, Consumer, Supplier, Predicate, BiFunction |
| 3 | Intermediate | Method References — all 4 kinds (static, instance, object, constructor) |
| 4 | Intermediate | Composing Functions and Predicates — andThen, compose, and/or/negate |
| 5 | Advanced | Higher-Order Functions, Strategy Pattern, Memoization |

**Lambda forms:**
```java
Runnable r  = () -> doWork();                          // no params
Consumer<T> c = x -> use(x);                           // one param
Consumer<T> c = (T x) -> use(x);                       // typed param
BiFunction<A,B,R> f = (a, b) -> compute(a, b);        // two params
Function<T,R> f = x -> { R r = ...; return r; };      // block body
```

**Method reference forms:**
```java
Integer::parseInt        // static method
String::toUpperCase      // instance method on arbitrary receiver
myList::contains         // instance method on specific object
ArrayList::new           // constructor
```

**Built-in interface quick reference:**

| Interface | Signature | Typical use |
|-----------|-----------|-------------|
| `Function<T,R>` | T → R | Transform a value |
| `Consumer<T>` | T → void | Print, save, log |
| `Supplier<T>` | () → T | Factory, lazy value |
| `Predicate<T>` | T → boolean | Filter condition |
| `BiFunction<T,U,R>` | (T,U) → R | Two inputs, one output |
| `UnaryOperator<T>` | T → T | Transform, same type |
| `BinaryOperator<T>` | (T,T) → T | Combine, same type |

---

### Module 6 — Streams API
**Why last?** Streams combine everything: lambdas (Module 5), generics (Module 3),
and collections (Module 4). They make sense only after the others.

| Lesson | Level | Topic |
|--------|-------|-------|
| 1 | Beginner | Creating Streams — 6 source types (collection, of, array, iterate, generate, range) |
| 2 | Beginner | filter, map, collect — the core pipeline |
| 3 | Intermediate | flatMap, distinct, sorted, limit, skip, peek |
| 4 | Intermediate | Terminal ops — reduce, min, max, count, match, findFirst, Optional |
| 5 | Advanced | Collectors — groupingBy, partitioningBy, joining, statistics |

**Stream pipeline pattern:**
```
SOURCE → filter → map → sorted → limit → collect
           ↑ intermediate (lazy)  ↑       ↑
                                         terminal → triggers execution
```

**Collectors cheat sheet:**
```java
Collectors.toList()
Collectors.toSet()
Collectors.toMap(keyFn, valueFn)
Collectors.joining(", ", "[", "]")
Collectors.groupingBy(classifier)
Collectors.groupingBy(classifier, downstream)
Collectors.partitioningBy(predicate)          // Map<Boolean, List<T>>
Collectors.counting()
Collectors.averagingDouble(fn)
Collectors.summingInt(fn)
Collectors.summarizingDouble(fn)              // all stats in one pass
```

**Key rules:**
- Streams are **lazy** — intermediate ops run only when a terminal op fires
- Streams are **single-use** — you cannot reuse a consumed stream
- Streams **do not store data** — they are a view over a source
- Use `IntStream`/`DoubleStream` for numeric work — avoids boxing overhead
- `findFirst()`, `min()`, `max()` return `Optional<T>` — handle the empty case

---

## Maven Commands

```bash
mvn compile                      # compile sources
mvn test                         # run all 35 JUnit 5 tests
mvn package                      # compile + test + produce jugClass.jar
mvn exec:java                    # run the interactive console
java -jar target/jugClass.jar    # run the packaged jar

# Run a single test class
mvn test -Dtest=jugClassTest

# Run a single test method
mvn test -Dtest="jugClassTest#testMaxValue"

# Run a nested test group
mvn test -Dtest="jugClassTest\$StreamsTests"

mvn clean                        # delete target/ folder
mvn clean package                # full clean rebuild
```

---

## pom.xml Explained

```xml
<groupId>com.jugclass</groupId>          <!-- your organisation in reverse-domain format -->
<artifactId>jugClass</artifactId>        <!-- the project/jar name -->
<version>1.0.0</version>                 <!-- semantic version: major.minor.patch -->

<properties>
  <java.version>17</java.version>        <!-- set once; compiler plugin reads it -->
  <maven.compiler.source>17</maven.compiler.source>
  <maven.compiler.target>17</maven.compiler.target>
</properties>

<dependencies>
  <dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.1</version>
    <scope>test</scope>                  <!-- only on classpath during 'mvn test' -->
  </dependency>
</dependencies>

<!-- plugins: compiler, surefire (tests), jar (Main-Class manifest), exec (mvn exec:java) -->
```

---

## Generics Source Material (Your Uploaded Files)

Your uploaded `GenericDemo2–5` files are fully incorporated into **Module 3**:

| Your File | Content | Where in jugClass |
|-----------|---------|-------------------|
| `GenericDemo2` | `maxValue(T x, T y, T z)` with `<T extends Comparable<T>>` | Lesson 2 — shown verbatim with explanation |
| `GenericDemo3` | Generic `Box<T>` class | Lesson 1 — core example |
| `GenericDemo4` | `processElements(List<? extends Parent>)`, `processElements2(List<? super Child>)` | Lesson 4 — wildcards with full commentary |
| `GenericDemo5` | Raw type corruption, `ClassCastException` | Lesson 5 — type erasure demo |

The hierarchy `Parent ← Child ← Grandchild` from `GenericDemo4` and the raw-type
`ClassCastException` from `GenericDemo5` are demonstrated live in the console with
explanatory output around each step.

---

*jugClass — built for teaching clarity. Comments explain the WHY, not just the WHAT.*
