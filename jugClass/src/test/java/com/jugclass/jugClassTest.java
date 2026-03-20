package com.jugclass;

import com.jugclass.generics.GenericsLesson;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;

/**
 * ════════════════════════════════════════════════════════════════════
 *  jugClassTest — JUnit 5 executable tests
 *
 *  Run:  mvn test
 *  Run single: mvn test -Dtest=jugClassTest#testMaxValue
 *
 *  Each test is also a self-documenting specification of the concept.
 * ════════════════════════════════════════════════════════════════════
 */
@DisplayName("jugClass Unit Tests")
class jugClassTest {

    // ── Arrays ───────────────────────────────────────────────────────────────
    @Nested @DisplayName("Arrays")
    class ArraysTests {

        @Test @DisplayName("Arrays.sort sorts in ascending order")
        void testSort() {
            int[] arr = {5, 3, 8, 1, 4};
            Arrays.sort(arr);
            assertArrayEquals(new int[]{1, 3, 4, 5, 8}, arr);
        }

        @Test @DisplayName("reverseInPlace uses two-pointer swap")
        void testReverse() {
            int[] arr = {1, 2, 3, 4, 5};
            int left = 0, right = arr.length - 1;
            while (left < right) {
                int tmp = arr[left]; arr[left++] = arr[right]; arr[right--] = tmp;
            }
            assertArrayEquals(new int[]{5, 4, 3, 2, 1}, arr);
        }

        @Test @DisplayName("Arrays.copyOf creates an independent copy")
        void testCopy() {
            int[] orig = {1, 2, 3};
            int[] copy = Arrays.copyOf(orig, orig.length);
            copy[0] = 99;
            assertEquals(1, orig[0], "Original must be unchanged");
            assertEquals(99, copy[0]);
        }

        @Test @DisplayName("ArrayIndexOutOfBoundsException on invalid index")
        void testBoundsException() {
            int[] arr = {1, 2, 3};
            assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
                int x = arr[5];
            });
        }

        @Test @DisplayName("Two-sum finds indices that add to target")
        void testTwoSum() {
            int[] nums = {2, 7, 11, 15};
            int target = 9;
            for (int i = 0; i < nums.length; i++)
                for (int j = i+1; j < nums.length; j++)
                    if (nums[i] + nums[j] == target) {
                        assertEquals(0, i);
                        assertEquals(1, j);
                        return;
                    }
            fail("Should have found a pair");
        }
    }

    // ── Exceptions ───────────────────────────────────────────────────────────
    @Nested @DisplayName("Exceptions")
    class ExceptionsTests {

        @Test @DisplayName("NumberFormatException on bad parse")
        void testNumberFormat() {
            assertThrows(NumberFormatException.class, () -> Integer.parseInt("abc"));
        }

        @Test @DisplayName("Custom exception carries correct message")
        void testCustomException() {
            Exception ex = assertThrows(IllegalArgumentException.class, () -> {
                int age = -5;
                if (age < 0 || age > 150)
                    throw new IllegalArgumentException("Age must be 0-150, got: " + age);
            });
            assertTrue(ex.getMessage().contains("-5"));
        }

        @Test @DisplayName("Exception chaining preserves root cause")
        void testExceptionChaining() {
            RuntimeException wrapper = assertThrows(RuntimeException.class, () -> {
                try {
                    throw new java.io.FileNotFoundException("missing.txt");
                } catch (java.io.FileNotFoundException e) {
                    throw new RuntimeException("Config failed", e);
                }
            });
            assertNotNull(wrapper.getCause());
            assertInstanceOf(java.io.FileNotFoundException.class, wrapper.getCause());
        }

        @Test @DisplayName("finally always executes")
        void testFinally() {
            List<String> log = new ArrayList<>();
            try {
                log.add("try");
                throw new RuntimeException("test");
            } catch (RuntimeException e) {
                log.add("catch");
            } finally {
                log.add("finally");
            }
            assertEquals(List.of("try", "catch", "finally"), log);
        }
    }

    // ── Generics ─────────────────────────────────────────────────────────────
    @Nested @DisplayName("Generics")
    class GenericsTests {

        @Test @DisplayName("maxValue(int) returns largest of three (from GenericDemo2)")
        void testMaxValueInt() {
            assertEquals(3, GenericsLesson.maxValue(1, 2, 3));
            assertEquals(1, GenericsLesson.maxValue(1, 0, -1));
        }

        @Test @DisplayName("maxValue(double) returns largest of three (from GenericDemo2)")
        void testMaxValueDouble() {
            assertEquals(3.3, GenericsLesson.maxValue(1.1, 2.2, 3.3), 1e-9);
        }

        @Test @DisplayName("maxValue(String) does lexicographic comparison (from GenericDemo2)")
        void testMaxValueString() {
            assertEquals("Audi", GenericsLesson.maxValue("Audi", "Acura", "Aston Martin"));
        }

        @Test @DisplayName("Generic Box stores and retrieves without casting")
        void testBox() {
            // Inline Box to keep test self-contained
            class Box<T> { private T v; void set(T v){this.v=v;} T get(){return v;} }
            Box<String>  sb = new Box<>(); sb.set("hello"); assertEquals("hello", sb.get());
            Box<Integer> ib = new Box<>(); ib.set(42);      assertEquals(42,      ib.get());
        }

        @Test @DisplayName("Wildcard sumNumbers accepts Integer and Double lists")
        void testWildcardSum() {
            List<Integer> ints    = List.of(1, 2, 3);
            List<Double>  doubles = List.of(1.5, 2.5, 1.0);
            double sumI = ints.stream().mapToDouble(Number::doubleValue).sum();
            double sumD = doubles.stream().mapToDouble(Number::doubleValue).sum();
            assertEquals(6.0, sumI, 1e-9);
            assertEquals(5.0, sumD, 1e-9);
        }
    }

    // ── Collections ──────────────────────────────────────────────────────────
    @Nested @DisplayName("Collections")
    class CollectionsTests {

        @Test @DisplayName("ArrayList allows duplicates and preserves order")
        void testArrayList() {
            List<String> list = new ArrayList<>(List.of("B","A","C","A"));
            assertEquals(4, list.size());
            assertTrue(Collections.frequency(list, "A") == 2);
            Collections.sort(list);
            assertEquals(List.of("A","A","B","C"), list);
        }

        @Test @DisplayName("HashSet rejects duplicates silently")
        void testHashSet() {
            Set<String> set = new HashSet<>(List.of("X","Y","X","Z"));
            assertEquals(3, set.size());
            assertTrue(set.contains("X"));
        }

        @Test @DisplayName("TreeSet keeps elements sorted")
        void testTreeSet() {
            TreeSet<Integer> ts = new TreeSet<>(List.of(5,3,8,1));
            assertEquals(1, ts.first());
            assertEquals(8, ts.last());
            assertEquals(List.of(1,3,5,8), new ArrayList<>(ts));
        }

        @Test @DisplayName("HashMap overwrites on duplicate key")
        void testHashMap() {
            Map<String,Integer> map = new HashMap<>();
            map.put("Alice", 80);
            map.put("Alice", 95);
            assertEquals(95, map.get("Alice"));
            assertEquals(0, map.getOrDefault("Unknown", 0));
        }

        @Test @DisplayName("Queue is FIFO — poll returns insertion order")
        void testQueue() {
            Queue<String> q = new LinkedList<>();
            q.offer("first"); q.offer("second"); q.offer("third");
            assertEquals("first",  q.poll());
            assertEquals("second", q.poll());
        }

        @Test @DisplayName("ArrayDeque is LIFO when used as stack")
        void testStack() {
            Deque<String> stack = new ArrayDeque<>();
            stack.push("A"); stack.push("B"); stack.push("C");
            assertEquals("C", stack.pop());
            assertEquals("B", stack.pop());
        }

        @Test @DisplayName("PriorityQueue polls smallest element first")
        void testPQ() {
            PriorityQueue<Integer> pq = new PriorityQueue<>(List.of(5,1,3,2,4));
            List<Integer> polled = new ArrayList<>();
            while (!pq.isEmpty()) polled.add(pq.poll());
            assertEquals(List.of(1,2,3,4,5), polled);
        }

        @Test @DisplayName("Balanced bracket checker is correct")
        void testBalanced() {
            assertTrue(isBalanced("(())"));
            assertTrue(isBalanced("({[]})"));
            assertFalse(isBalanced("([)]"));
            assertFalse(isBalanced("((("));
            assertTrue(isBalanced(""));
        }

        private boolean isBalanced(String s) {
            Deque<Character> st = new ArrayDeque<>();
            for (char c : s.toCharArray()) {
                if (c=='(' || c=='[' || c=='{') st.push(c);
                else {
                    if (st.isEmpty()) return false;
                    char top = st.pop();
                    if ((c==')' && top!='(') || (c==']' && top!='[') || (c=='}' && top!='{')) return false;
                }
            }
            return st.isEmpty();
        }
    }

    // ── Functional / Lambdas ─────────────────────────────────────────────────
    @Nested @DisplayName("Functional")
    class FunctionalTests {

        @Test @DisplayName("Function andThen composes left-to-right")
        void testAndThen() {
            Function<Integer,Integer> times2 = n -> n * 2;
            Function<Integer,Integer> plus3  = n -> n + 3;
            assertEquals(13, times2.andThen(plus3).apply(5));   // 5×2=10, 10+3=13
        }

        @Test @DisplayName("Function compose applies right-to-left")
        void testCompose() {
            Function<Integer,Integer> times2 = n -> n * 2;
            Function<Integer,Integer> plus3  = n -> n + 3;
            assertEquals(16, times2.compose(plus3).apply(5));   // 5+3=8, 8×2=16
        }

        @Test @DisplayName("Predicate and/or/negate compose correctly")
        void testPredicate() {
            Predicate<Integer> isEven = n -> n % 2 == 0;
            Predicate<Integer> isPos  = n -> n > 0;
            assertTrue(isEven.and(isPos).test(4));
            assertFalse(isEven.and(isPos).test(-2));
            assertTrue(isEven.or(isPos).test(3));
            assertTrue(isEven.negate().test(3));
        }

        @Test @DisplayName("Consumer andThen fires both in order")
        void testConsumerChain() {
            List<String> log = new ArrayList<>();
            Consumer<String> first  = s -> log.add("FIRST:" + s);
            Consumer<String> second = s -> log.add("SECOND:" + s);
            first.andThen(second).accept("test");
            assertEquals(List.of("FIRST:test","SECOND:test"), log);
        }

        @Test @DisplayName("Constructor reference creates correct type")
        void testConstructorRef() {
            Supplier<List<String>> factory = ArrayList::new;
            List<String> list = factory.get();
            assertInstanceOf(ArrayList.class, list);
        }

        @Test @DisplayName("Memoize caches — function runs only once per unique input")
        void testMemoize() {
            int[] calls = {0};
            Function<Integer,Integer> costly = n -> { calls[0]++; return n * n; };
            Map<Integer,Integer> cache = new HashMap<>();
            Function<Integer,Integer> memo = n -> cache.computeIfAbsent(n, costly);
            assertEquals(25, memo.apply(5));
            assertEquals(25, memo.apply(5));  // cache hit
            assertEquals(1, calls[0]);         // called only once
        }
    }

    // ── Streams ──────────────────────────────────────────────────────────────
    @Nested @DisplayName("Streams")
    class StreamsTests {

        @Test @DisplayName("filter keeps only matching elements")
        void testFilter() {
            List<Integer> evens = IntStream.rangeClosed(1,10).boxed()
                .filter(n -> n % 2 == 0).collect(Collectors.toList());
            assertEquals(List.of(2,4,6,8,10), evens);
        }

        @Test @DisplayName("map transforms each element")
        void testMap() {
            List<String> upper = List.of("hello","world").stream()
                .map(String::toUpperCase).collect(Collectors.toList());
            assertEquals(List.of("HELLO","WORLD"), upper);
        }

        @Test @DisplayName("flatMap flattens nested lists")
        void testFlatMap() {
            List<Integer> flat = List.of(List.of(1,2), List.of(3,4), List.of(5)).stream()
                .flatMap(Collection::stream).collect(Collectors.toList());
            assertEquals(List.of(1,2,3,4,5), flat);
        }

        @Test @DisplayName("reduce computes sum correctly")
        void testReduce() {
            int sum = IntStream.rangeClosed(1, 100).reduce(0, Integer::sum);
            assertEquals(5050, sum);
        }

        @Test @DisplayName("distinct + sorted produces ordered unique elements")
        void testDistinctSorted() {
            List<Integer> result = List.of(3,1,4,1,5,9,2,6,5,3).stream()
                .distinct().sorted().collect(Collectors.toList());
            assertEquals(List.of(1,2,3,4,5,6,9), result);
        }

        @Test @DisplayName("groupingBy buckets students by major")
        void testGroupingBy() {
            record S(String name, String major) {}
            List<S> students = List.of(new S("Alice","CS"), new S("Bob","Math"), new S("Carol","CS"));
            Map<String, List<S>> byMajor = students.stream()
                .collect(Collectors.groupingBy(S::major));
            assertEquals(2, byMajor.get("CS").size());
            assertEquals(1, byMajor.get("Math").size());
        }

        @Test @DisplayName("partitioningBy splits into exactly two buckets")
        void testPartitioning() {
            Map<Boolean, List<Integer>> parts = List.of(1,2,3,4,5,6).stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
            assertEquals(List.of(2,4,6), parts.get(true));
            assertEquals(List.of(1,3,5), parts.get(false));
        }

        @Test @DisplayName("IntStream statistics are correct")
        void testIntStats() {
            IntSummaryStatistics stats = IntStream.of(3,1,4,1,5,9,2,6).summaryStatistics();
            assertEquals(8, stats.getCount());
            assertEquals(1, stats.getMin());
            assertEquals(9, stats.getMax());
            assertEquals(31, stats.getSum());
        }

        @Test @DisplayName("Optional chain: map, filter, orElse")
        void testOptional() {
            Optional<Integer> result = Optional.of("  42  ")
                .map(String::trim)
                .map(Integer::parseInt)
                .filter(n -> n > 0);
            assertTrue(result.isPresent());
            assertEquals(42, result.get());
            assertEquals("none", Optional.<String>empty().orElse("none"));
        }

        @Test @DisplayName("Collectors.joining produces delimited string")
        void testJoining() {
            String joined = List.of("Java","Streams","Rock").stream()
                .collect(Collectors.joining(", "));
            assertEquals("Java, Streams, Rock", joined);
        }

        @Test @DisplayName("parallel stream gives same sum as sequential")
        void testParallel() {
            long seq = LongStream.rangeClosed(1, 100_000).sum();
            long par = LongStream.rangeClosed(1, 100_000).parallel().sum();
            assertEquals(seq, par);
        }
    }
}
