# 01 - Hardcoded Filtering

This unit shows the problem that lambdas solve. Two filter methods in `HotelService` do almost the same work, and the only difference between them is one condition. Later modules remove that duplication and progressively simplify how the condition is passed in.

## Examples

| File | Main ideas |
| --- | --- |
| `HotelService.java` | Two hardcoded filters, `filterHotelsUpToPrice` and `filterHotelsBy5Star`, with private helper checks |
| `HardcodedFilterDemo.java` | Runner that calls both filters and prints the matching hotels |

Run from the project root, or run `HardcodedFilterDemo` directly from your IDE:

```bash
javac -d out $(find src/main/java -name '*.java')
java -cp out u01_hardcoded_filtering.HardcodedFilterDemo
```

## Core concepts

### The problem: duplicated filtering code

Both filter methods follow the same steps:

```java
List<Hotel> filteredHotels = new ArrayList<>();

for (Hotel hotel : hotels)
    if (/* condition */)
        filteredHotels.add(hotel);

return filteredHotels;
```

Only the condition changes:

| Method | Condition | Helper |
| --- | --- | --- |
| `filterHotelsUpToPrice(price)` | `hotel.getPricePerNight() <= price` | `isHotelUpToPrice` |
| `filterHotelsBy5Star()` | `hotel.getHotelType() == HotelType.FIVE_STAR` | `isHotel5Star` |

The loop, the result list and the `return` are copied into each method. The condition is the only part that varies, so it is the part that should be passed in as an argument.

### Parameters only go so far

`filterHotelsUpToPrice(int price)` accepts the price limit as a parameter, so it already handles `2000`, `5000` or any other number. But the kind of condition, "price at most N", is still fixed inside the method. A parameter can change a value. It can't change the rule.

### Why this doesn't scale

Every new criterion needs another method with the same loop:

- Hotels rated 4 or higher
- Four-star hotels
- Hotels under 5000 that are also five-star
- Any other combination

Each one copies the loop again, and a change to the loop has to be made in every copy. The next modules fix this by passing the condition itself into one method: first as concrete classes implementing an interface (02), then as anonymous inner classes (03), then as lambdas (04 onwards).

### Private helper methods

`isHotelUpToPrice(price, hotel)` and `isHotel5Star(hotel)` each hold one condition and are used by the loop. They keep the condition out of the loop body, but they are private and called by name, so the caller still can't choose a different check.

### Expected output

```
Hotels priced <= 5000:
Hotel [pricePerNight=2000, rating=2, hotelType=THREE_STAR]
Hotel [pricePerNight=1000, rating=1, hotelType=THREE_STAR]
Hotel [pricePerNight=5000, rating=3, hotelType=FOUR_STAR]

5-star hotels:
Hotel [pricePerNight=20000, rating=5, hotelType=FIVE_STAR]
```

The `10000` and `20000` hotels are excluded from the first list because they cost more than `5000`, and only one hotel is `FIVE_STAR`.

## Notes when reading the examples

- The comment in `HotelService` says the lecture calls the price filter `filterHotelsLessThan`. The method here is named `filterHotelsUpToPrice` because the check is `<=`, not `<`.
- The `for` and `if` statements have no braces. This is legal Java when each has a single statement, but a second statement added later would not be part of the `if` or the loop unless braces are added.
- `HotelService` builds the five sample hotels in its constructor. Module 02 has its own `HotelService` with the same data, and module 06 has `HotelServiceWithPredicate`.
- Nothing in this unit uses lambdas or functional interfaces. It is the starting point that the rest of the repo improves on.
- The Java files declare `package u01_hardcoded_filtering;`. Keep them in a matching `u01_hardcoded_filtering` package directory under the project's Java source root (`src/main/java`). `Hotel` and `HotelType` come from `u00_model`, in the same source root.

## Suggested study order

1. `HotelService.java`: read both filter methods side by side and spot what is identical
2. `HardcodedFilterDemo.java`: see how each filter is called
3. Compile and run the demo, then compare the output with the data in the constructor
4. Think about how you would add a "rating of 4 or more" filter, then continue with module 02
