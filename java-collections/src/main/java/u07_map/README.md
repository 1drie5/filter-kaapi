# 07 - Map

## What is a Map?

A `Map` stores **key-value pairs**. Each key appears at most once and maps to exactly one value. You look a value up by its key, not by an index or by searching.

```java
Map<String, Integer> marks = new HashMap<>();
marks.put("Grace", 91);
marks.get("Grace");   // 91
```

| Idea               | Rule                                                                                   |
| ------------------ | -------------------------------------------------------------------------------------- |
| Keys               | Unique. Putting an existing key **replaces** its value.                                |
| Values             | Can repeat.                                                                            |
| Lookup             | By key: `get(key)`, `containsKey(key)`.                                                |
| Not a `Collection` | `Map` does not extend `Collection` or `Iterable`, so you cannot loop over it directly. |

## Learning order

The programs build on each other, and the sections below follow the same order.

| #   | Program                   | What you learn                                                                                       |
| --- | ------------------------- | ---------------------------------------------------------------------------------------------------- |
| 1   | `HashMapBasicsDemo`       | `put`, `get`, `getOrDefault`, `containsKey`, `remove`, `putIfAbsent`, `putAll`, null keys and values |
| 2   | `MapIterationDemo`        | The three views, `forEach`, changing values, removing safely                                         |
| 3   | `FrequencyCounterDemo`    | Counting with `getOrDefault` and `merge`                                                             |
| 4   | `HashMapVsHashtableDemo`  | Null rules, legacy vs modern                                                                         |
| 5   | `CustomKeyHashMapDemo`    | `equals()` and `hashCode()` for your own key classes                                                 |
| 6   | `LinkedHashMapDemo`       | Insertion order and access order                                                                     |
| 7   | `TreeMapBasicsDemo`       | Sorted keys and `Comparator`                                                                         |
| 8   | `SortedMapMethodsDemo`    | `firstKey`, `lastKey`, `headMap`, `tailMap`, `subMap`                                                |
| 9   | `NavigableMapMethodsDemo` | Closest-key search, polling, descending order                                                        |
| 10  | `GraphAdjacencyListDemo`  | A map of lists used as a graph                                                                       |

Programs 7, 8 and 9 go together: learn `TreeMap` first, then the `SortedMap` methods it provides, then the extra `NavigableMap` methods. Sections marked **Advanced note** (`SequencedMap` and concurrency) can wait until your second reading.

## The Map family

```text
Map                                           <- separate; NOT a Collection
├── HashMap -> LinkedHashMap
├── Hashtable                                 (legacy)
├── SortedMap -> NavigableMap -> TreeMap
└── ConcurrentMap -> ConcurrentHashMap        <- java.util.concurrent
```

- Arrows (`->`) point from a type to a type that extends or implements it. For example, `LinkedHashMap` extends `HashMap`, and `TreeMap` implements `NavigableMap`.
- `Hashtable` and `HashMap` both implement `Map` directly.

**Advanced note (Java 21+):** `SequencedMap` is a Java 21 interface for maps with a defined encounter order (the order in which entries appear when you loop over the map). `LinkedHashMap` implements it, and `SortedMap` extends it, so `NavigableMap` and `TreeMap` get it too. `HashMap` is not a `SequencedMap`.

It provides methods such as `firstEntry()`, `lastEntry()`, `pollFirstEntry()`, `pollLastEntry()`, `putFirst()`, `putLast()` and `reversed()`. `NavigableMap` and `TreeMap` already had the first four entry methods before Java 21; Java 21 makes them available through `SequencedMap` as well, so `LinkedHashMap` gets them too. `putFirst()`, `putLast()` and `reversed()` are new in Java 21. Sorted maps decide their own order, so `TreeMap` throws `UnsupportedOperationException` for `putFirst()` and `putLast()`.

## Core methods

| Method                           | What it does                                                                                                                                                                          |
| -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `put(key, value)`                | Adds the pair, or replaces the value of an existing key. Returns the **previous** value, or `null` if there was no previous mapping or the previous value was `null`.                 |
| `get(key)`                       | Returns the value, or `null` if there is no such key (or the key is mapped to `null`).                                                                                                |
| `getOrDefault(key, fallback)`    | Returns the value, or `fallback` if the key is **absent**. If the key is present and mapped to `null`, it returns `null`.                                                             |
| `containsKey(key)`               | Is this key present? Fast in hash maps and O(log n) in `TreeMap`.                                                                                                                     |
| `containsValue(value)`           | Is this value present? Checks every value, so it is O(n).                                                                                                                             |
| `remove(key)`                    | Removes the pair. Returns the removed value, or `null` if there was no mapping or its value was `null`.                                                                               |
| `putIfAbsent(key, value)`        | Adds the pair if the key is absent **or currently mapped to `null`**. Returns the existing value, or `null`.                                                                          |
| `putAll(otherMap)`               | Copies every pair from another map. If a key exists in both, the incoming value wins. It is the `Map` version of `addAll()`.                                                          |
| `merge(key, value, function)`    | If the key is absent or mapped to `null`, stores `value`. Otherwise stores `function(oldValue, value)`. If the function returns `null`, the key is removed.                           |
| `computeIfAbsent(key, function)` | If the key is absent or mapped to `null`, computes the value with `function` and stores it (no mapping is recorded if the function returns `null`). Returns the value now in the map. |
| `size()`, `isEmpty()`, `clear()` | Same meaning as in `Collection`.                                                                                                                                                      |

`get()` returning `null` is ambiguous in maps that allow null values: the key may be missing, or its value may really be `null`. Use `containsKey()` to tell them apart. `getOrDefault()` only supplies the fallback for a **missing** key, not for a key that is mapped to `null`.

## Common implementations

| Class               | Internal structure                                                       | Order                                            | Null key                          | Null values | Thread-safe                | `get`, `put`, `remove` |
| ------------------- | ------------------------------------------------------------------------ | ------------------------------------------------ | --------------------------------- | ----------- | -------------------------- | ---------------------- |
| `HashMap`           | Hash table                                                               | No guaranteed order                              | One allowed                       | Allowed     | No                         | O(1) on average        |
| `LinkedHashMap`     | Hash table plus linked list                                              | Insertion order by default; can use access order | One allowed                       | Allowed     | No                         | O(1) on average        |
| `TreeMap`           | Balanced search tree (red-black tree in the standard JDK implementation) | Sorted by key                                    | Not allowed with natural ordering | Allowed     | No                         | O(log n)               |
| `Hashtable`         | Hash table                                                               | No guaranteed order                              | Not allowed                       | Not allowed | Yes (synchronized methods) | O(1) on average        |
| `ConcurrentHashMap` | Hash table                                                               | No guaranteed order                              | Not allowed                       | Not allowed | Yes                        | O(1) on average        |

Time complexities are typical expectations, not guarantees for every operation or input. Hash-based operations are O(1) on average; collisions and resizing can affect individual operations.

**Natural ordering** is Java's default sorting order for a type, defined by `Comparable`: A to Z for Strings, smallest to largest for numbers.

**Looping over all entries:** `LinkedHashMap` and `TreeMap` take O(n), where n is the number of entries. A `HashMap` takes time proportional to its capacity plus its size, because it also walks the empty buckets.

### Which one should I use?

| You need                                       | Use                 |
| ---------------------------------------------- | ------------------- |
| Fast lookup and you do not care about order    | `HashMap`           |
| Entries in insertion order (or an LRU cache)   | `LinkedHashMap`     |
| Keys sorted, or range and closest-key searches | `TreeMap`           |
| Several threads reading and writing            | `ConcurrentHashMap` |
| A small fixed map that never changes           | `Map.of(...)`       |

Avoid `Hashtable` in new code. It is a legacy class from Java 1.0.

## Map is not a Collection, but it provides Collection views

| Method       | Returns                | Why                              |
| ------------ | ---------------------- | -------------------------------- |
| `keySet()`   | `Set<K>`               | Map keys are unique              |
| `values()`   | `Collection<V>`        | Values may repeat                |
| `entrySet()` | `Set<Map.Entry<K, V>>` | Each entry is one key-value pair |

These are **views backed by the map**, not copies:

- Removing a key or entry through a view removes the pair from the map.
- Changes made to the map show up in its views.
- Adding through a view is not supported: `keySet().add(key)` throws `UnsupportedOperationException`.

## Iterating over a Map

Loop over one of the three views:

```java
for (String name : marks.keySet()) { ... }                       // keys
for (Integer mark : marks.values()) { ... }                      // values
for (Map.Entry<String, Integer> e : marks.entrySet()) {         // key and value together
    System.out.println(e.getKey() + " = " + e.getValue());
}
marks.forEach((name, mark) -> System.out.println(name + " " + mark));   // shortest
```

- Prefer `entrySet()` when you need both key and value. It avoids a `get(key)` lookup for every key.
- Use `Integer`, not `int`, as the loop variable over `values()`. A map can hold null values, and unboxing `null` into `int` throws `NullPointerException`.
- `e.setValue(...)` changes a value while you loop.
- Adding or removing entries directly while you loop over a **fail-fast** map (one that detects certain unsafe changes during iteration), such as `HashMap`, can throw `ConcurrentModificationException`. This detection is best-effort, not guaranteed. Remove safely with `Iterator.remove()` or `removeIf()` on a view:

```java
marks.entrySet().removeIf(entry -> entry.getKey().startsWith("J"));
```

- Calling `put()` for a key that already exists does not change the map's structure, so it is safe in `HashMap`, an insertion-order `LinkedHashMap`, and `TreeMap`. In an **access-order** `LinkedHashMap`, accessing an entry (for example with `get()` or `put()`) can move it to the end, and doing that while you loop can throw `ConcurrentModificationException`. Accessing the entry that is already at the end changes nothing.

## Frequency counter

The item is the key and its count is the value.

```java
Map<String, Integer> count = new HashMap<>();
for (String word : words) {
    count.merge(word, 1, Integer::sum);                  // shortest
    // count.put(word, count.getOrDefault(word, 0) + 1); // the same, longer
}
```

- `merge()` stores `1` the first time a word appears, and adds `1` after that.
- Time: O(n) on average. Space: O(k), where k is the number of unique items.
- Counting characters works the same way, with `Map<Character, Integer>`.

## HashMap vs Hashtable

|              | `HashMap`   | `Hashtable`                       |
| ------------ | ----------- | --------------------------------- |
| Null key     | One allowed | `NullPointerException`            |
| Null value   | Allowed     | `NullPointerException`            |
| Synchronized | No          | Yes (legacy synchronized methods) |
| Since        | Java 1.2    | Java 1.0 (legacy)                 |

For new code, prefer `HashMap`, and use `ConcurrentHashMap` when concurrent access is required.

**Advanced note (concurrency):** `ConcurrentHashMap` does not allow null keys or values either. Its iterators are weakly consistent and do not throw `ConcurrentModificationException` if the map changes during a loop. Making each method synchronized does not make a **sequence** of calls safe. A check-then-put (`if (!map.containsKey(k)) map.put(k, v)`) can still go wrong with two threads. Use an atomic method such as `putIfAbsent()` or `merge()` on a `ConcurrentHashMap` instead.

## How HashMap works

A `HashMap` is a hash table: an array of **buckets** (slots where entries are stored).

1. `hashCode()` of the key helps choose the bucket.
2. `equals()` decides whether a key in that bucket is the same key.
3. A **collision** is two different keys landing in the same bucket. They may have the same `hashCode()`, or different hash codes that map to the same bucket index. Both keys are kept, because `equals()` tells them apart. For example, `"Aa"` and `"BB"` are different Strings with the same hash code (2112); see `HashSetCollisionDemo` in the Set chapter.
4. When the table gets too full (default load factor 0.75), it grows. Since Java 8, a bucket with many collisions can be converted into a balanced tree, which can improve lookup performance in heavily collided buckets.

### Using your own class as a key

Override **both** `equals()` and `hashCode()`, using the same fields. Without them, two objects with the same data are different keys:

```java
Map<PlainStudent, String> plain = new HashMap<>();
plain.put(new PlainStudent("Ahamed", 1), "A");
plain.put(new PlainStudent("Ahamed", 1), "B");
plain.size();   // 2
plain.get(new PlainStudent("Ahamed", 1));   // null
```

Rule: if `a.equals(b)` is `true`, then `a.hashCode()` must equal `b.hashCode()`. Use `Objects.equals()` and `Objects.hash()` so a `null` field does not cause a `NullPointerException`.

Keys should also be **immutable** (cannot be changed after creation). If fields used by `equals()` or `hashCode()` change after a key is stored, the map may no longer be able to find that entry:

```java
List<Integer> key = new ArrayList<>(List.of(1));
Map<List<Integer>, String> map = new HashMap<>();
map.put(key, "v");
key.add(2);
map.get(key);   // null: the entry is still in the map, but lost
```

Time: `put`, `get` and `remove` are O(1) on average, as long as `hashCode()` spreads keys well.

## LinkedHashMap

A `LinkedHashMap` is a `HashMap` that also keeps a linked list of its entries. It uses a little more memory.

- **Insertion order** (default): iteration follows the order in which keys were first added. Updating an existing key does not move it. Removing a key and adding it again puts it at the end.
- **Access order**: `new LinkedHashMap<>(16, 0.75f, true)`. Methods such as `get()` and `put()` count as accesses. When an entry is accessed, it moves to the end if it is not already there, so the **least recently accessed** entry stays first. This is what makes an LRU cache possible. The three arguments are:
  - `16`: the initial capacity (the number of buckets to start with; this is the default).
  - `0.75f`: the load factor (how full the table may get before it grows; this is the default).
  - `true`: turns on access-order mode (`false` gives insertion order).
- Override `removeEldestEntry()` on an access-order map and you get a fixed-size **LRU cache**:

```java
Map<String, Integer> lru = new LinkedHashMap<>(16, 0.75f, true) {
    protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
        return size() > 2;   // keep at most 2 entries
    }
};
```

Time: `put`, `get` and `remove` are O(1) on average, and iteration is O(n), in insertion order (or access order, if enabled).

## TreeMap and sorted maps

A `TreeMap` keeps its keys **sorted**, using natural ordering (`Comparable`) or a `Comparator` you pass in.

```java
Map<String, Integer> byName = new TreeMap<>();                              // A to Z
Map<String, Integer> reversed = new TreeMap<>(Collections.reverseOrder());  // Z to A
```

- "Same key" means `compareTo()` / `compare()` returns `0`, **not** `equals()`. With `String.CASE_INSENSITIVE_ORDER`, `"ahamed"` and `"AHAMED"` are one key: the first spelling stays and the value is replaced.
- The ordering should be consistent with `equals()`; if it is not, the map can behave differently from the general `Map` contract.
- A null key throws `NullPointerException` with natural ordering. A `TreeMap` with a custom comparator can allow a null key if that comparator supports it. Null values are allowed.

### SortedMap

| Method                    | Returns                                                                  |
| ------------------------- | ------------------------------------------------------------------------ |
| `firstKey()`, `lastKey()` | Smallest / largest key. Throws `NoSuchElementException` on an empty map. |
| `headMap(to)`             | Entries with keys **less than** `to`                                     |
| `tailMap(from)`           | Entries with keys **greater than or equal to** `from`                    |
| `subMap(from, to)`        | `from` is included, `to` is **not**                                      |
| `comparator()`            | The `Comparator` in use, or `null` for natural ordering                  |

### NavigableMap

`NavigableMap` extends `SortedMap` with methods that find the **closest** key. When there is no such key they return `null` instead of throwing.

| Method                                                                                               | Returns                                                                 |
| ---------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------- |
| `lowerKey(k)`                                                                                        | Greatest key **less than** `k`                                          |
| `floorKey(k)`                                                                                        | Greatest key **less than or equal to** `k`                              |
| `ceilingKey(k)`                                                                                      | Smallest key **greater than or equal to** `k`                           |
| `higherKey(k)`                                                                                       | Smallest key **greater than** `k`                                       |
| `floorEntry(k)` and the other `...Entry` versions                                                    | The key **and** value together                                          |
| `pollFirstEntry()`, `pollLastEntry()`                                                                | Removes and returns the first / last entry (`null` if the map is empty) |
| `headMap(to, inclusive)`, `tailMap(from, inclusive)`, `subMap(from, fromInclusive, to, toInclusive)` | Ranges where **you** choose whether each end is included                |
| `descendingMap()`                                                                                    | The same map in reverse order                                           |

`headMap()`, `tailMap()`, `subMap()` and `descendingMap()` return live **views**, not copies. A change in the view shows up in the map and the other way round. Putting a key outside a view's range throws `IllegalArgumentException`.

### TreeMap complexity

| Operation                                                         | Time              |
| ----------------------------------------------------------------- | ----------------- |
| `get`, `put`, `remove`, `containsKey`                             | O(log n)          |
| `firstKey`, `lastKey`, `floorKey`, `ceilingKey`, `pollFirstEntry` | O(log n)          |
| Creating a `headMap` / `tailMap` / `subMap` view                  | O(1) (no copying) |
| `get`, `put`, `firstKey`, `lastKey` on a view                     | O(log n)          |
| Looping over all entries                                          | O(n)              |

These figures describe `TreeMap`. The `SortedMap` interface itself makes no promise about complexity.

## Graph as an adjacency list

Each node is a key, and its value is the list of nodes it connects to.

```java
Map<String, List<String>> graph = new LinkedHashMap<>();
graph.computeIfAbsent("A", k -> new ArrayList<>()).add("B");   // create the list the first time
graph.computeIfAbsent("B", k -> new ArrayList<>()).add("A");   // undirected: add both directions
```

- `addEdge`: O(1) amortized on average (amortized means constant time on average over many operations; the list occasionally has to resize). Neighbors: O(1) on average. Edge check with `contains()`: O(d). Space: O(V + E).
- Where: V = number of nodes (vertices), E = number of connections (edges), and d = number of neighbors of a particular node.
- Neighbors are stored in a `List`, so adding the same edge twice stores it twice. Use a `Set<String>` instead if you need to prevent that.
- A `LinkedHashMap` is used so the printed output keeps insertion order.

## Immutable maps

`Map.of(...)`, `Map.ofEntries(...)` and `Map.copyOf(...)` create unmodifiable maps:

- `Map.of(...)` takes up to 10 key-value pairs. Use `Map.ofEntries(...)` for more.
- `put()`, `remove()` and similar methods throw `UnsupportedOperationException`.
- Duplicate keys in `Map.of(...)` throw `IllegalArgumentException`.
- Null keys and null values are not allowed, and `get(null)` also throws `NullPointerException`.
- Do not rely on their iteration order.

## Common mistakes and details to remember

1. **Treating `get()` returning `null` as "missing".** The key may exist with a `null` value. Use `containsKey()` to tell the two cases apart. `getOrDefault()` only replaces a **missing** key.

2. **Unboxing a missing value into a primitive.**

   ```java
   int mark = marks.get("Nadia");   // NullPointerException if "Nadia" is missing
   ```

   Use `marks.getOrDefault("Nadia", 0)`, or an `Integer` variable. (If the key is present but mapped to `null`, `getOrDefault()` still returns `null`.)

3. **Overriding only one of `equals()` and `hashCode()`.** Override both, with the same fields.

4. **Changing a key after storing it.** The entry becomes unreachable. Prefer immutable keys such as `String`, `Integer`, or your own class with `final` fields.

5. **Adding or removing entries while looping.** This can throw `ConcurrentModificationException`, and the check is best-effort. Use `Iterator.remove()` or `removeIf()`. Updating a value with `setValue()` is fine, and so is `put()` on an existing key in `HashMap`, insertion-order `LinkedHashMap` and `TreeMap`.

6. **Relying on `HashMap` iteration order.** It is not guaranteed. Use `LinkedHashMap` for insertion order or `TreeMap` for sorted order.

7. **Using `null` with the wrong map.** `Hashtable`, `ConcurrentHashMap` and `Map.of()` reject null keys and values. `TreeMap` rejects a null key with natural ordering.

8. **Modifying an unmodifiable map.** `Map.of()` maps throw `UnsupportedOperationException`. `Collections.unmodifiableMap(map)` returns an unmodifiable **view**, not a copy: changes to the original map still show through it.

9. **Using a `TreeMap` comparator that disagrees with `equals()`.** With `String.CASE_INSENSITIVE_ORDER`, `"ahamed"` and `"AHAMED"` count as the same key even though `equals()` says they differ.

10. **Reaching for `Hashtable`.** Use `HashMap`, or `ConcurrentHashMap` for threads. Synchronizing each method does not make compound operations such as check-then-put thread-safe.

## Files in this section

1. **`HashMapBasicsDemo.java`**: `put()` returning the previous value, `get()`, `getOrDefault()`, `containsKey()`, `containsValue()`, `putIfAbsent()`, `putAll()`, `remove()`, one null key, null values, and `clear()`.
2. **`MapIterationDemo.java`**: looping over `keySet()`, `values()` and `entrySet()`, `forEach()` with a lambda, `setValue()`, `Iterator.remove()`, `removeIf()`, and a demonstration of how adding a key during iteration can cause `ConcurrentModificationException`.
3. **`FrequencyCounterDemo.java`**: counting words with `getOrDefault()` and with `merge()`, and counting the characters of "banana".
4. **`HashMapVsHashtableDemo.java`**: `HashMap` accepting a null key and a null value, while `Hashtable` throws `NullPointerException` for both.
5. **`CustomKeyHashMapDemo.java`**: a key class without `equals()` and `hashCode()` compared with one that has them, and how that changes `size()` and `get()`.
6. **`LinkedHashMapDemo.java`**: `HashMap` and `LinkedHashMap` side by side, an update that keeps its place, a removed key that goes to the end when re-added, and an access-order map.
7. **`TreeMapBasicsDemo.java`**: sorted keys, replacing a value, a reverse-order comparator, a case-insensitive comparator that merges keys, and the null-key `NullPointerException`.
8. **`SortedMapMethodsDemo.java`**: `firstKey()`, `lastKey()`, `headMap()`, `tailMap()`, `subMap()`, `comparator()`, live views, the `IllegalArgumentException` for a key outside a view's range, and `firstKey()` on an empty map.
9. **`NavigableMapMethodsDemo.java`**: `lowerKey()`, `floorKey()`, `ceilingKey()`, `higherKey()`, `floorEntry()`, `null` for no match, ranges with include/exclude flags, `descendingMap()`, and `pollFirstEntry()` / `pollLastEntry()`.
10. **`GraphAdjacencyListDemo.java`**: an undirected graph stored as a map from each node to its list of neighbors, using `computeIfAbsent()`, with neighbors, degree, and edge checks.
