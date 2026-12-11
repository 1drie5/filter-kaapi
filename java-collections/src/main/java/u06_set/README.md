# 06 - Set

## What is a `Set`?

`Set<E>` is an interface in `java.util`. It is a collection that **never holds duplicates**.

- `Set` extends `Collection`, so it has the normal methods such as `add()`, `remove()`, `contains()`, `size()`, `isEmpty()`, and `clear()`.
- It has **no index**, so there is no `get(i)`.
- `add(e)` returns `true` if the element was added, and `false` if it was already there (the set is not changed).
- Whether an element is a "duplicate" depends on the implementation: `HashSet` and `LinkedHashSet` use `equals()` and `hashCode()`. `TreeSet` uses `compareTo()` or `compare()`.

### The three main implementations

| Class           | Order of elements                         | `add` / `remove` / `contains` | `null`                            |
| --------------- | ----------------------------------------- | ----------------------------- | --------------------------------- |
| `HashSet`       | **no promise**                            | O(1) on average               | one `null` allowed                |
| `LinkedHashSet` | **insertion order**                       | O(1) on average               | one `null` allowed                |
| `TreeSet`       | **sorted** (natural or by a `Comparator`) | O(log n)                      | not allowed with natural ordering |

Interfaces: `Set` → `SortedSet` → `NavigableSet`. `TreeSet` implements `NavigableSet`.

## `HashSet`

`HashSet` is a `Set` stored in a **hash table**.

- It never holds duplicates.
- `add`, `remove`, and `contains` are fast: **O(1) on average**.
- It does **not** promise any order. The order you see when printing may differ from the order you added.
- It allows one `null`.

### What `HashSetBasicsDemo.java` does

| Step              | Code                                    | Result                                     |
| ----------------- | --------------------------------------- | ------------------------------------------ |
| Add a new element | `add("Ahamed")`                         | `true`                                     |
| Add a duplicate   | `add("Ahamed")` again                   | `false` (ignored)                          |
| Size              | `size()` after Ahamed, Grace, Rabia     | `3`                                        |
| Remove            | `remove("Rabia")`, then `remove("Zed")` | `true`, then `false` (Zed was never there) |
| Add `null` twice  | `add(null)`, `add(null)`                | only one `null` is kept                    |
| Clear             | `clear()`, then `isEmpty()`             | `true`                                     |

### Iterating over a `Set`

A `Set` has no index, so use the **enhanced for-loop** or an **`Iterator`**. The order is not guaranteed for a `HashSet`.

**`SetIterationDemo.java`** shows three ways:

1. **Enhanced for-loop**: visits every element (in no promised order).
2. **`Iterator` with `iterator.remove()`**: the safe way to remove while looping. The demo removes `Jenifer`.
3. **`removeIf(...)`**: the shorter way. The demo removes every name with length 5 (`Grace` and `Rabia`).

Result: after step 2 the set is `[Ahamed, Grace, Rabia]`, and after step 3 it is `[Ahamed]`. (The order of printed elements may differ.)

Do **not** call `set.remove(...)` inside a for-each loop. That can throw `ConcurrentModificationException`.

## How `HashSet` finds duplicates: `hashCode()` and `equals()`

A `HashSet` is like a row of **boxes** (buckets). When you add an object, two methods work together:

| Method       | Its job                                                             |
| ------------ | ------------------------------------------------------------------- |
| `hashCode()` | a number that **helps determine the box** where the object goes     |
| `equals()`   | decides whether two objects in the same box are **really the same** |

`contains()` works the same way: `hashCode()` takes Java to one box, and `equals()` checks the few objects inside. That is why it is fast, and Java does not search the whole set.

### Collisions

A **collision** means two **different** objects have the **same** hash code, so they go to the same box. A collision does **not** break a `HashSet`: `equals()` still tells the objects apart, and both are kept.

**`HashSetCollisionDemo.java`**: the Strings `"Aa"` and `"BB"` are different, but both have hash code `2112`. The `String` class calculates it (`first × 31 + second`), and here it happens to match:

| Call                                 | Result                                           |
| ------------------------------------ | ------------------------------------------------ |
| `"Aa".hashCode()`, `"BB".hashCode()` | `2112`, `2112`                                   |
| `"Aa".equals("BB")`                  | `false`                                          |
| `add("Aa")`                          | `true`                                           |
| `add("BB")`                          | `true` (same box, but `equals()` says different) |
| `add("Aa")` again                    | `false` (`equals()` says duplicate)              |
| `size()`, `contains("BB")`           | `2`, `true`                                      |

### Your own classes need `equals()` and `hashCode()`

By default, Java thinks two objects are the same **only if they are the very same object in memory**. It ignores the data inside.

**`HashSetCustomObjectsDemo.java`** compares two versions of a student class:

| Class          | `equals()` and `hashCode()`       | Add `Ahamed(1)` twice | `contains(new ...("Ahamed", 1))` |
| -------------- | --------------------------------- | --------------------- | -------------------------------- |
| `PlainStudent` | not overridden                    | size = `2`            | `false`                          |
| `Student`      | overridden, using `name` and `id` | size = `1`            | `true`                           |

```java
@Override
public boolean equals(Object o) { ... }                    // compares id and name

@Override
public int hashCode() { return Objects.hash(name, id); }   // uses the same fields
```

**The golden rule:** if `a.equals(b)` is `true`, then `a.hashCode()` must equal `b.hashCode()`.

- The reverse is **not** required. `"Aa"` and `"BB"` have the same hash code but are not equal.
- Override **both** methods, and use the **same fields** in both.

## Set operations (`SetOperationsDemo.java`)

A `Set` can do math-style operations. `addAll()`, `retainAll()`, and `removeAll()` **change the set they are called on**, so the demo works on copies.

| Operation    | Method                      | With `a = {1, 2, 3, 4}`, `b = {3, 4, 5, 6}` |
| ------------ | --------------------------- | ------------------------------------------- |
| Union        | `union.addAll(b)`           | `[1, 2, 3, 4, 5, 6]`                        |
| Intersection | `intersection.retainAll(b)` | `[3, 4]`                                    |
| Difference   | `difference.removeAll(b)`   | `[1, 2]` (in `a`, but not in `b`)           |
| Subset check | `a.containsAll(b)`          | `false` (is `b` a subset of `a`?)           |

- `a.containsAll(Set.of(3, 4))` is `true`.
- `containsAll()` only checks. It does not change `a`, so `a` is still `[1, 2, 3, 4]`.
- Because these are `HashSet`s, the printed order is not guaranteed.

## `LinkedHashSet` (`LinkedHashSetDemo.java`)

`LinkedHashSet` is a `HashSet` that also **remembers insertion order**. It keeps a linked list as well, so it uses a little more memory.

The demo adds `Rabia, Ahamed, Grace, Jenifer` to both a `HashSet` and a `LinkedHashSet`:

| Step                                   | Result                                                    |
| -------------------------------------- | --------------------------------------------------------- |
| Print the `HashSet`                    | order may differ                                          |
| Print the `LinkedHashSet`              | `[Rabia, Ahamed, Grace, Jenifer]` (always)                |
| `linked.add("Ahamed")` (already in)    | nothing changes, `Ahamed` keeps its place                 |
| `remove("Rabia")`, then `add("Rabia")` | `[Ahamed, Grace, Jenifer, Rabia]`, it goes to the **end** |

## `TreeSet` (`TreeSetBasicsDemo.java`)

`TreeSet` keeps its elements **sorted**.

- `add`, `remove`, and `contains` are **O(log n)**.
- It uses the **natural ordering** (`Comparable`) by default, or a `Comparator` you give it. (See chapter 05.)
- A "duplicate" means `compareTo()` or `compare()` returns `0`, **not** `equals()`.
- It does **not** allow `null` with natural ordering, because `null` cannot be compared. `add(null)` throws `NullPointerException`.

| Step                                                              | Result                                                                 |
| ----------------------------------------------------------------- | ---------------------------------------------------------------------- |
| `new TreeSet<>(List.of(5, 1, 8, 3, 3))`                           | `[1, 3, 5, 8]` (the second `3` is ignored)                             |
| Names `Rabia, Ahamed, Grace`                                      | `[Ahamed, Grace, Rabia]`                                               |
| `new TreeSet<>(Collections.reverseOrder())`                       | `[Rabia, Grace, Ahamed]` (Z to A)                                      |
| `String.CASE_INSENSITIVE_ORDER`, add `ahamed`, `AhAmEd`, `AHAMED` | `[ahamed]`: all three compare as `0`, so the **first one added** stays |
| `names.add(null)`                                                 | `NullPointerException`                                                 |

## `SortedSet` (`SortedSetMethodsDemo.java`)

`SortedSet` is a `Set` whose elements are kept in sorted order. A for-each loop or an `Iterator` visits them in that order.

| Method             | What it returns                                  | On `[10, 20, 30, 40, 50]`       |
| ------------------ | ------------------------------------------------ | ------------------------------- |
| `first()`          | the smallest element                             | `10`                            |
| `last()`           | the largest element                              | `50`                            |
| `headSet(to)`      | elements **less than** `to`                      | `headSet(30)` is `[10, 20]`     |
| `tailSet(from)`    | elements **greater than or equal to** `from`     | `tailSet(30)` is `[30, 40, 50]` |
| `subSet(from, to)` | `from` is **included**, `to` is **not**          | `subSet(20, 40)` is `[20, 30]`  |
| `comparator()`     | the `Comparator`, or `null` for natural ordering | `null`                          |

- `headSet`, `tailSet`, and `subSet` return **views** of the original set, not copies. After `set.add(5)`, the earlier `headSet(30)` view shows `[5, 10, 20]`.
- A view accepts only values **inside its range**. `head.add(35)` throws `IllegalArgumentException`.
- `first()` and `last()` on an **empty** set throw `NoSuchElementException`.

## `NavigableSet` (`NavigableSetMethodsDemo.java`)

`NavigableSet` is a `SortedSet` that can also find the **closest** element.

| Method        | Returns                                           | On `[10, 20, 30, 40, 50]`                    |
| ------------- | ------------------------------------------------- | -------------------------------------------- |
| `lower(e)`    | greatest element **less than** `e`                | `lower(30)` is `20`                          |
| `floor(e)`    | greatest element **less than or equal to** `e`    | `floor(30)` is `30`, `floor(25)` is `20`     |
| `ceiling(e)`  | smallest element **greater than or equal to** `e` | `ceiling(25)` is `30`, `ceiling(30)` is `30` |
| `higher(e)`   | smallest element **greater than** `e`             | `higher(30)` is `40`                         |
| `pollFirst()` | removes and returns the smallest                  | `10`                                         |
| `pollLast()`  | removes and returns the largest                   | `50`                                         |

- If there is no such element, these methods return **`null`**. They do not throw an exception. For example, `lower(10)` and `higher(50)` return `null`, and `pollFirst()` on an empty set returns `null`.
- You can choose whether the end value is included:
  - `headSet(30, true)` is `[10, 20, 30]`
  - `tailSet(30, false)` is `[40, 50]`
  - `subSet(20, true, 40, true)` is `[20, 30, 40]`
- `descendingSet()` gives the reverse order: `[50, 40, 30, 20, 10]`.
- After `pollFirst()` and `pollLast()`, the set is `[20, 30, 40]`.

Remember the difference: `first()` / `last()` (from `SortedSet`) **throw** on an empty set. The navigation methods and `pollFirst()` / `pollLast()` return **`null`**.

## Which one should I use?

| Need                                        | Use             |
| ------------------------------------------- | --------------- |
| No duplicates, order does not matter        | `HashSet`       |
| No duplicates, keep the order I added them  | `LinkedHashSet` |
| No duplicates, always sorted                | `TreeSet`       |
| Find the closest value (`floor`, `ceiling`) | `TreeSet`       |
| A range of values (`headSet`, `subSet`)     | `TreeSet`       |

`HashSet` is the usual default, because it is the fastest.

## Common mistakes

1. **Expecting a `HashSet` to keep the order.** It does not promise any order. Use `LinkedHashSet` for insertion order or `TreeSet` for sorted order.
2. **Overriding only `equals()` or only `hashCode()`.** Override **both**, using the same fields. Otherwise duplicates may slip into a `HashSet`.
3. **Forgetting `equals()` and `hashCode()` on your own class.** Two objects with the same data are treated as different.
4. **Removing from a set inside a for-each loop.** Use `iterator.remove()` or `removeIf(...)`.
5. **Calling `addAll()`, `retainAll()`, or `removeAll()` on the original set.** They change it. Work on a copy.
6. **Expecting `TreeSet` to use `equals()` for duplicates.** It uses `compareTo()` / `compare()`. Two different objects that compare as `0` count as duplicates.
7. **Adding `null` to a `TreeSet`.** It throws `NullPointerException` with natural ordering.
8. **Calling `first()` or `last()` on an empty `SortedSet`.** It throws `NoSuchElementException`.
9. **Adding a value outside a view's range.** `headSet(...)`, `tailSet(...)`, and `subSet(...)` throw `IllegalArgumentException`.

## Key takeaways

- A `Set` never holds duplicates, and has no index.
- `HashSet` is fast (O(1) on average) with no order. `LinkedHashSet` keeps insertion order. `TreeSet` keeps sorted order (O(log n)).
- `HashSet` uses `hashCode()` to find the box and `equals()` to decide if two objects are the same.
- If `a.equals(b)` is `true`, then `a.hashCode()` must equal `b.hashCode()`. Override both for your own classes.
- `addAll()`, `retainAll()`, `removeAll()`, and `containsAll()` give union, intersection, difference, and subset.
- `TreeSet` decides duplicates with `compareTo()` / `compare()`, and does not allow `null` with natural ordering.
- `SortedSet` adds `first`, `last`, `headSet`, `tailSet`, and `subSet`. `NavigableSet` adds `lower`, `floor`, `ceiling`, `higher`, `pollFirst`, and `pollLast`.

## Files in this section

- **`HashSetBasicsDemo.java`**: `add`, `remove`, `contains`, `null`, and the no-duplicates rule.
- **`SetIterationDemo.java`**: for-each, `Iterator.remove()`, and `removeIf()`.
- **`HashSetCollisionDemo.java`**: two different Strings with the same hash code, and how `equals()` keeps both.
- **`HashSetCustomObjectsDemo.java`**: why your own class needs `equals()` and `hashCode()`.
- **`SetOperationsDemo.java`**: union, intersection, difference, and subset check.
- **`LinkedHashSetDemo.java`**: insertion order with `LinkedHashSet`.
- **`TreeSetBasicsDemo.java`**: sorted order, a `Comparator`, and what counts as a duplicate.
- **`SortedSetMethodsDemo.java`**: `first`, `last`, `headSet`, `tailSet`, `subSet`, and views.
- **`NavigableSetMethodsDemo.java`**: `lower`, `floor`, `ceiling`, `higher`, `pollFirst`, `pollLast`, and `descendingSet`.
