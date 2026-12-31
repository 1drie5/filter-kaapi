# 05 - Rules and Variable Capture

In unit 04 every lambda was written in full: parameter types, parentheses, braces and `return`. This unit strips that syntax down step by step to see what Java lets you omit and what you must keep, across zero-, one- and two-parameter forms.

The second half looks at how lambdas behave inside a method: what `this` points to, how variable names interact with the enclosing scope, and why captured local variables must be final or effectively final.

## Examples

| File                           | Main ideas                                                                                                                        |
| ------------------------------ | --------------------------------------------------------------------------------------------------------------------------------- |
| `LambdaRulesDemo.java`         | Step-by-step lambda syntax simplification, multi-statement bodies, storing lambdas in variables, and 0-, 1- and 2-parameter forms |
| `ThisAndValueCaptureDemo.java` | `this` in lambdas vs. anonymous inner classes, effective finality, mutable captured references, and instance/static fields        |

There are no new model or service classes in this unit. Both demos reuse `Hotel` and `HotelType` from unit 00 along with `FilteringCondition` and `HotelService` from unit 02.

Run from the project root, or run a demo directly from your IDE:

```bash
javac -d out $(find src/main/java -name '*.java')
java -cp out u05_rules_and_variable_capture.LambdaRulesDemo
java -cp out u05_rules_and_variable_capture.ThisAndValueCaptureDemo
```

## Before you start

You should have read units 03 and 04. In particular, you should know:

- How a lambda implements a functional interface's single abstract method
- How anonymous inner classes differ from lambdas at compile time (`$n.class` files vs. methods on the enclosing class)
- How `Comparator<T>` and `Runnable` work as built-in functional interfaces

## The big idea in one minute

Unit 05 covers two practical questions you hit as soon as you start writing real lambdas:

1. **How short can a lambda get?** If the compiler can infer the parameter type and the body is a single expression, `(Hotel hotel) -> { return hotel.getPricePerNight() <= 2000; }` shrinks to `hotel -> hotel.getPricePerNight() <= 2000`.
2. **What can a lambda touch from outside?** A lambda does not create its own `this` or shadow enclosing local variables. Local variables it uses from the surrounding method must never be reassigned, while instance and static fields can change freely.

## Core concepts

### Simplifying lambda syntax step by step

`LambdaRulesDemo` writes the same `pricePerNight <= 2000` filter four ways, dropping one piece each time:

```java
// 1. Full syntax (same as unit 04)
hotelService.filterHotels((Hotel hotel) -> {
    return hotel.getPricePerNight() <= 2000;
});

// 2. Omit parameter type (inferred from FilteringCondition.test)
hotelService.filterHotels((hotel) -> {
    return hotel.getPricePerNight() <= 2000;
});

// 3. Omit parentheses (allowed only for a single inferred-type parameter)
hotelService.filterHotels(hotel -> {
    return hotel.getPricePerNight() <= 2000;
});

// 4. Expression body: omit { }, return, and ;
hotelService.filterHotels(hotel -> hotel.getPricePerNight() <= 2000);
```

All four produce the exact same result: two hotels priced `2000` and `1000`.

### Multi-statement bodies and storing lambdas

When a lambda needs more than one statement, use a block body with braces `{ }`. For a value-returning block body, use `return` on every path that completes normally.

```java
List<Hotel> midRangeHotels = hotelService.filterHotels(hotel -> {
    int price = hotel.getPricePerNight();
    return price >= 2000 && price <= 10000;
});
```

A lambda can also be stored in a functional interface variable and passed around like any other value:

```java
FilteringCondition isFiveStar = hotel -> hotel.getHotelType() == HotelType.FIVE_STAR;
List<Hotel> fiveStarHotels = hotelService.filterHotels(isFiveStar);
```

### Zero, one and two parameters

Parentheses can only be dropped when there is **one** parameter with an inferred type. Every other form requires them:

```java
// 0 parameters: empty () required; void single statement expression needs no { }
Runnable task = () -> System.out.println("\nZero-parameter lambda executed.");
task.run();

// 2 parameters: () required even when types are inferred
List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));
Collections.sort(numbers, (a, b) -> Integer.compare(b, a));
```

Notice that `Comparator` here uses `Integer.compare(b, a)` instead of unit 04's `b - a`, avoiding integer overflow on extreme `int` values.

### Syntax rules reference

| Rule                               | Valid                                            | Invalid                                              |
| ---------------------------------- | ------------------------------------------------ | ---------------------------------------------------- |
| Single inferred parameter          | `h -> h.getRating() >= 4`                        | `Hotel h -> h.getRating() >= 4`                      |
| Explicit type or `var` (Java 11+)  | `(Hotel h) -> ...`, `(var h) -> ...`             | `var h -> ...`                                       |
| Multiple parameters                | `(a, b) -> ...`, `(Integer a, Integer b) -> ...` | `a, b -> ...`                                        |
| Consistent parameter typing        | `(var a, var b) -> ...`                          | `(Integer a, b) -> ...`, `(var a, Integer b) -> ...` |
| Zero parameters                    | `() -> System.out.println("hi")`                 | `-> System.out.println("hi")`                        |
| Block body (non-void)              | `h -> { return h.getRating() >= 4; }`            | `h -> { h.getRating() >= 4; }`                       |
| Single statement expression (void) | `() -> System.out.println("hi")`                 | `() -> if (true) { ... }` (control flow needs `{ }`) |

**Checked exceptions:** A lambda cannot throw an uncaught checked exception unless the target functional interface's abstract method declares that exception (or a supertype) in its `throws` clause. Otherwise, handle it with `try`/`catch` inside the lambda.

### `this` in a lambda vs. an anonymous inner class

An anonymous inner class creates a real subclass/implementation with its own scope and its own `this`. A lambda is **lexically scoped**: it does not introduce a new `this`, so `this` inside a lambda refers to the enclosing instance.

```java
// Anonymous inner class: has its own maxPrice field and its own 'this'
FilteringCondition anonymousCondition = new FilteringCondition() {
    private int maxPrice = 1000; // shadows ThisAndValueCaptureDemo.this.maxPrice

    @Override
    public boolean test(Hotel hotel) {
        // this.getClass().getName() -> ...ThisAndValueCaptureDemo$1
        // this.maxPrice == 1000, ThisAndValueCaptureDemo.this.maxPrice == 5000
        return hotel.getPricePerNight() <= this.maxPrice;
    }
};

// Lambda: 'this' refers to the enclosing ThisAndValueCaptureDemo instance
FilteringCondition lambdaCondition = hotel -> {
    // this.getClass().getName() -> ...ThisAndValueCaptureDemo
    // this.maxPrice == 5000
    return hotel.getPricePerNight() <= this.maxPrice;
};
```

Because `this` in a lambda belongs to the enclosing instance, `this` cannot be used inside a lambda written in a `static` method such as `main`.

### Variable shadowing

Because a lambda shares the lexical scope of its enclosing method:

- A lambda parameter or local variable **cannot** reuse the name of a local variable or parameter already in scope in the enclosing method. That is a compile error.
- An anonymous inner class method **can** declare a local variable or parameter with the same name as an enclosing local variable, and its fields can shadow enclosing instance fields (as `maxPrice` does in the demo).

### Variable capture and effective finality

A lambda can read variables from outside its body, but Java treats local variables differently from fields.

**1. Explicitly `final` and effectively final local variables**

A local variable is **effectively final** if it is assigned once and never reassigned. Lambdas can capture both `final` and effectively final local variables:

```java
final int minRating = 3;
int localPriceCap = 5000;
// localPriceCap = 10000; // Compile error: must be final or effectively final

List<Hotel> filtered = hotelService.filterHotels(
        hotel -> hotel.getRating() >= minRating && hotel.getPricePerNight() <= localPriceCap
);
```

**2. Effectively final reference to a mutable object**

Effective finality locks the **reference**, not the object's contents:

```java
List<String> matchedTypes = new ArrayList<>();
hotelService.filterHotels(hotel -> {
    if (hotel.getRating() >= minRating) {
        matchedTypes.add(hotel.getHotelType().name()); // allowed: reference unchanged
        return true;
    }
    return false;
});
// matchedTypes = new ArrayList<>(); // Compile error: reassigns the reference
```

The demo includes this only to prove what the compiler checks. In real code, avoid mutating external collections inside predicates.

**3. Instance and static fields**

Fields are not subject to the effectively-final rule. A lambda accesses them through the enclosing instance or class, so it sees updates and can modify them:

```java
this.maxPrice = 5000;
staticChecks = 0;

FilteringCondition dynamicPriceFilter = hotel -> {
    staticChecks++;
    return hotel.getPricePerNight() <= this.maxPrice;
};

hotelService.filterHotels(dynamicPriceFilter); // matched 3 hotels, staticChecks = 5
this.maxPrice = 10000;
hotelService.filterHotels(dynamicPriceFilter); // matched 4 hotels, staticChecks = 10
```

### Why effective finality exists

A lambda may outlive the method that created it (for example, when returned or passed to another thread), so it captures the local variable's value (or reference value for objects). Requiring captured locals to be final or effectively final keeps that captured binding stable and unambiguous.

Effective finality is a compiler rule about **variable reassignment**, not concurrency. It does **not** make captured mutable objects (like `ArrayList`) or shared fields (`maxPrice`, `staticChecks`) thread-safe.

### Anonymous inner class vs. lambda (scope and capture)

|                                | Anonymous inner class              | Lambda expression                  |
| ------------------------------ | ---------------------------------- | ---------------------------------- |
| What `this` refers to          | The anonymous object (`...$1`)     | The enclosing class instance       |
| Can declare own fields         | Yes (can shadow enclosing fields)  | No                                 |
| Can shadow enclosing locals    | Yes                                | No (compile error)                 |
| Local variable capture         | Must be final or effectively final | Must be final or effectively final |
| Instance / static field access | Read and write freely              | Read and write freely              |

## Expected output

`LambdaRulesDemo`:

```
Step 1 (full syntax) count: 2
Step 2 (type inferred) count: 2
Step 3 (no parentheses) count: 2
Step 4 (expression body) - Hotels priced <= 2000:
Hotel [pricePerNight=2000, rating=2, hotelType=THREE_STAR]
Hotel [pricePerNight=1000, rating=1, hotelType=THREE_STAR]

Hotels priced between 2000 and 10000 (inclusive):
Hotel [pricePerNight=2000, rating=2, hotelType=THREE_STAR]
Hotel [pricePerNight=10000, rating=4, hotelType=FOUR_STAR]
Hotel [pricePerNight=5000, rating=3, hotelType=FOUR_STAR]

5-star hotels:
Hotel [pricePerNight=20000, rating=5, hotelType=FIVE_STAR]

Sorted descending: [5, 4, 3, 2, 1]

Zero-parameter lambda executed.
```

`ThisAndValueCaptureDemo`:

```
Anonymous inner class 'this':
  [Anonymous] this class = u05_rules_and_variable_capture.ThisAndValueCaptureDemo$1
  [Anonymous] this.maxPrice = 1000, enclosing maxPrice = 5000

Lambda 'this':
  [Lambda] this class = u05_rules_and_variable_capture.ThisAndValueCaptureDemo
  [Lambda] this.maxPrice = 5000

Captured final/effectively-final locals (rating >= 3, price <= 5000):
Hotel [pricePerNight=5000, rating=3, hotelType=FOUR_STAR]

Mutated contents of captured list (rating >= 3): [FOUR_STAR, FIVE_STAR, FOUR_STAR]

Instance field maxPrice = 5000 -> matched 3 hotels (staticChecks = 5)
Instance field maxPrice = 10000 -> matched 4 hotels (staticChecks = 10)
```

## Common mistakes

| Mistake                                                            | Compiler error                                                                           | Fix                                                                        |
| ------------------------------------------------------------------ | ---------------------------------------------------------------------------------------- | -------------------------------------------------------------------------- |
| Mixed typed and untyped parameters: `(Integer a, b) -> ...`        | `cannot mix implicitly-typed and explicitly-typed parameters`                            | Write types on all parameters or omit them on all                          |
| Reassigned a captured local variable before or after the lambda    | `local variables referenced from a lambda expression must be final or effectively final` | Do not reassign the local variable after its initial assignment            |
| Named a lambda parameter the same as an enclosing local variable   | `variable ... is already defined in method ...`                                          | Pick a distinct name for the lambda parameter                              |
| Used `this` inside a lambda in `main` or another `static` method   | `non-static variable this cannot be referenced from a static context`                    | Move the lambda into an instance method, or drop `this`                    |
| Used a block body `{ ... }` for a non-void lambda without `return` | `missing return statement`                                                               | Add `return ...;` or remove `{ }` for a single expression                  |
| Threw an unhandled checked exception inside a `Runnable` lambda    | `unreported exception ...; must be caught or declared to be thrown`                      | Catch the exception inside the lambda or use an interface that declares it |

## Notes when reading the examples

- `LambdaRulesDemo` switches unit 04's `b - a` comparator to `Integer.compare(b, a)` so the descending sort is safe against integer overflow.
- `ThisAndValueCaptureDemo` calls `demonstrateThis()` and `demonstrateVariableCapture()` on a `demo` instance rather than doing the work directly in `main`, because `this` is only valid inside instance methods.
- `ThisAndValueCaptureDemo` still produces `ThisAndValueCaptureDemo$1.class` when compiled—from `anonymousCondition`, not from any of the lambdas.
- Mutating `matchedTypes` inside `filterHotels` is included strictly to demonstrate that effective finality guards the reference, not the referenced object's contents. Keep real predicates side-effect-free.
- Unit 06 replaces `FilteringCondition` with Java's built-in `Predicate<T>` and introduces the rest of `java.util.function`.
- The Java files declare `package u05_rules_and_variable_capture;`. Keep them in a matching `u05_rules_and_variable_capture` package directory under the project's Java source root (`src/main/java`). `Hotel` and `HotelType` come from `u00_model`, and `FilteringCondition` and `HotelService` from `u02_passing_functions_without_lambdas`.

## Glossary

| Term              | Meaning                                                                                                                                                   |
| ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Type inference    | The compiler determining lambda parameter types from the target functional interface                                                                      |
| Expression body   | A single-expression lambda body written without `{ }`, `return`, or `;`                                                                                   |
| Block body        | A lambda body wrapped in `{ ... }`, allowing multiple statements; value-returning block bodies must return a value on every path that completes normally. |
| Lexical scope     | Name resolution follows the surrounding source context; a lambda does not introduce its own `this`.                                                       |
| Variable capture  | Using a variable declared outside a lambda inside the lambda's body                                                                                       |
| Effectively final | A local variable or parameter that is assigned once and never reassigned                                                                                  |
| Shadowing         | Declaring a variable or field with the same name as one in an enclosing scope                                                                             |

## Suggested study order

1. `LambdaRulesDemo.java`: trace steps 1 to 4 to see each piece of syntax fall away, then check steps 5 to 8 for blocks, variables, and 0/2-parameter forms
2. Run `LambdaRulesDemo` and read the rules summary at the bottom of the file
3. `ThisAndValueCaptureDemo.java`: compare `anonymousCondition` and `lambdaCondition` in `demonstrateThis()`
4. Trace all four cases in `demonstrateVariableCapture()`, uncomment one of the commented-out compile errors to see the `javac` message, then revert and run the demo
5. Continue with unit 06
