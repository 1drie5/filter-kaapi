# 02 - Passing Functions Without Lambdas

In unit 01 every new filter needed a new method with a copied loop. This unit fixes that with **one** filter method that receives the rule as an argument. Java couldn't pass a method around directly before lambdas, so the rule is wrapped inside an object that implements an interface.

Writing this the old way first makes lambdas easier to understand later, because a lambda is a shorter way to express the same single-method behaviour.

## Examples

| File                        | Main ideas                                                                                     |
| --------------------------- | ---------------------------------------------------------------------------------------------- |
| `FilteringCondition.java`   | Interface with a single abstract method, `test(Hotel)`: the "contract" for a rule              |
| `FilterHotelsUpTo2000.java` | Concrete class implementing the contract: price at most 2000                                   |
| `FilterFiveStars.java`      | Concrete class implementing the contract: five-star hotels only                                |
| `HotelService.java`         | One reusable `filterHotels(FilteringCondition)` method that replaces both methods from unit 01 |
| `ConcreteFilterDemo.java`   | Runner that creates the rule objects and passes them to `filterHotels`                         |

Run from the project root, or run `ConcreteFilterDemo` directly from your IDE:

```bash
javac -d out $(find src/main/java -name '*.java')
java -cp out u02_passing_functions_without_lambdas.ConcreteFilterDemo
```

## Before you start

You should be comfortable with these basics:

- Classes and objects (`new Hotel(...)`)
- Methods that take parameters and return a value
- `for` loops and `List`
- Units 00 and 01 of this repo

You don't need to know lambdas or generics. This unit explains interfaces from scratch.

## The big idea in one minute

In unit 01 the loop was copied and only the condition changed. The fix has three parts:

1. Describe "a rule that says yes or no for a hotel" as an **interface**.
2. Write each rule as a small **class** that implements that interface.
3. Make the filter method accept **any object** that implements the interface.

Now the loop is written once, and each new rule is a new class that doesn't touch the loop.

## Core concepts

### Step 1: the interface is a contract

```java
public interface FilteringCondition {
    boolean test(Hotel hotel);
}
```

`FilteringCondition` declares an abstract method without a body. An interface can also contain `default` and `static` methods with implementations, but this example focuses on the abstract method that defines the filtering contract. Here the contract is: "give me a `Hotel` and I'll answer `true` or `false`."

- `test` is **abstract** (no body) and **public**. For an abstract (bodyless) interface method, both keywords are implied, so writing them is optional. That is what the comment in the file means.
- An interface with exactly one abstract method is the key ingredient for lambdas. Unit 04 gives this kind of interface a name: a _functional interface_.

### Step 2: each rule is a class that implements the contract

```java
public class FilterHotelsUpTo2000 implements FilteringCondition {
    @Override
    public boolean test(Hotel hotel) {
        return hotel.getPricePerNight() <= 2000;
    }
}
```

| Part                               | What it does                                                                                                  |
| ---------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `implements FilteringCondition`    | Promises to provide every method in the contract                                                              |
| `@Override`                        | Tells the compiler "this replaces a method from the interface", so a typo in the name becomes a compile error |
| `public boolean test(Hotel hotel)` | Must match the interface method and must be `public`                                                          |
| `return ...`                       | The actual rule                                                                                               |

`FilterFiveStars` has the same shape with a different rule: `hotel.getHotelType() == HotelType.FIVE_STAR`.

### Step 3: the service accepts any rule

```java
public List<Hotel> filterHotels(FilteringCondition filteringCondition) {
    List<Hotel> filteredHotels = new ArrayList<>();

    for (Hotel hotel : hotels) {
        if (filteringCondition.test(hotel)) {
            filteredHotels.add(hotel);
        }
    }

    return filteredHotels;
}
```

The parameter type is the **interface**, not a specific class. So `filterHotels` accepts a `FilterHotelsUpTo2000`, a `FilterFiveStars`, or any future class that implements `FilteringCondition`. This ability to treat different classes through one common type is called **polymorphism**.

`HotelService` doesn't know anything about prices or star ratings any more. It only knows how to loop and how to ask a rule "does this hotel pass?"

### Step 4: create a rule object and pass it in

```java
List<Hotel> hotelsUpTo2000 = hotelService.filterHotels(new FilterHotelsUpTo2000());
List<Hotel> fiveStarHotels = hotelService.filterHotels(new FilterFiveStars());
```

You pass an **object**, so write `new FilterFiveStars()` with `new` and parentheses. The object carries the rule with it. This is how Java "passes a function" without lambdas.

### What happens when it runs

```
ConcreteFilterDemo
   |  new FilterHotelsUpTo2000()   -> creates the rule object
   |  hotelService.filterHotels(rule)
   v
HotelService.filterHotels(FilteringCondition filteringCondition)
   |  for each hotel in the list:
   |      filteringCondition.test(hotel)   -> runs FilterHotelsUpTo2000.test(...)
   |      true  -> add the hotel to the result
   |      false -> skip it
   v
returns the filtered list
```

The line `filteringCondition.test(hotel)` is written once, but it runs different code depending on which object was passed in. Here is the trace for all five sample hotels:

| Hotel price | `FilterHotelsUpTo2000.test` | `FilterFiveStars.test` |
| ----------- | --------------------------- | ---------------------- |
| 2000        | `true`                      | `false`                |
| 1000        | `true`                      | `false`                |
| 10000       | `false`                     | `false`                |
| 20000       | `false`                     | `true`                 |
| 5000        | `false`                     | `false`                |

### This is the Strategy pattern

Passing in an object that holds the "how to decide" part is a well-known design pattern called **Strategy**. The filtering loop stays fixed, and the strategy (the rule) is swapped in from outside.

### Unit 01 compared with unit 02

|                       | Unit 01                                                       | Unit 02                                      |
| --------------------- | ------------------------------------------------------------- | -------------------------------------------- |
| Filter methods        | One per rule (`filterHotelsUpToPrice`, `filterHotelsBy5Star`) | One for all rules (`filterHotels`)           |
| Loop code             | Copied in each method                                         | Written once                                 |
| Adding a rule         | Edit `HotelService` and copy the loop                         | Add a new class, leave `HotelService` alone  |
| Who decides the rule? | `HotelService`                                                | The caller, by choosing which object to pass |

### Why this still isn't great

The design works, but it has a cost. Look at `FilterHotelsUpTo2000`: it is 10 lines in its own file, and only one line contains the actual rule. Every new rule means:

- A new file
- A new class name
- Repeated `implements`, `@Override`, `public boolean test(...)` boilerplate

As written, `2000` is hardcoded inside the class (unless you add a constructor parameter, as in Exercise 2), and every new kind of rule still needs its own class. The next units remove this ceremony step by step:

- **Unit 03** writes the class inline without a separate file (anonymous inner classes).
- **Unit 04** replaces it with a lambda, and **unit 05** shortens that lambda to a single line.

## Expected output

```
Hotels priced <= 2000:
Hotel [pricePerNight=2000, rating=2, hotelType=THREE_STAR]
Hotel [pricePerNight=1000, rating=1, hotelType=THREE_STAR]

5-star hotels:
Hotel [pricePerNight=20000, rating=5, hotelType=FIVE_STAR]
```

## Common mistakes

| Mistake                                                               | Compiler error                                                                                                   | Fix                                                                                           |
| --------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| Left out `public` on `test`                                           | `test(Hotel) ... cannot implement test(Hotel) in FilteringCondition`, with a note about weaker access privileges | Write `public boolean test(Hotel hotel)`                                                      |
| Implemented the interface but forgot `test`                           | `... is not abstract and does not override abstract method test(Hotel) in FilteringCondition`                    | Add the `test` method                                                                         |
| Passed the class name, not an object: `filterHotels(FilterFiveStars)` | `cannot find symbol`                                                                                             | Create an object: `filterHotels(new FilterFiveStars())`                                       |
| Tried to create the interface directly: `new FilteringCondition()`    | `FilteringCondition is abstract; cannot be instantiated`                                                         | Create an object of a class that implements it (unit 03 shows an inline form that is allowed) |
| Passed something that isn't a rule: `filterHotels(new Object())`      | `incompatible types: Object cannot be converted to FilteringCondition`                                           | Pass an object whose class implements `FilteringCondition`                                    |

## Notes when reading the examples

- `test` returns a `boolean` and takes one input. Java's built-in `Predicate<T>` has exactly that shape, and unit 06 swaps `FilteringCondition` for it.
- `FilteringCondition` has no `@FunctionalInterface` annotation yet. It still has one abstract method. The annotation is introduced in unit 04.
- The two rule classes have no fields, so one object of each would work for every call. Creating a fresh one each time, as the demo does, is fine for a small program.
- `HotelService.filterHotels` uses braces on its `for` and `if`. Unit 01's version didn't.
- `HotelService` and `FilteringCondition` from this unit are reused by units 03, 04 and 05. Unit 06 has its own `HotelServiceWithPredicate`.
- The comment at the bottom of `ConcreteFilterDemo` gives the four steps to remember: create an interface, create a class that implements it, implement the method with your logic, then instantiate the class and pass the object.
- The Java files declare `package u02_passing_functions_without_lambdas;`. Keep them in a matching `u02_passing_functions_without_lambdas` package directory under the project's Java source root (`src/main/java`). `Hotel` and `HotelType` come from `u00_model`.

## Try it yourself

1. **Rating filter.** Add a class `FilterRatingAtLeast4` that keeps hotels with `getRating() >= 4`, and pass it to `filterHotels` from a new demo. With the sample data you should get two hotels: the `10000` one and the `20000` one.
2. **Remove the hardcoded number.** Add a class `FilterHotelsUpToPrice` that takes the limit in its constructor, so `new FilterHotelsUpToPrice(5000)` works.

<details>
<summary>Solution for exercise 2</summary>

```java
public class FilterHotelsUpToPrice implements FilteringCondition {
    private final int maxPrice;

    public FilterHotelsUpToPrice(int maxPrice) {
        this.maxPrice = maxPrice;
    }

    @Override
    public boolean test(Hotel hotel) {
        return hotel.getPricePerNight() <= maxPrice;
    }
}
```

`hotelService.filterHotels(new FilterHotelsUpToPrice(5000))` returns three hotels: the ones priced `2000`, `1000` and `5000`.

</details>

## Glossary

| Term             | Meaning                                                                        |
| ---------------- | ------------------------------------------------------------------------------ |
| Interface        | A list of method signatures that a class can promise to implement              |
| Abstract method  | A method declared without a body                                               |
| Implements       | The keyword a class uses to promise it provides an interface's methods         |
| Polymorphism     | Using objects of different classes through one common type                     |
| Strategy pattern | Passing in an object that holds the interchangeable "how" part of an algorithm |
| Boilerplate      | Code you must write for structure's sake, not for the logic itself             |

## Suggested study order

1. `FilteringCondition.java`: read the contract
2. `FilterHotelsUpTo2000.java` and `FilterFiveStars.java`: see two classes keep the same contract with different rules
3. `HotelService.java`: compare `filterHotels` with the two methods from unit 01
4. `ConcreteFilterDemo.java`: see how the pieces connect, then run it
5. Try the exercises, then continue with unit 03
