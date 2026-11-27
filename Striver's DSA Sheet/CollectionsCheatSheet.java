import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * JAVA COLLECTIONS CHEAT SHEET (one runnable file)
 *
 * Run it:  java CollectionsCheatSheet.java     (needs JDK 17+)
 * If you use an online compiler, rename the class to Main.
 *
 * Don't memorise this. Comment out lines in main() to focus on one collection,
 * change the values, and see what breaks.
 *
 * THE FAMILY TREE
 *   Collection
 *     +-- List  : ArrayList, LinkedList
 *     +-- Set   : HashSet, LinkedHashSet, TreeSet
 *     +-- Queue : ArrayDeque (also a Deque), PriorityQueue
 *   Map (its own tree, NOT a Collection): HashMap, LinkedHashMap, TreeMap
 *
 * WHICH ONE DO I PICK?
 *   ordered items, access by index ......... ArrayList
 *   unique items, fast contains() .......... HashSet
 *   unique + keep insertion order .......... LinkedHashSet
 *   unique + always sorted ................. TreeSet
 *   key -> value lookup .................... HashMap
 *       same, but keys sorted .............. TreeMap
 *       same, but insertion order .......... LinkedHashMap
 *   stack or queue ......................... ArrayDeque
 *   "give me the smallest/biggest next" .... PriorityQueue
 */
public class CollectionsCheatSheet {

    public static void main(String[] args) {
        arrayListDemo();
        linkedListDemo();
        hashSetDemo();
        linkedHashSetDemo();
        treeSetDemo();
        hashMapDemo();
        linkedHashMapDemo();
        treeMapDemo();
        arrayDequeDemo();
        priorityQueueDemo();
        utilitiesDemo();
        legacyAndSpecialDemo();
    }

    static void title(String s) {
        System.out.println("\n=== " + s + " ===");
    }

    // ---------------- 1. ArrayList (C++ vector) ----------------
    // Use for: cart items, search results, rows from a database, basically any list.
    // Speed: get(i), set(i), add at the end = fast.
    //        insert/remove in the middle = slow (everything after it shifts).
    static void arrayListDemo() {
        title("ArrayList");
        List<String> cart = new ArrayList<>();

        // ADD
        cart.add("laptop");
        cart.add("mouse");
        cart.add("keyboard");
        cart.add(1, "usb hub");                       // insert at index 1, the rest shift right
        cart.addAll(List.of("monitor", "webcam"));    // add many at once
        System.out.println(cart);   // [laptop, usb hub, mouse, keyboard, monitor, webcam]

        // READ
        System.out.println(cart.get(0));              // laptop
        System.out.println(cart.size());              // 6
        System.out.println(cart.contains("mouse"));   // true
        System.out.println(cart.indexOf("mouse"));    // 2  (-1 if not found)
        System.out.println(cart.isEmpty());           // false

        // MODIFY
        cart.set(0, "gaming laptop");                 // replace the element at index 0
        cart.replaceAll(String::toUpperCase);         // transform every element
        System.out.println(cart);

        // REMOVE
        cart.remove(0);                               // by INDEX
        cart.remove("MOUSE");                         // by VALUE (first match only)
        cart.removeIf(item -> item.startsWith("W"));  // by CONDITION (best for filtering)
        System.out.println(cart);                     // [USB HUB, KEYBOARD, MONITOR]

        // SORT
        Collections.sort(cart);                       // natural order (A-Z), in place
        cart.sort(Comparator.comparing(String::length));   // custom: shortest name first
        System.out.println(cart);

        // PART OF A LIST
        System.out.println(cart.subList(0, 2));       // [from, to) -> the first two elements

        // LOOP: three styles, all common
        for (String item : cart) {                    // 1) for-each: use this by default
            System.out.print(item + "; ");
        }
        for (int i = 0; i < cart.size(); i++) {       // 2) index loop: when you need i
            System.out.print(i + "=" + cart.get(i) + "; ");
        }
        cart.forEach(item -> System.out.print(item + "; "));   // 3) lambda style
        System.out.println();

        // GOTCHA: on a List<Integer>, remove(int) means INDEX, not value.
        List<Integer> nums = new ArrayList<>(List.of(10, 20, 30));
        nums.remove(1);                               // removes index 1 -> [10, 30]
        nums.remove(Integer.valueOf(30));             // removes the VALUE 30 -> [10]
        System.out.println(nums);

        cart.clear();                                 // empty the list
        System.out.println(cart.isEmpty());           // true
    }

    // ---------------- 2. LinkedList (C++ list) ----------------
    // Honest take: you'll rarely use it. ArrayList is faster in practice, and
    // ArrayDeque beats it as a queue/stack. Know it for interviews: it's a chain
    // of nodes, so get(i) is SLOW (walks node by node) but adding/removing at
    // the ends is fast.
    static void linkedListDemo() {
        title("LinkedList");
        LinkedList<String> playlist = new LinkedList<>();
        playlist.add("song B");
        playlist.addFirst("song A");                  // add at the front
        playlist.addLast("song C");                   // add at the end
        System.out.println(playlist);                 // [song A, song B, song C]
        System.out.println(playlist.getFirst() + " / " + playlist.getLast());
        playlist.removeFirst();
        playlist.removeLast();
        System.out.println(playlist);                 // [song B]
    }

    // ---------------- 3. HashSet (C++ unordered_set) ----------------
    // Use for: "have I seen this before?", removing duplicates, fast contains().
    // Speed: add / remove / contains are ~O(1). No order, no index (no get(i)).
    static void hashSetDemo() {
        title("HashSet");
        Set<String> visitors = new HashSet<>();
        System.out.println(visitors.add("alice"));    // true  (new)
        System.out.println(visitors.add("bob"));      // true
        System.out.println(visitors.add("alice"));    // false (duplicate, ignored)
        System.out.println(visitors.size());          // 2
        System.out.println(visitors.contains("bob")); // true
        visitors.remove("bob");
        // "Modify" in a set = remove the old value + add the new one.

        // IRL: dedupe a list
        List<Integer> withDupes = List.of(3, 1, 3, 2, 1);
        Set<Integer> unique = new HashSet<>(withDupes);
        System.out.println(unique);                   // 1, 2, 3 (order not guaranteed)
        System.out.println(new ArrayList<>(unique));  // need a List again? convert back

        // IRL: set math (e.g. users in group A vs group B)
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4));
        Set<Integer> b = new HashSet<>(List.of(3, 4, 5));
        Set<Integer> union = new HashSet<>(a);
        union.addAll(b);                              // in A or B       -> [1, 2, 3, 4, 5]
        Set<Integer> both = new HashSet<>(a);
        both.retainAll(b);                            // in A and B      -> [3, 4]
        Set<Integer> onlyA = new HashSet<>(a);
        onlyA.removeAll(b);                           // in A, not in B  -> [1, 2]
        System.out.println(union + " " + both + " " + onlyA);
    }

    // ---------------- 4. LinkedHashSet ----------------
    // HashSet + remembers insertion order. Use for: dedupe but keep the original order.
    static void linkedHashSetDemo() {
        title("LinkedHashSet");
        List<String> clicks = List.of("home", "cart", "home", "pay", "cart");
        Set<String> pagesVisited = new LinkedHashSet<>(clicks);
        System.out.println(pagesVisited);             // [home, cart, pay] (first-seen order)
    }

    // ---------------- 5. TreeSet (C++ set) ----------------
    // Unique AND always sorted. Great for "nearest value" questions.
    // Speed: add / remove / contains are O(log n), a bit slower than HashSet.
    static void treeSetDemo() {
        title("TreeSet");
        TreeSet<Integer> slots = new TreeSet<>(List.of(10, 20, 30, 40, 50));  // e.g. booked times
        slots.add(25);                                // auto-sorted: [10, 20, 25, 30, 40, 50]
        slots.remove(10);                             // [20, 25, 30, 40, 50]
        System.out.println(slots.first());            // 20  smallest
        System.out.println(slots.last());             // 50  largest
        System.out.println(slots.ceiling(26));        // 30  smallest value >= 26
        System.out.println(slots.floor(26));          // 25  largest value <= 26
        System.out.println(slots.higher(30));         // 40  strictly greater than 30
        System.out.println(slots.lower(30));          // 25  strictly less than 30
        System.out.println(slots.headSet(30));        // [20, 25]       everything < 30
        System.out.println(slots.tailSet(30));        // [30, 40, 50]   everything >= 30
        System.out.println(slots.pollFirst());        // 20  (removes AND returns the smallest)
        System.out.println(slots.descendingSet());    // [50, 40, 30, 25]

        // Want reverse order from the start?  new TreeSet<>(Comparator.reverseOrder())
    }

    // ---------------- 6. HashMap (C++ unordered_map) ----------------
    // The most-used collection in real code: look things up by key. Keys are unique.
    // Speed: put / get / remove / containsKey are ~O(1). No ordering guarantee.
    static void hashMapDemo() {
        title("HashMap");
        Map<String, Integer> stock = new HashMap<>();

        // ADD / MODIFY: put() does both (new key = add, existing key = overwrite)
        stock.put("apple", 10);
        stock.put("banana", 5);
        stock.put("apple", 12);                       // overwrites -> apple=12
        stock.putIfAbsent("cherry", 7);               // only adds if the key is missing
        stock.putIfAbsent("apple", 999);              // ignored: apple already exists

        // READ
        System.out.println(stock.get("apple"));                // 12
        System.out.println(stock.get("mango"));                // null (missing key, no error)
        System.out.println(stock.getOrDefault("mango", 0));    // 0    (safer)
        System.out.println(stock.containsKey("banana"));       // true
        System.out.println(stock.size());                      // 3
        // GOTCHA: int n = stock.get("mango");  -> NullPointerException (null can't become an int)

        // MODIFY based on the old value
        stock.merge("banana", 3, Integer::sum);                // 5 + 3 = 8 (adds the key if missing)
        stock.compute("cherry", (k, v) -> v == null ? 1 : v - 1);   // 7 -> 6
        stock.replaceAll((k, v) -> v + 1);                     // +1 to every value

        // REMOVE
        stock.remove("cherry");                       // by key
        stock.put("banana", 0);                       // pretend banana sold out
        stock.values().removeIf(qty -> qty == 0);     // drop entries by condition
        System.out.println(stock);                    // {apple=13}

        // LOOP: three views of a map
        Map<String, Integer> ages = new HashMap<>(Map.of("asha", 21, "ravi", 25));
        for (String name : ages.keySet()) {           // just keys
            System.out.println(name);
        }
        for (int age : ages.values()) {               // just values
            System.out.println(age);
        }
        for (Map.Entry<String, Integer> e : ages.entrySet()) {   // both (most common)
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
        ages.forEach((name, age) -> System.out.println(name + " is " + age));   // lambda style

        // IRL #1: count words (the classic)
        Map<String, Integer> freq = new HashMap<>();
        for (String w : "to be or not to be".split(" ")) {
            freq.merge(w, 1, Integer::sum);           // "add 1, or start at 1"
        }
        System.out.println(freq);                     // {not=1, or=1, be=2, to=2} (order varies)

        // IRL #2: group items by a key (key -> list of items)
        List<String> names = List.of("amit", "anu", "bala", "bhavna", "chitra");
        Map<Character, List<String>> byLetter = new HashMap<>();
        for (String n : names) {
            byLetter.computeIfAbsent(n.charAt(0), k -> new ArrayList<>()).add(n);
        }
        System.out.println(byLetter);                 // {a=[amit, anu], b=[bala, bhavna], c=[chitra]}
    }

    // ---------------- 7. LinkedHashMap ----------------
    // A HashMap that remembers order. Two uses: keep insertion order (menus, JSON-like
    // output), or build an LRU cache (interview favourite).
    static void linkedHashMapDemo() {
        title("LinkedHashMap");
        Map<String, Integer> menu = new LinkedHashMap<>();
        menu.put("tea", 20);
        menu.put("coffee", 30);
        menu.put("juice", 40);
        System.out.println(menu);                     // {tea=20, coffee=30, juice=40}

        // IRL: LRU cache. Keeps the N most recently used entries, evicts the rest.
        // accessOrder = true means get() moves an entry to the "newest" end.
        final int capacity = 2;
        Map<String, String> cache = new LinkedHashMap<String, String>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > capacity;             // too big? drop the least recently used
            }
        };
        cache.put("u1", "Asha");
        cache.put("u2", "Ravi");
        cache.get("u1");                              // touch u1, so u2 is now the oldest
        cache.put("u3", "Meera");                     // over capacity -> u2 is evicted
        System.out.println(cache.keySet());           // [u1, u3]
    }

    // ---------------- 8. TreeMap (C++ map) ----------------
    // Keys always sorted. Use for: leaderboards, price/grade tiers, timelines,
    // anything with "nearest key" lookups. Speed: O(log n).
    static void treeMapDemo() {
        title("TreeMap");
        TreeMap<Integer, String> grades = new TreeMap<>();   // minimum score -> grade
        grades.put(90, "A");
        grades.put(80, "B");
        grades.put(70, "C");
        grades.put(0, "F");

        // IRL: score -> grade, by finding the nearest key at-or-below the score
        System.out.println(grades.floorEntry(85).getValue());   // B  (nearest key <= 85 is 80)
        System.out.println(grades.floorKey(95));                // 90
        System.out.println(grades.firstKey() + " " + grades.lastKey());   // 0 90
        System.out.println(grades.firstEntry());                // 0=F
        System.out.println(grades.ceilingKey(71));              // 80 (nearest key >= 71)
        System.out.println(grades.headMap(80));                 // {0=F, 70=C}   keys < 80
        System.out.println(grades.tailMap(80));                 // {80=B, 90=A}  keys >= 80

        grades.remove(0);
        System.out.println(grades.pollFirstEntry());            // 70=C (removes AND returns)
        System.out.println(grades.descendingMap());             // {90=A, 80=B}

        // Reverse order from the start?  new TreeMap<>(Comparator.reverseOrder())
    }

    // ---------------- 9. ArrayDeque (C++ stack / queue / deque) ----------------
    // Use for BOTH a stack (last in, first out) and a queue (first in, first out).
    // Faster than Stack and LinkedList. Does not allow null.
    static void arrayDequeDemo() {
        title("ArrayDeque");

        // As a STACK: undo history, browser back button, bracket matching
        Deque<String> undo = new ArrayDeque<>();
        undo.push("typed A");
        undo.push("typed B");
        undo.push("deleted C");
        System.out.println(undo.peek());              // deleted C (look at the top, don't remove)
        System.out.println(undo.pop());               // deleted C (remove the top)
        System.out.println(undo);                     // [typed B, typed A]

        // As a QUEUE: print jobs, BFS, request buffers
        Queue<String> jobs = new ArrayDeque<>();
        jobs.offer("job1");                           // add at the BACK
        jobs.offer("job2");
        jobs.offer("job3");
        System.out.println(jobs.peek());              // job1 (front, not removed)
        System.out.println(jobs.poll());              // job1 (removed from the FRONT)
        System.out.println(jobs.size());              // 2

        // Both ends (double-ended): sliding-window problems
        Deque<Integer> window = new ArrayDeque<>();
        window.offerFirst(1);                         // [1]
        window.offerLast(2);                          // [1, 2]
        window.offerFirst(0);                         // [0, 1, 2]
        window.pollLast();                            // removes 2 -> [0, 1]
        window.pollFirst();                           // removes 0 -> [1]
        System.out.println(window);                   // [1]

        // GOTCHA: pop()/remove() on an EMPTY deque throw NoSuchElementException,
        // while peek()/poll() just return null. Prefer peek/poll when "empty" is possible.
    }

    // A record is a tiny immutable class (Java 16+). Handy for small data holders.
    record Task(String name, int priority) {}

    // ---------------- 10. PriorityQueue (C++ priority_queue) ----------------
    // A heap: poll() always hands you the SMALLEST item first (by default).
    // Use for: task schedulers, top-K problems, Dijkstra.
    // Speed: offer/poll are O(log n), peek is O(1).
    static void priorityQueueDemo() {
        title("PriorityQueue");
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(5);
        minHeap.offer(1);
        minHeap.offer(3);
        System.out.println(minHeap.peek());           // 1 (smallest, not removed)
        System.out.println(minHeap.poll());           // 1 (removed)
        System.out.println(minHeap.poll());           // 3

        // Max-heap (biggest first): flip the comparator.
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.addAll(List.of(5, 1, 3));
        System.out.println(maxHeap.poll());           // 5

        // IRL: task scheduler. Lowest priority number runs first.
        PriorityQueue<Task> tasks = new PriorityQueue<>(Comparator.comparingInt(Task::priority));
        tasks.offer(new Task("write report", 3));
        tasks.offer(new Task("fix prod bug", 1));
        tasks.offer(new Task("reply to email", 2));
        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());         // fix prod bug, reply to email, write report
        }

        // IRL: top-3 highest scores, using a min-heap capped at size 3
        int[] scores = {50, 90, 20, 70, 85, 60};
        PriorityQueue<Integer> top3 = new PriorityQueue<>();
        for (int s : scores) {
            top3.offer(s);
            if (top3.size() > 3) {
                top3.poll();                          // kick out the smallest
            }
        }
        System.out.println(top3);                     // holds 70, 85, 90 (but see the gotcha)
        // GOTCHA: printing/iterating a PriorityQueue shows internal heap order.
        // Only poll() gives sorted order.
    }

    // ---------------- 11. Utilities you'll use daily ----------------
    static void utilitiesDemo() {
        title("Utilities");

        // Immutable (read-only) collections: perfect for constants
        List<String> roles = List.of("admin", "editor", "viewer");
        Set<String> tags = Set.of("java", "backend");
        Map<String, Integer> limits = Map.of("free", 10, "pro", 100);
        try {
            roles.add("hacker");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of() is read-only: " + roles + " " + tags.size() + " " + limits.get("pro"));
        }
        List<String> editable = new ArrayList<>(roles);   // need to change it? make a mutable copy
        editable.add("guest");
        System.out.println(editable);

        // Array <-> List
        String[] arr = {"x", "y", "z"};
        List<String> fromArray = new ArrayList<>(Arrays.asList(arr));   // array -> mutable list
        String[] backToArray = fromArray.toArray(new String[0]);        // list -> array
        System.out.println(Arrays.toString(backToArray));               // [x, y, z]
        // (int[] <-> List<Integer> needs streams or a loop. Topic for later.)

        // The Collections class: helpers that work on any list
        List<Integer> nums = new ArrayList<>(List.of(4, 2, 9, 1, 2));
        Collections.sort(nums);                       // [1, 2, 2, 4, 9]
        Collections.reverse(nums);                    // [9, 4, 2, 2, 1]
        Collections.swap(nums, 0, 4);                 // swap positions 0 and 4 -> [1, 4, 2, 2, 9]
        Collections.shuffle(nums);                    // random order
        System.out.println(Collections.max(nums));          // 9
        System.out.println(Collections.min(nums));          // 1
        System.out.println(Collections.frequency(nums, 2)); // 2

        // Sorting objects with a Comparator (you'll do this constantly)
        List<Task> todo = new ArrayList<>(List.of(
                new Task("write", 2), new Task("deploy", 1), new Task("email", 3)));
        todo.sort(Comparator.comparing(Task::name));                     // by name, A-Z
        System.out.println(todo.get(0).name());                          // deploy
        todo.sort(Comparator.comparingInt(Task::priority).reversed());   // high priority first
        System.out.println(todo.get(0).name());                          // email
        // Tie-breaker: Comparator.comparingInt(Task::priority).thenComparing(Task::name)

        // Removing while looping: for-each + list.remove() throws ConcurrentModificationException.
        List<Integer> data = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6));
        Iterator<Integer> it = data.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) {
                it.remove();                          // safe removal in the middle of a loop
            }
        }
        System.out.println(data);                     // [1, 3, 5]
        // ...or just: data.removeIf(n -> n % 2 == 0);  (cleaner, prefer this)
    }

    enum Status { TODO, DOING, DONE }

    // ---------------- 12. Legacy + special-purpose (know the names) ----------------
    static void legacyAndSpecialDemo() {
        title("Legacy + special-purpose");

        // Stack: old class, still in many tutorials and interviews. In new code use ArrayDeque.
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        System.out.println(st.pop() + " " + st.peek());   // 2 1
        // Vector = old synchronized ArrayList. Hashtable = old synchronized HashMap. Avoid both.

        // EnumMap: a HashMap that is faster and always in enum order, when keys are an enum.
        EnumMap<Status, Integer> counts = new EnumMap<>(Status.class);
        counts.put(Status.DONE, 5);
        counts.put(Status.TODO, 3);
        System.out.println(counts);                   // {TODO=3, DONE=5} (enum order, not insertion order)
        // EnumSet is the same idea for sets.

        // THREAD-SAFE versions. Real backends have many threads touching shared data:
        //   ConcurrentHashMap     -> thread-safe HashMap (shared counters, caches)
        //   CopyOnWriteArrayList  -> thread-safe ArrayList (many reads, few writes)
        //   LinkedBlockingQueue   -> thread-safe queue (producer/consumer)
        // A plain HashMap shared between threads can silently corrupt data.
        ConcurrentHashMap<String, Integer> hits = new ConcurrentHashMap<>();
        hits.merge("/home", 1, Integer::sum);         // atomic: safe even from many threads
        hits.merge("/home", 1, Integer::sum);
        System.out.println(hits);                     // {/home=2}
    }
}
