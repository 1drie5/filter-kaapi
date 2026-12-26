# 00 - Hotel Model

This unit holds the shared domain classes used by every later module. It contains no lambdas yet. It defines the `Hotel` objects that the lambdas, functional interfaces and method references in modules 01 to 07 filter, sort and transform.

## Examples

| File             | Main ideas                                                               |
| ---------------- | ------------------------------------------------------------------------ |
| `HotelType.java` | Enum with a fixed set of constants: `THREE_STAR`, `FOUR_STAR`, `FIVE_STAR` |
| `Hotel.java`     | POJO with private fields, a constructor, getters, setters and `toString` |

There is no `main` method in this unit. The classes are exercised by the demos in the other modules.

## Core concepts

### Why a shared model

Every module solves the same problem, filtering hotels, in a different style. Keeping `Hotel` and `HotelType` in one package (`u00_model`) means the filtering code can change from module to module while the data it works on stays the same.

### Hotel as a POJO

`Hotel` is a plain Java object with three private fields:

| Field           | Type        | Meaning                                  |
| --------------- | ----------- | ---------------------------------------- |
| `pricePerNight` | `int`       | Price for one night, in whole currency units |
| `rating`        | `int`       | Numeric rating (the sample data uses 1 to 5) |
| `hotelType`     | `HotelType` | Category of the hotel                    |

```java
Hotel hotel = new Hotel(5000, 3, HotelType.FOUR_STAR);
hotel.getPricePerNight();   // 5000
```

The fields are private and are read through getters. The filtering lambdas in later modules access these private fields through the public getters exposed by `Hotel`.

`toString()` defines the format every demo prints:

```
Hotel [pricePerNight=2000, rating=2, hotelType=THREE_STAR]
```

### HotelType as an enum

An enum models a fixed set of values. `HotelType` has exactly three constants, so a hotel can never have a type outside that set.

```java
hotel.getHotelType() == HotelType.FIVE_STAR
```

Enum constants are single instances, so `==` is the correct comparison and is used throughout the filters. Printing a constant gives its name, for example `FIVE_STAR`.

### How later modules use this unit

| Member                       | Used in lambdas like                                         | Where                |
| ---------------------------- | ------------------------------------------------------------ | -------------------- |
| `getPricePerNight()`         | `hotel -> hotel.getPricePerNight() <= 2000`                  | Modules 01 to 07     |
| `getHotelType()`             | `hotel -> hotel.getHotelType() == HotelType.FIVE_STAR`       | Modules 01 to 07     |
| `getRating()`                | `hotel -> hotel.getRating() >= minRating` (captured variable) | Module 05            |
| `Hotel::getPricePerNight`    | Unbound instance method reference                            | Module 07            |
| `Hotel::new`                 | Constructor reference with a custom 3-argument interface     | Module 07            |

### Sample data

The model does not create any hotels itself. Each `HotelService` builds the same five hotels in its constructor:

| pricePerNight | rating | hotelType  |
| ------------- | ------ | ---------- |
| 2000          | 2      | THREE_STAR |
| 1000          | 1      | THREE_STAR |
| 10000         | 4      | FOUR_STAR  |
| 20000         | 5      | FIVE_STAR  |
| 5000          | 3      | FOUR_STAR  |

## Notes when reading the examples

- `rating` and `hotelType` are independent fields and nothing validates them against each other. The sample data includes `THREE_STAR` hotels with ratings of 1 and 2.
- `Hotel` has setters, but no demo calls them. In practice the hotels are treated as read-only.
- `Hotel` does not override `equals` or `hashCode`, so its equality behavior is inherited from `Object`. `SupplierDemo` uses `first != second` to compare references directly and verify that each `get()` returns a distinct instance.
- The getters return primitive `int`. With `Function<Hotel, Integer>` the value is boxed. `ToIntFunction<Hotel>` (module 06) avoids that.
- The Java files declare `package u00_model;`. Keep them in a matching `u00_model` package directory under the project's Java source root (`src/main/java`).

## Suggested study order

1. `HotelType.java`
2. `Hotel.java`
3. `u01_hardcoded_filtering/HotelService.java` to see how hotels are created and filtered
4. Continue with module 01
