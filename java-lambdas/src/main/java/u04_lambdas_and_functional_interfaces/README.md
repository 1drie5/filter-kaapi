# 04 - Lambdas and Functional Interfaces

This is the unit the whole repo has been building towards. In unit 03 each filter rule was an anonymous inner class. Here the same rules are written as **lambda expressions**, which keep only the parts that carry information: the input and the rule. The output is the same as before.

The unit also explains the idea that makes lambdas possible, the **functional interface**, and shows a lambda used with a built-in interface, `Comparator`.

## Examples

| File                        | Main ideas                                                                                             |
| --------------------------- | ------------------------------------------------------------------------------------------------------ |
| `LambdaIntroDemo.java`      | The two hotel filters from unit 03 rewritten as lambdas, plus the rules for functional interfaces      |
| `ComparatorLambdaDemo.java` | `Collections.sort` with a lambda `Comparator`, and `Runnable` as another built-in functional interface |

There are no new interfaces or service classes here. `LambdaIntroDemo` reuses `HotelService` from unit 02, and its lambdas become `FilteringCondition` objects without ever naming the interface.

Run from the project root, or run a demo directly from your IDE:

```bash
javac -d out $(find src/main/java -name '*.java')
java -cp out u04_lambdas_and_functional_interfaces.LambdaIntroDemo
java -cp out u04_lambdas_and_functional_interfaces.ComparatorLambdaDemo
```

## Before you start

You should have read units 02 and 03. In particular, you should know:

- What an interface is, and how `HotelService.filterHotels(FilteringCondition)` uses a rule object
- How the anonymous inner class from unit 03 supplies the `test` method inline

## The big idea in one minute

Look at the anonymous class from unit 03 and ask what the compiler already knows:

- **The interface.** `filterHotels` takes a `FilteringCondition`, so you don't need to write `new FilteringCondition()`.
- **The method name.** `FilteringCondition` has only one abstract method, `test`, so you don't need to write `public boolean test`.

What is left is the input (`Hotel hotel`) and the rule. A lambda is exactly that: the input, an arrow, and the rule.

## Core concepts

### From anonymous class to lambda

**Unit 03: anonymous inner class**

```java
hotelService.filterHotels(new FilteringCondition() {
    @Override
    public boolean test(Hotel hotel) {
        return hotel.getPricePerNight() <= 2000;
    }
});
```

**Unit 04: lambda**

```java
hotelService.filterHotels((Hotel hotel) -> {
    return hotel.getPricePerNight() <= 2000;
});
```

The `return` line is unchanged. The class creation, the `@Override`, the method name and the modifiers are gone, because the compiler fills them in.

### The three parts of a lambda

```
(Hotel hotel)  ->  { return hotel.getPricePerNight() <= 2000; }
 parameters   arrow                  body
```

| Part       | Meaning                                                                                              |
| ---------- | ---------------------------------------------------------------------------------------------------- |
| Parameters | The input, in parentheses. Here: one `Hotel` called `hotel`                                          |
| `->`       | The arrow, read as "goes to" or "produces"                                                           |
| Body       | What to do with the input, in braces. Because `test` returns a `boolean`, the body must `return` one |

This is the full syntax. Unit 05 shows how much of it can be left out.

### What is a functional interface?

A lambda can only be used where Java expects a **functional interface**: an interface with exactly **one abstract method**. The method is sometimes called the SAM (single abstract method). `FilteringCondition` fits, because it has just `test`.

- **One abstract method.** The lambda becomes the body of that method. That is how the compiler knows what the lambda is for.
- **Default and static methods are allowed.** They have bodies, so they don't count.
- **Redeclared `public` methods from `java.lang.Object` don't count.** `Comparator` redeclares `equals(Object)`, but it still has one abstract method that matters, `compare`.
- **`@FunctionalInterface` is optional.** Put it above the interface and the compiler will refuse to compile it if a second abstract method sneaks in. `FilteringCondition` doesn't have it, and still works.
- **Two or more abstract methods break lambdas.** The compiler can't tell which method the lambda is supposed to implement, so the interface is no longer a functional interface.

### Where a lambda gets its type

A lambda has no type of its own. It takes the type from the place where it is used, called the **target type**.

```java
hotelService.filterHotels( (Hotel hotel) -> { ... } );
//                        ^ filterHotels expects a FilteringCondition, so the lambda becomes one
```

That is why the same lambda text can't be assigned to `Object`: `Object` isn't a functional interface, so there is nothing to turn the lambda into.

### The second rule, as a lambda

```java
hotelService.filterHotels((Hotel hotel) -> {
    return hotel.getHotelType() == HotelType.FIVE_STAR;
});
```

`HotelType` is imported by the demo because the rule is written there. `FilteringCondition` is not imported at all, because the demo never writes its name. The compiler works it out from the parameter type of `filterHotels`.

### Using a lambda with Comparator

`Comparator<T>` is a built-in functional interface. Its one abstract method is `int compare(T a, T b)`, and `Collections.sort` calls it to decide the order of two elements.

```java
List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));

Collections.sort(numbers, (Integer a, Integer b) -> {
    return b - a;
});
// [5, 4, 3, 2, 1]
```

How the return value is used:

| `compare(a, b)` returns | Meaning                 |
| ----------------------- | ----------------------- |
| Negative                | `a` goes before `b`     |
| Zero                    | They are equal in order |
| Positive                | `a` goes after `b`      |

Returning `b - a` is positive when `a` is smaller, so smaller numbers move later and the list is sorted in **descending** order.

Before lambdas you would write the same thing with an anonymous class, as in unit 03:

```java
Collections.sort(numbers, new Comparator<Integer>() {
    @Override
    public int compare(Integer a, Integer b) {
        return b - a;
    }
});
```

Two details from the demo's comments:

- **`new ArrayList<>(List.of(...))`.** `List.of(...)` creates an immutable list. Sorting it throws `UnsupportedOperationException`, so the demo copies it into an `ArrayList` first.
- **`b - a` can overflow.** For extreme values the subtraction wraps around and gives the wrong sign. For example, `Integer.MIN_VALUE - 1` becomes `2147483647`. `Integer.compare(b, a)` is safe, and unit 05 uses it.

### Runnable: a lambda with no parameters

The comment at the bottom of `ComparatorLambdaDemo` also lists `Runnable`, whose one abstract method is `void run()`. It takes nothing, so the lambda has empty parentheses:

```java
Runnable task = () -> System.out.println("hi");
task.run();
```

The demo's comment notes that it is used with `Thread` in the `java-multithreading` module.

### Under the hood: lambdas are not anonymous classes

Lambdas are explained here by comparison with anonymous inner classes, because that is the easiest way to understand them. But the compiler does not turn a lambda into an anonymous class. In unit 03 you saw `AnonymousInnerClassDemo$1.class` and `$2.class`.

Compile the project and look inside the `u04_lambdas_and_functional_interfaces` folder of your output directory (`out` in the commands above). The compiled output for this unit is just the two demo classes:

```
LambdaIntroDemo.class
ComparatorLambdaDemo.class
```

The other folders in `out` belong to the other units.

Unlike anonymous inner classes, the lambdas do not produce separate `$n.class` files. The body of each lambda is compiled into a private method inside the enclosing class. For example, `javap -p` on `LambdaIntroDemo.class` lists two generated methods named `lambda$main$0` and `lambda$main$1`. At runtime, `invokedynamic` links each lambda expression to its method and creates the lambda object.

Because a lambda body is a method of the enclosing class, not a new class, `this` and variable names behave differently in lambdas. Unit 05 covers that.

### Unit 03 compared with unit 04

|                              | Unit 03                                             | Unit 04                    |
| ---------------------------- | --------------------------------------------------- | -------------------------- |
| How the rule is written      | Anonymous inner class                               | Lambda expression          |
| Names you must write         | `FilteringCondition`, `test`, `public`, `@Override` | None of them               |
| Compiler output for the rule | One `$n.class` file each                            | No extra class file        |
| Works with                   | Interfaces and non-final classes                    | Only functional interfaces |
| Output of the demo           | The same                                            | The same                   |

### Why this still isn't the shortest

The lambdas in this unit are written in full: the parameter has its type, the body has braces, and there is a `return` and a `;`. Most of that can be dropped. Unit 05 simplifies the syntax step by step, then looks at `this` and at variables captured from the surrounding method.

## Expected output

`LambdaIntroDemo`:

```
Hotels priced <= 2000:
Hotel [pricePerNight=2000, rating=2, hotelType=THREE_STAR]
Hotel [pricePerNight=1000, rating=1, hotelType=THREE_STAR]

5-star hotels:
Hotel [pricePerNight=20000, rating=5, hotelType=FIVE_STAR]
```

`ComparatorLambdaDemo`:

```
Before sorting: [1, 2, 3, 4, 5]
After sorting (descending): [5, 4, 3, 2, 1]
```

## Common mistakes

| Mistake                                                                        | Compiler error                                                                                                 | Fix                                                                                    |
| ------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------- |
| Used a lambda where the interface has two abstract methods                     | `incompatible types: ... is not a functional interface`, with `multiple non-overriding abstract methods found` | Keep exactly one abstract method                                                       |
| Put `@FunctionalInterface` on an interface with two abstract methods           | `Unexpected @FunctionalInterface annotation`                                                                   | Remove the extra method, or remove the annotation                                      |
| Assigned a lambda to `Object`                                                  | `incompatible types: Object is not a functional interface`                                                     | Use a functional interface type, such as `FilteringCondition` or `Comparator<Integer>` |
| Used braces but left out `return`                                              | `not a statement`                                                                                              | Write `return ...;` inside the braces                                                  |
| Wrote the wrong parameter type, such as `(String h) -> ...` for `filterHotels` | `incompatible parameter types in lambda expression`                                                            | Use `Hotel`, the type `test` takes                                                     |
| Left out the arrow: `(Hotel h) { ... }`                                        | `-> expected`                                                                                                  | Write `(Hotel h) -> { ... }`                                                           |

## Notes when reading the examples

- The demo's comments call the lambda form used here the "full syntax before u05 shortcuts".
- The lecture compares lambdas to anonymous inner classes only to build intuition. As the comment in the demo says, Java does not compile lambdas into anonymous classes.
- `FilteringCondition` is still unchanged from unit 02. It has no `@FunctionalInterface` annotation, and lambdas work with it anyway.
- Unit 06 introduces `Predicate<T>`, the built-in interface with the same shape as `FilteringCondition`, and then you won't need to write your own.
- The Java files declare `package u04_lambdas_and_functional_interfaces;`. Keep them in a matching `u04_lambdas_and_functional_interfaces` package directory under the project's Java source root (`src/main/java`). `Hotel` and `HotelType` come from `u00_model`, and `HotelService` from `u02_passing_functions_without_lambdas`.

## Glossary

| Term                   | Meaning                                                                                         |
| ---------------------- | ----------------------------------------------------------------------------------------------- |
| Lambda expression      | A short, nameless function written as `(parameters) -> body`                                    |
| Functional interface   | An interface with exactly one abstract method                                                   |
| SAM                    | Single abstract method, the one method a lambda implements                                      |
| `@FunctionalInterface` | An optional annotation that makes the compiler check there is only one abstract method          |
| Target type            | The functional interface that the context expects, which decides what a lambda turns into       |
| `Comparator<T>`        | A built-in functional interface whose `compare(a, b)` decides the order of two items            |
| `Runnable`             | A built-in functional interface whose `run()` takes nothing and returns nothing                 |
| `invokedynamic`        | A JVM bytecode instruction for dynamic linking, used at runtime to link and instantiate lambdas |

## Suggested study order

1. Compare `AnonymousInnerClassDemo.java` (unit 03) with `LambdaIntroDemo.java` and find what disappeared
2. Read the comment at the bottom of `LambdaIntroDemo.java` on functional interfaces
3. Run `LambdaIntroDemo` and confirm the output matches unit 03
4. `ComparatorLambdaDemo.java`: read how `b - a` gives a descending order, then run it
5. Continue with unit 05
