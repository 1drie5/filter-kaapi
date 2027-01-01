# 06 - Built-in Functional Interfaces

In units 02 to 05 every hotel filter depended on our own `FilteringCondition` interface. Java already provides standard functional interfaces in `java.util.function`, so you rarely need to define custom ones for common shapes.

This unit replaces `FilteringCondition` with `Predicate<T>`, introduces the four core functional interface families (`Predicate`, `Consumer`, `Supplier`, `Function`) along with their two-argument and operator variants, and shows primitive specializations that avoid autoboxing.

## Examples

| File                                     | Main ideas                                                                                                                                    |
| ---------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `HotelServiceWithPredicate.java`         | Replaces `FilteringCondition` with `Predicate<Hotel>` in `filterHotels` (helper class, no `main`)                                             |
| `PredicateDemo.java`                     | `Predicate<T>`, chaining with `and`, `or`, `negate`, and two-input `BiPredicate<T, U>`                                                        |
| `ConsumerDemo.java`                      | `Consumer<T>`, `Iterable.forEach`, chaining with `andThen`, and `BiConsumer<T, U>`                                                            |
| `SupplierDemo.java`                      | `Supplier<T>` for value generation, object factories, and lazy evaluation                                                                     |
| `FunctionDemo.java`                      | `Function<T, R>`, `andThen` vs. `compose`, `Function.identity()`, `BiFunction`, and operators                                                 |
| `PrimitiveFunctionalInterfacesDemo.java` | `int` specializations (`IntPredicate`, `IntConsumer`, `IntSupplier`, `IntFunction`, `ToIntFunction`, `IntUnaryOperator`, `IntBinaryOperator`) |

`HotelServiceWithPredicate` has no `main` method and is used by `PredicateDemo`. All six files reuse `Hotel` and `HotelType` from unit 00 where needed; nothing is imported from unit 02.

Run from the project root, or run any of the five demos directly from your IDE:

```bash
javac -d out $(find src/main/java -name '*.java')
java -cp out u06_builtin_functional_interfaces.PredicateDemo
java -cp out u06_builtin_functional_interfaces.ConsumerDemo
java -cp out u06_builtin_functional_interfaces.SupplierDemo
java -cp out u06_builtin_functional_interfaces.FunctionDemo
java -cp out u06_builtin_functional_interfaces.PrimitiveFunctionalInterfacesDemo
```

## Before you start

You should have read units 04 and 05. In particular, you should know:

- What a functional interface is (single abstract method) and how target typing works
- Short lambda syntax across zero-, one- and two-parameter forms
- Basic Java generics (`List<Hotel>`, `Comparator<Integer>`)

## The big idea in one minute

Most lambdas fit one of four standard shapes in `java.util.function`:

| Interface        | Abstract method   | Input -> Output | Typical use                              |
| ---------------- | ----------------- | --------------- | ---------------------------------------- |
| `Predicate<T>`   | `boolean test(T)` | `T -> boolean`  | Filtering and boolean checks             |
| `Consumer<T>`    | `void accept(T)`  | `T -> void`     | Side effects (printing, logging, saving) |
| `Supplier<T>`    | `T get()`         | `() -> T`       | Factories, generators, lazy evaluation   |
| `Function<T, R>` | `R apply(T)`      | `T -> R`        | Transforming or extracting a value       |

`Predicate`, `Consumer` and `Function` also have two-argument variants (`BiPredicate`, `BiConsumer`, `BiFunction`). Primitive variants (`IntPredicate`, `ToIntFunction`, etc.) operate directly on `int`, `long` or `double`.

## Core concepts

### Replacing `FilteringCondition` with `Predicate<T>`

`FilteringCondition.test(Hotel)` took one `Hotel` and returned `boolean`. `Predicate<T>` has the exact same shape for any type `T`, so `HotelServiceWithPredicate` uses `Predicate<Hotel>` directly:

```java
public List<Hotel> filterHotels(Predicate<Hotel> filterCondition) {
    List<Hotel> filteredHotels = new ArrayList<>();

    for (Hotel hotel : hotels) {
        if (filterCondition.test(hotel)) {
            filteredHotels.add(hotel);
        }
    }

    return filteredHotels;
}
```

**Why a separate class instead of overloading unit 02's `HotelService`?** Both `FilteringCondition` and `Predicate<Hotel>` match the lambda shape `(Hotel) -> boolean`. Overloading `filterHotels(FilteringCondition)` and `filterHotels(Predicate<Hotel>)` in the same class makes `hotelService.filterHotels(h -> ...)` fail to compile as ambiguous.

### `Predicate<T>` and `BiPredicate<T, U>`

Using `Predicate<T>` gives you built-in composition methods (`and`, `or`, `negate`) for free:

```java
Predicate<Hotel> isUpTo2000 = hotel -> hotel.getPricePerNight() <= 2000;
Predicate<Hotel> isUpTo5000 = hotel -> hotel.getPricePerNight() <= 5000;
Predicate<Hotel> isFiveStar = hotel -> hotel.getHotelType() == HotelType.FIVE_STAR;
Predicate<Hotel> isFourOrFiveStar = hotel ->
        hotel.getHotelType() == HotelType.FOUR_STAR || hotel.getHotelType() == HotelType.FIVE_STAR;

List<Hotel> affordableHighEnd = hotelService.filterHotels(isUpTo5000.and(isFourOrFiveStar));
List<Hotel> budgetOrLuxury = hotelService.filterHotels(isUpTo2000.or(isFiveStar));
List<Hotel> nonFiveStar = hotelService.filterHotels(isFiveStar.negate());
```

- `and` and `or` short-circuit just like `&&` and `||`: if the left predicate already determines the result, the right predicate is not evaluated.
- Static helpers on `Predicate` include `Predicate.isEqual(targetRef)` and, since Java 11, `Predicate.not(predicate)`.
- `BiPredicate<T, U>` evaluates a boolean condition on two inputs via `boolean test(T t, U u)`:

```java
BiPredicate<Hotel, Integer> isWithinBudget = (hotel, budget) -> hotel.getPricePerNight() <= budget;
isWithinBudget.test(sampleHotel, 6000); // true
isWithinBudget.test(sampleHotel, 4000); // false
```

### `Consumer<T>` and `BiConsumer<T, U>`

`Consumer<T>` takes one input, performs an action, and returns `void`:

```java
Consumer<Integer> printNumber = n -> System.out.println("Number: " + n);
printNumber.accept(42);

List<Integer> numbers = List.of(1, 2, 3, 4, 5);
numbers.forEach(n -> System.out.print(n + " "));
```

Chaining with `andThen(after)` runs the first consumer and then the second on the **same** input (unless the first throws an exception):

```java
Consumer<String> printUpper = s -> System.out.print(s.toUpperCase());
Consumer<String> printLength = s -> System.out.println(" (length = " + s.length() + ")");
Consumer<String> combined = printUpper.andThen(printLength);

combined.accept("java"); // JAVA (length = 4)
```

`BiConsumer<T, U>` accepts two inputs via `void accept(T t, U u)` and is commonly used with `Map.forEach`.

### `Supplier<T>`

`Supplier<T>` takes no arguments and produces a value whenever `get()` is called:

```java
Supplier<Double> randomValue = () -> Math.random();
Supplier<Hotel> defaultHotelSupplier = () -> new Hotel(1500, 3, HotelType.THREE_STAR);
```

Because nothing runs until `get()` is called, `Supplier<T>` enables **lazy evaluation**:

```java
private static void logIfEnabled(boolean enabled, Supplier<String> messageSupplier) {
    if (enabled) {
        System.out.println("[LOG] " + messageSupplier.get());
    }
}
```

When `enabled` is `false`, the lambda body never executes, avoiding wasted work (the same pattern used by `Optional.orElseGet` and lazy logging APIs).

### `Function<T, R>`, `BiFunction<T, U, R>`, and Operators

`Function<T, R>` maps an input of type `T` to a result of type `R` via `R apply(T t)`:

```java
Function<String, Integer> stringLength = s -> s.length();
Function<Hotel, Integer> getPrice = hotel -> hotel.getPricePerNight();
```

**`andThen` vs. `compose`:** Both chain two functions, but in opposite order:

```java
Function<Integer, Integer> addOne = x -> x + 1;
Function<Integer, Integer> square = x -> x * x;

int andThenResult = addOne.andThen(square).apply(3); // square(addOne(3)) = (3 + 1)^2 = 16
int composeResult = addOne.compose(square).apply(3); // addOne(square(3)) = (3^2) + 1 = 10
```

| Method         | Evaluation order                      | For `x = 3` (`addOne`, `square`) |
| -------------- | ------------------------------------- | -------------------------------- |
| `f.andThen(g)` | Runs `f` first, then `g` -> `g(f(x))` | `(3 + 1)^2 = 16`                 |
| `f.compose(g)` | Runs `g` first, then `f` -> `f(g(x))` | `(3^2) + 1 = 10`                 |

- `Function.identity()` returns a function that returns its input unchanged (often used with Streams and Collectors).
- `BiFunction<T, U, R>` maps two inputs to one result via `R apply(T t, U u)`. It provides `andThen(...)` to transform that result, but does not define `compose(...)`.
- When input and output types are identical, Java provides two operator subinterfaces:
  - `UnaryOperator<T>` extends `Function<T, T>` (same `apply(T)`).
  - `BinaryOperator<T>` extends `BiFunction<T, T, T>` (same `apply(T, T)`).

### Primitive functional interfaces

Java generics only accept reference types, so `Predicate<int>` is illegal. Using `Predicate<Integer>` or `Function<Integer, Integer>` with primitive values triggers autoboxing (`int -> Integer`) and unboxing (`Integer -> int`), which can introduce wrapper allocations and GC overhead in hot loops.

`java.util.function` provides primitive specializations for `int`, `long` and `double` (plus `BooleanSupplier`). `PrimitiveFunctionalInterfacesDemo` demonstrates these `int`-based interfaces:

| Interface           | Abstract method                       | Input -> Output     |
| ------------------- | ------------------------------------- | ------------------- |
| `IntPredicate`      | `boolean test(int value)`             | `int -> boolean`    |
| `IntConsumer`       | `void accept(int value)`              | `int -> void`       |
| `IntSupplier`       | `int getAsInt()`                      | `() -> int`         |
| `IntFunction<R>`    | `R apply(int value)`                  | `int -> R`          |
| `ToIntFunction<T>`  | `int applyAsInt(T value)`             | `T -> int`          |
| `IntUnaryOperator`  | `int applyAsInt(int operand)`         | `int -> int`        |
| `IntBinaryOperator` | `int applyAsInt(int left, int right)` | `(int, int) -> int` |

Compare `Function<Hotel, Integer>` in `FunctionDemo` with `ToIntFunction<Hotel>` in `PrimitiveFunctionalInterfacesDemo`: both call `hotel.getPricePerNight()`, but `ToIntFunction<Hotel>` returns primitive `int` directly without boxing it to `Integer`.

## Expected output

`PredicateDemo`:

```
Hotels priced <= 5000 AND (4-star or 5-star):
Hotel [pricePerNight=5000, rating=3, hotelType=FOUR_STAR]

Hotels priced <= 2000 OR 5-star:
Hotel [pricePerNight=2000, rating=2, hotelType=THREE_STAR]
Hotel [pricePerNight=1000, rating=1, hotelType=THREE_STAR]
Hotel [pricePerNight=20000, rating=5, hotelType=FIVE_STAR]

Non-5-star hotels count: 4

6 divisible by 2 AND 3: true
4 divisible by 2 OR 3: true
6 NOT divisible by 2: false

Sample hotel within 6000 budget: true
Sample hotel within 4000 budget: false
```

`ConsumerDemo`:

```
Number: 42

Iterating with List.forEach:
1 2 3 4 5

Chained Consumer (andThen):
JAVA (length = 4)
LAMBDAS (length = 7)

BiConsumer:
Standard Room -> Rs. 2000
Luxury Suite -> Rs. 20000
```

`SupplierDemo` (the two `Math.random()` values vary on each run):

```
Random value 1: 0.7284192837461523
Random value 2: 0.1948273645102938

Supplied hotel: Hotel [pricePerNight=1500, rating=3, hotelType=THREE_STAR]
Distinct instances on each get(): true

Lazy logging with Supplier:
  Computing log message...
[LOG] Application started
```

`FunctionDemo`:

```
Length of 'filter-kaapi': 12
Extracted hotel price: 5000

andThen:  square(addOne(3)) = 16
compose:  addOne(square(3)) = 10

Function.identity().apply("kaapi"): kaapi

BiFunction add(10, 20): 30
UnaryOperator doubleIt(7): 14
BinaryOperator max(15, 25): 25
```

`PrimitiveFunctionalInterfacesDemo`:

```
IntPredicate isEven(8): true
IntConsumer: 5^2 = 25
IntSupplier status code: 200
IntFunction formatted price: Rs. 5000
ToIntFunction extracted price: 10000
IntUnaryOperator discounted price: 4500
IntBinaryOperator sum(12, 18): 30
```

## Common mistakes

| Mistake                                                                                                             | Compiler error                                          | Fix                                                                         |
| ------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------- | --------------------------------------------------------------------------- |
| Used a primitive type argument: `Predicate<int>`                                                                    | `unexpected type` (`required: reference`, `found: int`) | Use `IntPredicate` (or `Predicate<Integer>` if boxing is acceptable)        |
| Called `get()` on `IntSupplier`                                                                                     | `cannot find symbol` (`method get()`)                   | Call `getAsInt()`                                                           |
| Called `apply(...)` on `ToIntFunction` or `IntUnaryOperator`                                                        | `cannot find symbol` (`method apply(...)`)              | Call `applyAsInt(...)`                                                      |
| Overloaded `filterHotels(FilteringCondition)` and `filterHotels(Predicate<Hotel>)` in one class and passed a lambda | `reference to filterHotels is ambiguous`                | Keep separate method names or separate service classes (or cast the lambda) |
| Returned a value inside a `Consumer` block body                                                                     | `incompatible types: unexpected return value`           | Remove the return value; `Consumer.accept` returns `void`                   |
| Called `compose(...)` on a `BiFunction`                                                                             | `cannot find symbol` (`method compose(...)`)            | `BiFunction` only has `andThen(...)`, because a function returns one value  |

## Notes when reading the examples

- `HotelServiceWithPredicate` creates the same five sample hotels as units 01 and 02, and is reused by `MethodReferencesDemo` in unit 07.
- `SupplierDemo` checks `first != second` to confirm reference inequality and verify that each `get()` constructs a fresh `Hotel` instance.
- `Predicate.isEqual` has existed since Java 8, while `Predicate.not` was added in Java 11.
- Several lambdas in this unit simply delegate to an existing method (`s -> s.length()`, `hotel -> hotel.getPricePerNight()`, `() -> Math.random()`). Unit 07 shortens those with method and constructor references.
- The Java files declare `package u06_builtin_functional_interfaces;`. Keep them in a matching `u06_builtin_functional_interfaces` package directory under the project's Java source root (`src/main/java`). `Hotel` and `HotelType` come from `u00_model`.

## Glossary

| Term                | Meaning                                                                                                 |
| ------------------- | ------------------------------------------------------------------------------------------------------- |
| `Predicate<T>`      | Functional interface whose `test(T)` returns a `boolean`, with `and`, `or` and `negate` composition     |
| `Consumer<T>`       | Functional interface whose `accept(T)` performs an action and returns `void`                            |
| `Supplier<T>`       | Functional interface whose `get()` takes no arguments and produces a `T`                                |
| `Function<T, R>`    | Functional interface whose `apply(T)` transforms a `T` into an `R`                                      |
| `UnaryOperator<T>`  | Subinterface of `Function<T, T>` where input and output share the same type                             |
| `BinaryOperator<T>` | Subinterface of `BiFunction<T, T, T>` where both inputs and the output share the same type              |
| Lazy evaluation     | Deferring computation until a result is actually needed (for example, via `Supplier<T>`)                |
| Autoboxing          | Automatic conversion between a primitive type (such as `int`) and its wrapper class (such as `Integer`) |

## Suggested study order

1. `HotelServiceWithPredicate.java` and `PredicateDemo.java`: see how `Predicate<Hotel>` replaces `FilteringCondition` and adds `and`, `or`, `negate`
2. `ConsumerDemo.java` and `SupplierDemo.java`: contrast side-effect consumers with lazy, on-demand suppliers
3. `FunctionDemo.java`: trace `andThen` vs. `compose` by hand before running to confirm `16` vs. `10`
4. `PrimitiveFunctionalInterfacesDemo.java`: compare `ToIntFunction<Hotel>` with `Function<Hotel, Integer>` from `FunctionDemo`
5. Continue with unit 07
