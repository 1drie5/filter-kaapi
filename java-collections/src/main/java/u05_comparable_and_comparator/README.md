# 05 - Comparable and Comparator

Java can sort numbers and Strings by itself. For your own class, like `Student`, it does not know which object comes first. `Comparable` and `Comparator` are the two ways to tell it.

Both answer the same question: **"Which of these two objects comes first?"**

## 1. Comparable Interface

- Defines the **natural (default) ordering** of a class.
- Has one method: `int compareTo(T other)`.
- Is implemented by the class whose objects need to be compared, so the order is written **inside** the class.
- It is in the package `java.lang`.

```java
public class Student implements Comparable<Student> {
    // fields, constructor, getters ...

    @Override
    public int compareTo(Student other) {
        return name.compareTo(other.name);   // natural order: A to Z by name
    }
}
```

`String` and the primitive wrapper classes (such as `Integer` and `Double`) already implement `Comparable`. That is why `Collections.sort(listOfStrings)` just works.

### `compareTo()`

`a.compareTo(b)` returns a number. Only its **sign** matters:

| Result   | Meaning                                   |
| -------- | ----------------------------------------- |
| negative | `a` comes **before** `b`                  |
| zero     | they are in the **same position** (a tie) |
| positive | `a` comes **after** `b`                   |

For example, `"Grace".compareTo("Iddu")` returns `-2` here, but only "negative" is guaranteed. Do not depend on the exact number.

To compare `int` or `double` values, use `Integer.compare(x, y)` or `Double.compare(x, y)`. Do not write `x - y`: for `int`, subtraction can overflow and give the wrong sign.

See `ComparableDemo.java`.

## 2. Comparator Interface

- Defines a **custom (alternative) ordering**.
- Its one method to implement is `int compare(T a, T b)`. It uses the same negative / zero / positive rule.
- Is written **outside** the class being compared, so you can have many comparators for one class, and you can use one even when you cannot change the class.
- It is in the package `java.util`.
- It can be written as a **lambda expression**, because it has only one method to implement.

```java
Comparator<Student> byMarks = (a, b) -> Integer.compare(a.getMarks(), b.getMarks());
students.sort(byMarks);
```

Useful helpers:

| Method                       | What it does                        |
| ---------------------------- | ----------------------------------- |
| `Comparator.comparingInt(f)` | compare by an `int` from the object |
| `reversed()`                 | flip the order                      |
| `thenComparing(f)`           | break a tie with a second rule      |

See `ComparatorDemo.java`.

## 3. Learning Order

**Comparable → `compareTo()` → Comparator → `compare()` → Custom Sorting Examples**

Sections 1 and 2 covered the first four steps. Section 4 has the examples.

### How Java decides which method to call

When Java needs to compare two objects (to sort a list, or inside a `TreeSet` or `PriorityQueue`), it checks in this order:

1. **A `Comparator` is supplied** → Java uses `Comparator.compare(a, b)`.
2. **No `Comparator` is supplied** → Java uses the natural ordering: `Comparable.compareTo()`.
3. **Neither is available** → a `ClassCastException` can occur, because the objects cannot be cast to `Comparable`.

If both exist, the supplied `Comparator` wins.

| Natural ordering (no `Comparator`)          | Custom ordering (with a `Comparator`) |
| ------------------------------------------- | ------------------------------------- |
| `list.sort(null)`, `Collections.sort(list)` | `list.sort(comparator)`               |
| `Arrays.sort(array)` (array of objects)     | `Arrays.sort(array, comparator)`      |
| `new TreeSet<>()`                           | `new TreeSet<>(comparator)`           |
| `new PriorityQueue<>()`                     | `new PriorityQueue<>(comparator)`     |

### A small example

`WhichMethodDemo.java`: `Student` is `Comparable` by name.

```java
List<Student> students = new ArrayList<>(List.of(
        new Student("Rabia", 90), new Student("Grace", 95), new Student("Iddu", 85)));

students.sort(null);   // no Comparator: uses Student.compareTo() (by name)
System.out.println("No Comparator:   " + students);

students.sort((a, b) -> Integer.compare(a.getMarks(), b.getMarks()));   // Comparator: uses compare()
System.out.println("With Comparator: " + students);

List<Object> plain = new ArrayList<>(List.of(new Object(), new Object()));
try {
    plain.sort(null);   // Object is not Comparable, and there is no Comparator
} catch (ClassCastException e) {
    System.out.println("Neither:         ClassCastException");
}
```

Output:

```
No Comparator:   [Grace(95), Iddu(85), Rabia(90)]
With Comparator: [Iddu(85), Rabia(90), Grace(95)]
Neither:         ClassCastException
```

- Line 1: no `Comparator`, so `compareTo()` sorted by name.
- Line 2: `Student` is still `Comparable` by name, but the `Comparator` was supplied, so `compare()` sorted by marks.
- Line 3: `Object` is not `Comparable` and no `Comparator` was given, so Java cannot compare.

### Natural ordering vs custom ordering

|                            | Natural ordering         | Custom ordering         |
| -------------------------- | ------------------------ | ----------------------- |
| Defined by                 | `Comparable`             | `Comparator`            |
| Method                     | `compareTo(T other)`     | `compare(T a, T b)`     |
| Where it lives             | **inside** the class     | **outside** the class   |
| How many per class         | one                      | as many as you want     |
| Must the class be changed? | yes                      | no                      |
| Used when                  | no `Comparator` is given | a `Comparator` is given |

**Both interfaces define an ordering contract.** `Comparable` defines the class's natural ordering. `Comparator` defines an ordering for one particular use. Neither is "more of an ordering" than the other. The difference is only **where the rule lives** and **whether Java uses it by default**.

For either ordering to work correctly, its comparison rule must be consistent:

- Reversing the two arguments must reverse the comparison result's sign.
- The ordering must be transitive: if A comes before B and B comes before C, A must come before C.
- If two objects compare as `0`, they must compare the same way against every third object.

## 4. Practical Examples

### Example 1: Sort numbers by their last digit

`LastDigitDemo.java`

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LastDigitDemo {

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(23, 41, 15, 38, 12));

        Collections.sort(numbers);   // natural ordering: by value
        System.out.println("By value:      " + numbers);

        numbers.sort((a, b) -> Integer.compare(a % 10, b % 10));   // custom ordering: by last digit
        System.out.println("By last digit: " + numbers);
    }
}
```

Output:

```
By value:      [12, 15, 23, 38, 41]
By last digit: [41, 12, 23, 15, 38]
```

- `a % 10` gives the last digit of a non-negative number.
- The last digits are `41 → 1`, `12 → 2`, `23 → 3`, `15 → 5`, `38 → 8`.
- If two numbers have the same last digit, the sort keeps their original order (the sort is stable).

### Example 2: Sort strings by their length

`StringLengthDemo.java`

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StringLengthDemo {

    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("pineapple", "banana", "kiwi", "pomegranate", "apple", "fig"));

        Collections.sort(words);   // natural ordering: alphabetical
        System.out.println("Alphabetical: " + words);

        words.sort((a, b) -> Integer.compare(a.length(), b.length()));   // custom ordering: by length
        System.out.println("By length:    " + words);
    }
}
```

Output:

```
Alphabetical: [apple, banana, fig, kiwi, pineapple, pomegranate]
By length:    [fig, kiwi, apple, banana, pineapple, pomegranate]
```

- `String` is `Comparable`, so its natural ordering is alphabetical.
- The `Comparator` replaces that with length: `fig` (3), `kiwi` (4), `apple` (5), `banana` (6), `pineapple` (9), `pomegranate` (11).

### Example 3: Rank students by average marks

Each student has Maths, Physics, and Chemistry marks. The average is `(maths + physics + chemistry) / 3.0`. The students are ranked with a `PriorityQueue` and a custom `Comparator`, so the first three lines of the ranking are the top 3.

`StudentMarks.java`

```java
public class StudentMarks {

    private final String name;
    private final int maths;
    private final int physics;
    private final int chemistry;

    public StudentMarks(String name, int maths, int physics, int chemistry) {
        this.name = name;
        this.maths = maths;
        this.physics = physics;
        this.chemistry = chemistry;
    }

    public String getName() {
        return name;
    }

    public double average() {
        return (maths + physics + chemistry) / 3.0;
    }

    @Override
    public String toString() {
        return name + " | Maths=" + maths
                + ", Physics=" + physics
                + ", Chemistry=" + chemistry
                + ", Average=" + String.format("%.2f", average());
    }
}
```

`RankingDemo.java`

```java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class RankingDemo {

    public static void main(String[] args) {

        // Store students in a List
        List<StudentMarks> stMarks = new ArrayList<>();

        stMarks.add(new StudentMarks("Ahamed", 94, 95, 93)); // 94.00
        stMarks.add(new StudentMarks("Grace", 70, 80, 90));  // 80.00
        stMarks.add(new StudentMarks("Rabia", 100, 95, 85)); // 93.33
        stMarks.add(new StudentMarks("Jenifer", 55, 60, 65));// 60.00
        stMarks.add(new StudentMarks("Rapunzel", 90, 90, 90));   // 90.00

        // Custom Comparator: highest average first
        Comparator<StudentMarks> byAverage =
                (s1, s2) -> Double.compare(s2.average(), s1.average());

        // Create a PriorityQueue using our Comparator
        PriorityQueue<StudentMarks> queue = new PriorityQueue<>(byAverage);

        // Add all students to the PriorityQueue
        queue.addAll(stMarks);

        // Extract students in ranking order
        List<StudentMarks> rankedStudents = new ArrayList<>();

        while (!queue.isEmpty()) {
            rankedStudents.add(queue.poll());
        }

        // Display the ranking
        System.out.println("Students ranked by average:");

        for (int i = 0; i < rankedStudents.size(); i++) {
            System.out.println((i + 1) + ". " + rankedStudents.get(i));
        }
    }
}
```

Output:

```
Students ranked by average:
1. Ahamed | Maths=94, Physics=95, Chemistry=93, Average=94.00
2. Rabia | Maths=100, Physics=95, Chemistry=85, Average=93.33
3. Rapunzel | Maths=90, Physics=90, Chemistry=90, Average=90.00
4. Grace | Maths=70, Physics=80, Chemistry=90, Average=80.00
5. Jenifer | Maths=55, Physics=60, Chemistry=65, Average=60.00
```

- `StudentMarks` is not `Comparable`, so the `PriorityQueue` needs a `Comparator`. Without one, the `PriorityQueue` throws `ClassCastException` when it tries to compare `StudentMarks` objects.
- A `PriorityQueue` keeps the element that comes **first** by the comparator at its head. Our comparator puts the highest average first.
- `Double.compare(s2.average(), s1.average())` has `s2` and `s1` swapped. That reverses the usual low-to-high order.
- `poll()` removes and returns the head. Calling it until the queue is empty gives the students in ranking order. (Printing the queue itself would not show sorted order, so we use `poll()`.)
- If two students had the same average, which one comes first would not be specified.

## Key takeaways

- `Comparable` is the natural ordering, written inside the class: `compareTo(other)`.
- `Comparator` is a custom ordering, written outside the class: `compare(a, b)`.
- Both return a negative number, zero, or a positive number.
- If a `Comparator` is supplied, Java uses `compare()`. If not, Java uses `compareTo()`. If neither exists, a `ClassCastException` can occur.
- Use `Integer.compare` or `Double.compare`, not subtraction.

## Files in this section

- **`Student.java`**: a class with a natural order (by name) using `Comparable`.
- **`ComparableDemo.java`**: `compareTo()` and sorting by natural order.
- **`ComparatorDemo.java`**: `compare()` and custom orders: by marks, reversed, with a tie-breaker, and in a `TreeSet`.
- **`WhichMethodDemo.java`**: whether Java calls `compare()`, `compareTo()`, or throws `ClassCastException`.
- **`LastDigitDemo.java`**: Example 1, sort numbers by last digit.
- **`StringLengthDemo.java`**: Example 2, sort strings by length.
- **`StudentMarks.java`**: a student with Maths, Physics, and Chemistry marks and an average.
- **`RankingDemo.java`**: Example 3, rank students by average using a `PriorityQueue`.
