# 04 - Queue

## What is a `Queue`?

`Queue<E>` is an interface in `java.util`. It holds elements **waiting to be processed**.

Most queues work **first in, first out (FIFO)**: the element that has waited the longest is processed first, like people standing in a line. (`PriorityQueue` is an exception, see below.)

```
Insert at the TAIL  ->  [ A, B, C ]  ->  Remove from the HEAD
```

- The **head** is the element that will be removed next.
- The **tail** is where new elements are inserted.

`Queue` extends `Collection`, so it also has the normal collection methods such as `size()`, `isEmpty()`, and `clear()`.

Classes that implement `Queue` include `LinkedList`, `ArrayDeque`, and `PriorityQueue`.

## Queue methods

Each of the three core `Queue` operations comes in **two versions**. They behave differently when the operation cannot be done.

| Operation          | Throws an exception | Returns a special value |
| ------------------ | ------------------- | ----------------------- |
| Insert at the tail | `add(e)`            | `offer(e)`              |
| Remove the head    | `remove()`          | `poll()`                |
| Look at the head   | `element()`         | `peek()`                |

When can an operation fail?

- **Insert** fails when the queue is full. This only happens if the queue has a size limit. `add(e)` throws `IllegalStateException`. `offer(e)` returns `false`. The queues in this chapter have no size limit, so insert does not fail here.
- **Remove and look** fail when the queue is **empty**. `remove()` and `element()` throw `NoSuchElementException`. `poll()` and `peek()` return `null`.

`peek()` and `element()` only look at the head. `poll()` and `remove()` also remove it.

### What `QueueDemo.java` does

It uses a `LinkedList` as a `Queue`. The variable type is `Queue`, so only queue methods are available.

| Step                 | Code                                              | Result                      |
| -------------------- | ------------------------------------------------- | --------------------------- |
| Insert three names   | `add("Iddu")`, `offer("Grace")`, `offer("Rabia")` | `[Iddu, Grace, Rabia]`      |
| Look at the head     | `peek()` and `element()`                          | `Iddu` (nothing is removed) |
| Remove from the head | `poll()` then `remove()`                          | `Iddu`, then `Grace`        |
| After that           | `size()`, `isEmpty()`                             | `[Rabia]`, `1`, `false`     |
| Empty queue          | `poll()` and `peek()`                             | `null`                      |
| Empty queue          | `remove()`                                        | `NoSuchElementException`    |

Iddu was inserted first and removed first. That is FIFO.

## What is a `Deque`?

`Deque` is short for **double-ended queue**. It is usually pronounced "deck". The name is `Deque`, not `Dequeue`.

- `Deque` extends `Queue`.
- You can add, look at, and remove at **both ends**: the first (head) and the last (tail).
- It can work as a FIFO queue **or** as a LIFO stack (last in, first out).

```
addFirst(...)  --> [ first ... last ] <--  addLast(...)
removeFirst()  <-- [ first ... last ] -->  removeLast()
```

A `Deque` also has two versions of each operation:

| Operation     | Throws an exception | Returns a special value |
| ------------- | ------------------- | ----------------------- |
| Add first     | `addFirst(e)`       | `offerFirst(e)`         |
| Add last      | `addLast(e)`        | `offerLast(e)`          |
| Remove first  | `removeFirst()`     | `pollFirst()`           |
| Remove last   | `removeLast()`      | `pollLast()`            |
| Look at first | `getFirst()`        | `peekFirst()`           |
| Look at last  | `getLast()`         | `peekLast()`            |

### Queue and stack methods are shortcuts

The queue and stack methods on a `Deque` are other names for the methods above.

| Method      | Same as         | Used as |
| ----------- | --------------- | ------- |
| `add(e)`    | `addLast(e)`    | Queue   |
| `offer(e)`  | `offerLast(e)`  | Queue   |
| `remove()`  | `removeFirst()` | Queue   |
| `poll()`    | `pollFirst()`   | Queue   |
| `element()` | `getFirst()`    | Queue   |
| `peek()`    | `peekFirst()`   | Queue   |
| `push(e)`   | `addFirst(e)`   | Stack   |
| `pop()`     | `removeFirst()` | Stack   |

A stack works at the **front**. `push` adds at the front and `pop` removes from the front, so the newest element is always on top.

### What `DequeDemo.java` does

It uses an `ArrayDeque` as a `Deque` and adds at both ends:

| Call                             | Deque after the call |
| -------------------------------- | -------------------- |
| `addLast("B")`                   | `[B]`                |
| `addFirst("A")`                  | `[A, B]`             |
| `offerLast("C")`                 | `[A, B, C]`          |
| `offerFirst("Z")`                | `[Z, A, B, C]`       |
| `push("Y")` (same as `addFirst`) | `[Y, Z, A, B, C]`    |
| `addLast("D")`                   | `[Y, Z, A, B, C, D]` |

Looking at the ends does not remove anything: `peekFirst()` and `getFirst()` return `Y`, and `peekLast()` and `getLast()` return `D`.

Then it removes from both ends:

| Call                            | Returns |
| ------------------------------- | ------- |
| `pollFirst()`                   | `Y`     |
| `pollLast()`                    | `D`     |
| `pop()` (same as `removeFirst`) | `Z`     |
| `removeFirst()`                 | `A`     |
| `removeLast()`                  | `C`     |

Only `[B]` is left.

## `ArrayDeque`

`ArrayDeque` is a `Deque` stored in a **resizable array**.

- Adding and removing at both ends is fast (**amortized O(1)**).
- It does **not** allow `null`. `poll()` and `peek()` return `null` to mean "empty", so a stored `null` would be confusing. Adding `null` throws `NullPointerException`.
- It is not a `List`, so there is no `get(i)`.
- The Javadoc says it is likely to be faster than `LinkedList` as a queue and faster than `Stack` as a stack. This is a general tendency, not something these demos measure. It is why `ArrayDeque` is the usual choice.

Use the variable type that matches how you use it:

```java
Queue<String> line = new ArrayDeque<>();    // used as a queue
Deque<String> stack = new ArrayDeque<>();   // used as a stack
```

### What `ArrayDequeDemo.java` does

**As a queue (FIFO):** `offer` adds at the tail and `poll` removes from the head.

- After offering `Iddu`, `Grace`, `Rabia`, the queue is `[Iddu, Grace, Rabia]`.
- `poll()` returns `Iddu`: first in, first out.

**As a stack (LIFO):** `push` and `pop` both work at the head.

- After pushing `page 1`, `page 2`, `page 3`, the stack prints as `[page 3, page 2, page 1]`.
- `pop()` returns `page 3`: last in, first out.
- `peek()` then returns `page 2`. It looks at the top without removing it.

**The `null` rule:** `stack.push(null)` throws `NullPointerException`.

## `PriorityQueue`

A `PriorityQueue` is **not** first in, first out. The head is always the element with the **highest priority**, no matter when it was added.

- By default, the **smallest** value has the highest priority. For `Integer`, this is the natural (ascending) order.
- For **biggest first**, pass `Collections.reverseOrder()`. You can also pass your own `Comparator`.
- It is stored as a binary heap. `offer` and `poll` are **O(log n)**. `peek` is **O(1)**.
- It does not allow `null`.
- Elements must be comparable, or you must give a `Comparator`. Otherwise Java throws `ClassCastException`.
- If two elements have the same priority, which one comes first is not specified.

### Printing is not sorted

A heap only guarantees that the head is the smallest element. The other elements are arranged loosely. So printing or iterating over a `PriorityQueue` does **not** guarantee sorted order. Repeated `poll()` calls return the elements in priority order.

### What `PriorityQueueDemo.java` does

The demo offers `5, 1, 8, 3` into a `PriorityQueue<Integer>`:

| Step                         | Result                                                             |
| ---------------------------- | ------------------------------------------------------------------ |
| `peek()`                     | `1`, the smallest value is at the head                             |
| Printing the queue           | Iteration order is unspecified; it is not guaranteed to be sorted. |
| Calling `poll()` until empty | `1 3 5 8`, in priority order                                       |

Then it creates `new PriorityQueue<>(Collections.reverseOrder())` and offers `5, 1, 8`. `peek()` returns `8`, because the biggest value now has the highest priority.

## Which one should I use?

| Need                                                     | Use                                     |
| -------------------------------------------------------- | --------------------------------------- |
| A normal FIFO queue                                      | `ArrayDeque`                            |
| A stack (last in, first out)                             | `ArrayDeque`, not the old `Stack` class |
| Add and remove at both ends                              | `ArrayDeque`                            |
| Always process the most important element first          | `PriorityQueue`                         |
| A queue that is also a `List`, or that must allow `null` | `LinkedList` (rarely needed)            |

`LinkedList` implements both `List` and `Deque`, so it can be used as a queue, and the demo uses it that way. It allows `null`, but putting `null` in a queue is a bad idea, because `poll()` and `peek()` return `null` for "empty".

## Common mistakes

1. **Writing `Dequeue`.** The interface is called `Deque`.
2. **Calling `remove()`, `element()`, `pop()`, or `getFirst()` on an empty queue.** They throw `NoSuchElementException`. Use `poll()` or `peek()` and check for `null` when the queue may be empty.
3. **Adding `null` to an `ArrayDeque` or a `PriorityQueue`.** This throws `NullPointerException`.
4. **Expecting a `PriorityQueue` to print in sorted order.** Printing and iterating do not guarantee it. Repeated `poll()` gives priority order.
5. **Forgetting that a stack works at the front.** `push` adds at the front, so the newest element prints first.
6. **Using the old `Stack` class.** Use `ArrayDeque` instead.
7. **Treating `PriorityQueue` as FIFO.** It returns the highest-priority element first, not the oldest.

## Key takeaways

- A `Queue` holds elements waiting to be processed. Most queues are first in, first out: insert at the tail, remove from the head.
- Each of the three core `Queue` operations has a version that throws and a version that returns a special value: `add` / `offer`, `remove` / `poll`, `element` / `peek`.
- A `Deque` is a double-ended queue. It can work as a queue or as a stack.
- `ArrayDeque` is the usual choice for a queue or a stack. It does not allow `null`.
- `PriorityQueue` always gives you the highest-priority element first, not the oldest. Printing it does not guarantee sorted order.

## Files in this section

- **`QueueDemo.java`**: the six `Queue` methods on a `LinkedList`, and what happens on an empty queue.
- **`DequeDemo.java`**: adding, looking at, and removing at both ends of a `Deque`, including `push` and `pop`.
- **`ArrayDequeDemo.java`**: `ArrayDeque` used as a queue and as a stack, and the `null` rule.
- **`PriorityQueueDemo.java`**: smallest-first order, why printing is not sorted, and biggest-first.
