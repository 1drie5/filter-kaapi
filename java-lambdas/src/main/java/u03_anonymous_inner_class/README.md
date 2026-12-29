# 03 - Anonymous Inner Class

In unit 02 every filter rule needed its own named class in its own file. This unit writes the same rules **inline**, right where they are passed to `filterHotels`, using anonymous inner classes. The behaviour and the output stay the same. Only the way the rule is written changes, and the extra files disappear.

This is the last step before lambdas. Once you can read an anonymous inner class, a lambda looks like the same code with the ceremony removed.

## Examples

| File | Main ideas |
| --- | --- |
| `AnonymousInnerClassDemo.java` | Two filter rules written inline as `new FilteringCondition() { ... }`, replacing `FilterHotelsUpTo2000` and `FilterFiveStars` from unit 02 |

There are no new interfaces or service classes in this unit. The demo reuses `FilteringCondition` and `HotelService` from unit 02.

Run from the project root, or run `AnonymousInnerClassDemo` directly from your IDE:

```bash
javac -d out $(find src/main/java -name '*.java')
java -cp out u03_anonymous_inner_class.AnonymousInnerClassDemo
```

## Before you start

You should have read units 00 to 02. In particular, you should know:

- What an interface is and what `implements` means
- How `HotelService.filterHotels(FilteringCondition)` uses a rule object
- Why `test(Hotel)` has to be `public`

## The big idea in one minute

In unit 02 you wrote this for each rule:

1. Create a new file and class name
2. Write `implements FilteringCondition`
3. Write the `test` method
4. Create an object with `new` and pass it in

An anonymous inner class combines steps 1 to 4 into a single expression: *"create an object of a class that implements this interface, and here is the class body, right now."* The class never gets a name, which is why it is called anonymous.

## Core concepts

### The same rule in two styles

**Unit 02: a named class in its own file, then used**

```java
public class FilterHotelsUpTo2000 implements FilteringCondition {
    @Override
    public boolean test(Hotel hotel) {
        return hotel.getPricePerNight() <= 2000;
    }
}

// in the demo
hotelService.filterHotels(new FilterHotelsUpTo2000());
```

**Unit 03: an anonymous class, written where it is used**

```java
hotelService.filterHotels(new FilteringCondition() {
    @Override
    public boolean test(Hotel hotel) {
        return hotel.getPricePerNight() <= 2000;
    }
});
```

The `test` method is identical. What moved is everything around it: the class name and the separate file are gone.

### Reading the syntax

```java
new FilteringCondition() {          // 1
    @Override                       // 2
    public boolean test(Hotel hotel) {   // 3
        return hotel.getPricePerNight() <= 2000;   // 4
    }                               // 5
}                                   // 6
```

| Part | Meaning |
| --- | --- |
| `new FilteringCondition()` | Create an object whose type is "something that implements `FilteringCondition`" |
| `{ ... }` right after it | The class body. This is what turns it from an error into an anonymous class |
| `@Override public boolean test(...)` | Provide the one method the interface requires, `public` as before |
| `return ...` | The rule |

Without the `{ ... }` body, `new FilteringCondition()` is an error, because you can't create an object of an interface directly. The body is what supplies the missing method.

### The closing `});`

When an anonymous class is passed straight into a method call, the end looks like this:

```java
        }       // ends the test method
    }           // ends the anonymous class body
);              // ends the filterHotels(...) call and the statement
```

Written compactly, that becomes `});`. Beginners often lose track here, so read it from the inside out: method, class, call, statement.

### What the compiler generates

An anonymous class has no name in your source code, but the compiler still creates a real class for it. After compiling this unit you will find:

```
AnonymousInnerClassDemo.class
AnonymousInnerClassDemo$1.class     <- the "price <= 2000" rule
AnonymousInnerClassDemo$2.class     <- the "five-star" rule
```

The names are the enclosing class plus `$1`, `$2` and so on, numbered in the order they appear. Each one is a class that implements `FilteringCondition`. This is what the comment at the bottom of the demo means by "the compiler still generates `.class` files for anonymous classes." You removed the files you had to write, not the classes that exist at runtime.

### How it runs

Nothing changes in `HotelService`. `filterHotels` still loops over the hotels and calls `filteringCondition.test(hotel)` for each one. It doesn't know or care whether the object it received came from a named class or an anonymous one. This works because both implement the same interface, which is polymorphism from unit 02 at work.

### Imports move into the demo

Unit 02's demo needed no imports for `HotelService` or `FilteringCondition`, because they were in the same package. Now the demo is in `u03_anonymous_inner_class`, so it imports them from `u02_passing_functions_without_lambdas`. It also imports `HotelType`, because the five-star rule is written inside the demo instead of in `FilterFiveStars`.

### Unit 02 compared with unit 03

| | Unit 02 | Unit 03 |
| --- | --- | --- |
| Where the rule lives | A separate named class in its own file | Inline, at the point of use |
| Files for two rules | `FilterHotelsUpTo2000.java`, `FilterFiveStars.java` | None |
| Class names to invent | One per rule | None |
| Interface and service | `FilteringCondition`, `HotelService` | The same ones, reused |
| Reusing the rule | `new FilterHotelsUpTo2000()` anywhere | Keep the object in a variable and pass that variable |
| Compiler output | One `.class` per named class | One `$n.class` per anonymous class |

### Why this still isn't great

The files are gone, but the code is still wordy. To express the single line `hotel.getPricePerNight() <= 2000` you still write `new FilteringCondition()`, `@Override`, `public boolean test(Hotel hotel)` and two closing braces. The compiler already knows the interface (it is the parameter type of `filterHotels`) and the method name (it is the only abstract method), so all of that is repeated information.

Unit 04 removes it: a lambda keeps only the parameter and the rule.

## Expected output

```
Hotels priced <= 2000:
Hotel [pricePerNight=2000, rating=2, hotelType=THREE_STAR]
Hotel [pricePerNight=1000, rating=1, hotelType=THREE_STAR]

5-star hotels:
Hotel [pricePerNight=20000, rating=5, hotelType=FIVE_STAR]
```

This is the same output as unit 02, which is the point: only the way the rule is written changed.

## Common mistakes

| Mistake | Compiler error | Fix |
| --- | --- | --- |
| Left out the class body: `new FilteringCondition()` | `FilteringCondition is abstract; cannot be instantiated` | Add `{ ... }` with the `test` method |
| Left out `public` on `test` | `test(Hotel) in <anonymous ...> cannot implement test(Hotel) in FilteringCondition`, then `attempting to assign weaker access privileges; was public` | Write `public boolean test(Hotel hotel)` |
| Forgot the `;` after the closing `})` | `';' expected` | End the statement with `});` |
| Changed a local variable that the class uses | `local variables referenced from an inner class must be final or effectively final` | Don't reassign the variable after its initial assignment (see exercise 2) |

## Notes when reading the examples

- The comment in the demo says anonymous classes avoid writing separate *named* classes. The compiler still generates a `.class` file for each one, as shown above.
- An anonymous class has no name, so you can't write `new` for it a second time. If you need the same rule twice, store the object in a variable (`FilteringCondition cheap = new FilteringCondition() { ... };`) and pass that variable.
- An anonymous class can also have its own fields, and `this` inside it refers to the anonymous object. Unit 05 compares this with `this` inside a lambda.
- `HotelService` and `FilteringCondition` are reused from unit 02. Nothing was added to or changed in those files.
- The Java file declares `package u03_anonymous_inner_class;`. Keep it in a matching `u03_anonymous_inner_class` package directory under the project's Java source root (`src/main/java`). `Hotel` and `HotelType` come from `u00_model`, and the other two types from `u02_passing_functions_without_lambdas`.

## Try it yourself

1. **Third rule.** Add an inline rule to `AnonymousInnerClassDemo` that keeps hotels with `getRating() >= 4`. With the sample data you should get two hotels: the `10000` one and the `20000` one.
2. **Use a local variable.** Declare `int maxPrice = 3000;` and use it inside an anonymous class instead of the number `2000`. Then try changing `maxPrice` after the class is created and read the compiler error. Next, store the rule in a variable and pass it to `filterHotels` twice. With `maxPrice = 3000` both calls return the same two hotels, priced `2000` and `1000`.

<details>
<summary>Solution for exercise 2</summary>

```java
int maxPrice = 3000;

FilteringCondition cheap = new FilteringCondition() {
    @Override
    public boolean test(Hotel hotel) {
        return hotel.getPricePerNight() <= maxPrice;
    }
};

List<Hotel> first = hotelService.filterHotels(cheap);
List<Hotel> second = hotelService.filterHotels(cheap);
```

Adding a line like `maxPrice = 4000;` anywhere after this makes the compiler reject the anonymous class, because a local variable used inside it must be final or effectively final.

</details>

## Glossary

| Term | Meaning |
| --- | --- |
| Anonymous class | A class with no name, declared and instantiated in a single expression |
| Inner class | A non-static class declared inside another class or method body |
| Inline | Written at the place where it is used, not somewhere else |
| `$1.class` | The file the compiler generates for the first anonymous class in a class |
| Effectively final | A local variable that is never reassigned after its first value |
| Boilerplate | Code you must write for structure's sake, not for the logic itself |

## Suggested study order

1. Compare the two demos side by side: `ConcreteFilterDemo.java` (unit 02) and `AnonymousInnerClassDemo.java`
2. In the anonymous version, find the one line that holds the rule in each block
3. Compile the project and look at the generated `$1` and `$2` class files
4. Run the demo and confirm the output matches unit 02
5. Try the exercises, then continue with unit 04
