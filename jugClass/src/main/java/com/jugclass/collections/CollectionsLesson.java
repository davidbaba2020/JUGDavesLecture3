package com.jugclass.collections;

import com.jugclass.Lesson;
import java.util.*;

/*
 * ╔══════════════════════════════════════════════════════════════════════════╗
 * ║  MODULE 4 — Collections Framework (JCF)                                  ║
 * ║                                                                          ║
 * ║  WHY COLLECTIONS FOURTH?                                                 ║
 * ║  Students now know generics (List<String>, Map<K,V> syntax is readable). ║
 * ║  Collections are the everyday data structures of real Java code.         ║
 * ║  Streams (next module) operate ON collections.                           ║
 * ╚══════════════════════════════════════════════════════════════════════════╝
 *
 * HIERARCHY:
 *   Iterable → Collection → List   (ArrayList, LinkedList)
 *                         → Set    (HashSet, LinkedHashSet, TreeSet)
 *                         → Queue  (LinkedList, PriorityQueue, ArrayDeque)
 *   Map (separate — NOT a Collection): HashMap, TreeMap, LinkedHashMap
 */
public class CollectionsLesson {

    public static final String[] LESSONS = {
        "[Beginner]      List — ArrayList & LinkedList (ordered, allows duplicates)",
        "[Beginner]      Set  — HashSet, TreeSet, LinkedHashSet (no duplicates)",
        "[Intermediate]  Map  — HashMap, TreeMap (key-value pairs)",
        "[Intermediate]  Queue, Deque & Stack patterns",
        "[Advanced]      Collections utility class & choosing the right structure"
    };

    public static void run(int index) {
        switch (index) {
            case 0 -> lesson1_List();
            case 1 -> lesson2_Set();
            case 2 -> lesson3_Map();
            case 3 -> lesson4_QueueDeque();
            case 4 -> lesson5_UtilitiesAndChoice();
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 1 — List
    // ════════════════════════════════════════════════════════════════
    static void lesson1_List() {
        Lesson.header(
            "COLLECTIONS — Lesson 1: List",
            "Use ordered, index-based sequences that allow duplicates."
        );

        Lesson.section("1A — ArrayList: dynamic array — the default List choice");
        Lesson.note("O(1) random access by index.  O(n) insert/delete in the middle.");
        Lesson.note("Use ArrayList unless you have a specific reason not to.");
        System.out.println();

        List<String> students = new ArrayList<>();
        students.add("Alice");
        students.add("Bob");
        students.add("Carol");
        students.add("Alice");      // duplicates ALLOWED in List
        students.add(1, "Dave");   // insert at index 1 — shifts others right
        System.out.println("  List: " + students);
        System.out.println("  get(0):          " + students.get(0));
        System.out.println("  indexOf('Alice'): " + students.indexOf("Alice"));
        System.out.println("  size():           " + students.size());

        students.remove("Bob");            // remove first occurrence by value
        students.remove(0);                // remove by index
        System.out.println("  After removes: " + students);

        Lesson.section("1B — Iterating a List — three styles");
        List<Integer> nums = new ArrayList<>(List.of(10, 20, 30, 40, 50));

        System.out.print("  Classic for (index available): ");
        for (int i = 0; i < nums.size(); i++) System.out.print("[" + i + "]=" + nums.get(i) + " ");
        System.out.println();

        System.out.print("  Enhanced for-each (value only): ");
        for (int n : nums) System.out.print(n + " ");
        System.out.println();

        System.out.print("  forEach lambda:                 ");
        nums.forEach(n -> System.out.print(n + " "));
        System.out.println();

        Lesson.section("1C — LinkedList: doubly linked — good for frequent front/mid inserts");
        Lesson.note("O(1) addFirst/addLast.  O(n) get(index). Use rarely — ArrayList is usually faster.");
        LinkedList<String> queue = new LinkedList<>();
        queue.addLast("Task-A");
        queue.addLast("Task-B");
        queue.addFirst("URGENT");   // jumps to front
        System.out.println("  LinkedList: " + queue);
        System.out.println("  removeFirst: " + queue.removeFirst());
        System.out.println("  After:       " + queue);

        Lesson.section("1D — Immutable lists (Java 9+)");
        List<String> immutable = List.of("X", "Y", "Z");
        System.out.println("  List.of: " + immutable);
        try { immutable.add("W"); }
        catch (UnsupportedOperationException e) {
            System.out.println("  Cannot mutate List.of — use new ArrayList<>(List.of(...)) to get a mutable copy.");
        }

        Lesson.section("1E — Sorting a List");
        List<String> words = new ArrayList<>(List.of("Banana", "apple", "Cherry", "date"));
        Collections.sort(words);
        System.out.println("  Natural sort:    " + words);
        words.sort(Comparator.comparingInt(String::length));
        System.out.println("  Sort by length:  " + words);
        words.sort(Comparator.comparingInt(String::length).reversed());
        System.out.println("  Reversed length: " + words);
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 2 — Set
    // ════════════════════════════════════════════════════════════════
    static void lesson2_Set() {
        Lesson.header(
            "COLLECTIONS — Lesson 2: Set",
            "Store unique elements with no duplicates — three implementations compared."
        );

        Lesson.section("2A — HashSet: fastest — no order guarantee");
        Lesson.note("O(1) add/remove/contains. Backed by a hash table.");
        Lesson.note("Iteration order is unpredictable — never rely on it.");
        Set<String> hash = new HashSet<>();
        hash.add("Lagos"); hash.add("Abuja"); hash.add("Kano");
        hash.add("Lagos");    // silently ignored — already present
        System.out.println("  HashSet (order not guaranteed): " + hash);
        System.out.println("  contains('Kano'): " + hash.contains("Kano"));

        Lesson.section("2B — LinkedHashSet: insertion order preserved");
        Lesson.note("Same performance as HashSet but remembers the order elements were added.");
        Set<String> linked = new LinkedHashSet<>();
        linked.add("Cherry"); linked.add("Apple"); linked.add("Banana"); linked.add("Apple");
        System.out.println("  LinkedHashSet (insertion order): " + linked);

        Lesson.section("2C — TreeSet: always sorted, NavigableSet interface");
        Lesson.note("O(log n) for all operations. Elements must be Comparable.");
        TreeSet<Integer> tree = new TreeSet<>();
        tree.add(50); tree.add(10); tree.add(40); tree.add(20); tree.add(30);
        System.out.println("  TreeSet (sorted):    " + tree);
        System.out.println("  first():             " + tree.first());
        System.out.println("  last():              " + tree.last());
        System.out.println("  floor(35):           " + tree.floor(35)   + "  (largest ≤ 35)");
        System.out.println("  ceiling(35):         " + tree.ceiling(35) + "  (smallest ≥ 35)");
        System.out.println("  headSet(30):         " + tree.headSet(30) + "  (strictly < 30)");
        System.out.println("  tailSet(30):         " + tree.tailSet(30) + "  (≥ 30)");
        System.out.println("  subSet(20,40):       " + tree.subSet(20, 40) + "  (20 ≤ x < 40)");

        Lesson.section("2D — Set operations: union, intersection, difference");
        Set<Integer> a = new HashSet<>(Set.of(1, 2, 3, 4, 5));
        Set<Integer> b = new HashSet<>(Set.of(3, 4, 5, 6, 7));
        System.out.println("  A = " + new TreeSet<>(a) + "   B = " + new TreeSet<>(b));

        Set<Integer> union = new HashSet<>(a); union.addAll(b);
        Set<Integer> inter = new HashSet<>(a); inter.retainAll(b);
        Set<Integer> diff  = new HashSet<>(a); diff.removeAll(b);
        System.out.println("  Union (A ∪ B):        " + new TreeSet<>(union));
        System.out.println("  Intersection (A ∩ B): " + new TreeSet<>(inter));
        System.out.println("  Difference (A − B):   " + new TreeSet<>(diff));

        Lesson.section("2E — Practical use: remove duplicates from a List");
        List<String> withDupes = new ArrayList<>(List.of("Java","Python","Java","C#","Python","Kotlin"));
        System.out.println("  Original: " + withDupes);
        List<String> noDupes = new ArrayList<>(new LinkedHashSet<>(withDupes)); // preserves order
        System.out.println("  No dupes: " + noDupes);
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 3 — Map
    // ════════════════════════════════════════════════════════════════
    static void lesson3_Map() {
        Lesson.header(
            "COLLECTIONS — Lesson 3: Map",
            "Store key-value pairs — keys are unique, values can repeat."
        );

        Lesson.note("Map does NOT extend Collection — it is a separate hierarchy.");

        Lesson.section("3A — HashMap: fastest map — no order on keys");
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice", 88);
        scores.put("Bob",   75);
        scores.put("Carol", 92);
        scores.put("Alice", 95);   // put on existing key OVERWRITES it
        System.out.println("  HashMap: " + scores);
        System.out.println("  get('Alice'):                " + scores.get("Alice"));
        System.out.println("  getOrDefault('Eve', 0):      " + scores.getOrDefault("Eve", 0));
        System.out.println("  containsKey('Bob'):          " + scores.containsKey("Bob"));
        System.out.println("  containsValue(75):           " + scores.containsValue(75));

        Lesson.section("3B — Common Map mutation methods");
        scores.putIfAbsent("Eve", 78);        // only inserts if key not present
        scores.merge("Alice", 5, Integer::sum); // Alice += 5
        scores.computeIfPresent("Bob", (k, v) -> v + 10); // Bob += 10
        System.out.println("  After putIfAbsent('Eve',78), merge('Alice',+5), Bob+10: " + scores);

        Lesson.section("3C — Iterating a Map — three ways");
        System.out.println("  1. entrySet() — both key and value:");
        new TreeMap<>(scores).forEach((k, v) ->
            System.out.printf("     %-8s → %d%n", k, v));

        System.out.println("  2. keySet():");
        System.out.println("     " + scores.keySet());

        System.out.println("  3. values():");
        System.out.println("     " + scores.values());

        Lesson.section("3D — TreeMap: keys sorted in natural order");
        Map<String, Integer> sorted = new TreeMap<>(scores);
        System.out.println("  TreeMap (keys sorted): " + sorted);

        Lesson.section("3E — Frequency counting with Map");
        String[] words = "the cat sat on the mat and the cat sat".split(" ");
        Map<String, Integer> freq = new HashMap<>();
        for (String w : words) freq.merge(w, 1, Integer::sum);
        System.out.println("  Word frequencies: " + new TreeMap<>(freq));

        Lesson.section("3F — Grouping with Map<K, List<V>>");
        List<String> names = List.of("Alice","Adam","Bob","Betty","Carol","Charlie");
        Map<Character, List<String>> byLetter = new TreeMap<>();
        for (String name : names) {
            char letter = name.charAt(0);
            byLetter.computeIfAbsent(letter, k -> new ArrayList<>()).add(name);
        }
        System.out.println("  Grouped by first letter:");
        byLetter.forEach((letter, list) -> System.out.println("    " + letter + ": " + list));
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 4 — Queue, Deque & Stack
    // ════════════════════════════════════════════════════════════════
    static void lesson4_QueueDeque() {
        Lesson.header(
            "COLLECTIONS — Lesson 4: Queue, Deque & Stack",
            "Process elements in FIFO (queue) or LIFO (stack) order."
        );

        Lesson.section("4A — Queue (FIFO) — First In, First Out");
        Lesson.note("Use Queue for task scheduling, BFS, producer-consumer patterns.");
        Lesson.note("offer() adds to tail; poll() removes from head; peek() reads head without removal.");
        Queue<String> printQueue = new LinkedList<>();
        printQueue.offer("report.pdf");
        printQueue.offer("invoice.pdf");
        printQueue.offer("photo.png");
        System.out.println("  Jobs waiting: " + printQueue);
        System.out.println("  peek() (no removal): " + printQueue.peek());
        System.out.println("  poll() → process:    " + printQueue.poll());
        System.out.println("  poll() → process:    " + printQueue.poll());
        System.out.println("  Remaining: " + printQueue);

        Lesson.section("4B — Stack (LIFO) via ArrayDeque — Last In, First Out");
        Lesson.note("Use ArrayDeque, NOT the legacy Stack class — it is faster and more consistent.");
        Lesson.note("push() adds to front; pop() removes from front; peek() reads front.");
        Deque<String> undoStack = new ArrayDeque<>();
        undoStack.push("type 'Hello'");
        undoStack.push("bold text");
        undoStack.push("paste image");
        System.out.println("  History: " + undoStack);
        System.out.println("  Undo: " + undoStack.pop());
        System.out.println("  Undo: " + undoStack.pop());
        System.out.println("  Remaining: " + undoStack);

        Lesson.section("4C — Balanced Brackets using a Stack");
        Lesson.note("Classic interview question — demonstrates practical stack usage.");
        String[] tests = {"(())", "({[]})", "([)]", "(((", ""};
        for (String s : tests) {
            System.out.println("  \"" + s + "\" → " + (isBalanced(s) ? "✓ balanced" : "✗ not balanced"));
        }

        Lesson.section("4D — PriorityQueue — elements dequeued by priority");
        Lesson.note("poll() always returns the SMALLEST element (min-heap by default).");
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int v : new int[]{5, 1, 3, 2, 4}) minHeap.offer(v);
        System.out.print("  Min-heap poll order: ");
        while (!minHeap.isEmpty()) System.out.print(minHeap.poll() + " ");
        System.out.println();

        Lesson.note("For max-heap, use Comparator.reverseOrder().");
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int v : new int[]{5, 1, 3, 2, 4}) maxHeap.offer(v);
        System.out.print("  Max-heap poll order: ");
        while (!maxHeap.isEmpty()) System.out.print(maxHeap.poll() + " ");
        System.out.println();

        Lesson.section("4E — Deque as a sliding window (recent 3 events)");
        Deque<String> window = new ArrayDeque<>();
        String[] events = {"login","click","scroll","submit","logout"};
        for (String e : events) {
            window.addLast(e);
            if (window.size() > 3) window.removeFirst();
            System.out.println("  after '" + e + "': " + window);
        }
    }

    // ════════════════════════════════════════════════════════════════
    // LESSON 5 — Collections Utility Class & Choosing the Right Structure
    // ════════════════════════════════════════════════════════════════
    static void lesson5_UtilitiesAndChoice() {
        Lesson.header(
            "COLLECTIONS — Lesson 5: Utilities & Choosing the Right Structure",
            "Use Collections utility algorithms and pick the best structure for the job."
        );

        Lesson.section("5A — Collections static algorithms");
        List<Integer> nums = new ArrayList<>(List.of(64, 25, 12, 22, 11, 90, 3));
        System.out.println("  Original: " + nums);

        Collections.sort(nums);
        System.out.println("  sort():   " + nums);

        int idx = Collections.binarySearch(nums, 25);
        System.out.println("  binarySearch(25) → index " + idx);

        Collections.reverse(nums);
        System.out.println("  reverse(): " + nums);

        Collections.shuffle(nums, new Random(0));
        System.out.println("  shuffle(): " + nums);

        System.out.println("  min: " + Collections.min(nums) + "   max: " + Collections.max(nums));

        List<String> words = new ArrayList<>(List.of("the","cat","sat","on","the","mat","the"));
        System.out.println("  frequency('the') in " + words + " = " + Collections.frequency(words, "the"));

        Collections.rotate(nums, 2);
        System.out.println("  rotate(2): " + nums);

        List<String> fixed = Collections.nCopies(4, "Java");
        System.out.println("  nCopies(4,'Java'): " + fixed);

        Lesson.section("5B — Unmodifiable and Synchronized wrappers");
        List<String> mutable = new ArrayList<>(List.of("a","b","c"));
        List<String> locked  = Collections.unmodifiableList(mutable);
        System.out.println("  unmodifiable: " + locked);
        try { locked.add("d"); } catch (UnsupportedOperationException e) {
            System.out.println("  ✓ Add rejected on unmodifiableList");
        }
        List<String> synced = Collections.synchronizedList(new ArrayList<>());
        synced.add("thread-safe");
        System.out.println("  synchronizedList: " + synced);

        Lesson.section("5C — Choosing the right structure (decision guide)");
        System.out.println("""
          ┌──────────────────────────────────────────────────────────┐
          │  I need...                          Use...               │
          ├──────────────────────────────────────────────────────────┤
          │  Ordered list, index access         ArrayList            │
          │  Frequent insert/delete at front    LinkedList           │
          │  Fast membership test, no dupes     HashSet              │
          │  Unique elements, sorted            TreeSet              │
          │  Unique elements, insertion order   LinkedHashSet        │
          │  Key → value lookup                 HashMap              │
          │  Key → value, sorted keys           TreeMap              │
          │  Key → value, insertion order       LinkedHashMap        │
          │  FIFO processing                    Queue (LinkedList)   │
          │  LIFO / undo stack                  ArrayDeque           │
          │  Priority-based processing          PriorityQueue        │
          └──────────────────────────────────────────────────────────┘
          """);

        Lesson.section("5D — Performance comparison at a glance");
        System.out.println("  Operation        ArrayList   LinkedList  HashSet    TreeSet");
        System.out.println("  get(index)       O(1)        O(n)        —          —");
        System.out.println("  add(end)         O(1)*       O(1)        O(1)*      O(log n)");
        System.out.println("  add(middle)      O(n)        O(1)**      —          —");
        System.out.println("  contains         O(n)        O(n)        O(1)*      O(log n)");
        System.out.println("  remove           O(n)        O(1)**      O(1)*      O(log n)");
        System.out.println("  * amortised   ** once position is found");
    }

    // ── Helpers ──────────────────────────────────────────────────────────────
    private static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') stack.push(c);
            else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((c==')' && top!='(') || (c==']' && top!='[') || (c=='}' && top!='{')) return false;
            }
        }
        return stack.isEmpty();
    }
}
