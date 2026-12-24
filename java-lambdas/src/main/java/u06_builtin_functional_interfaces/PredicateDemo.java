package u06_builtin_functional_interfaces;

import u00_model.Hotel;
import u00_model.HotelType;

import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

// Demonstrate Predicate<T>, predicate chaining (and, or, negate), and BiPredicate<T, U>.
public class PredicateDemo {
    public static void main(String[] args) {
        HotelServiceWithPredicate hotelService = new HotelServiceWithPredicate();

        Predicate<Hotel> isUpTo2000 = hotel -> hotel.getPricePerNight() <= 2000;
        Predicate<Hotel> isUpTo5000 = hotel -> hotel.getPricePerNight() <= 5000;
        Predicate<Hotel> isFiveStar = hotel -> hotel.getHotelType() == HotelType.FIVE_STAR;
        Predicate<Hotel> isFourOrFiveStar = hotel ->
                hotel.getHotelType() == HotelType.FOUR_STAR || hotel.getHotelType() == HotelType.FIVE_STAR;

        // 1. Predicate chaining with and(...)
        List<Hotel> affordableHighEnd = hotelService.filterHotels(isUpTo5000.and(isFourOrFiveStar));
        System.out.println("Hotels priced <= 5000 AND (4-star or 5-star):");
        for (Hotel hotel : affordableHighEnd) {
            System.out.println(hotel);
        }

        // 2. Predicate chaining with or(...)
        List<Hotel> budgetOrLuxury = hotelService.filterHotels(isUpTo2000.or(isFiveStar));
        System.out.println("\nHotels priced <= 2000 OR 5-star:");
        for (Hotel hotel : budgetOrLuxury) {
            System.out.println(hotel);
        }

        // 3. Negating a predicate with negate()
        List<Hotel> nonFiveStar = hotelService.filterHotels(isFiveStar.negate());
        System.out.println("\nNon-5-star hotels count: " + nonFiveStar.size());

        // 4. Standalone Predicate<Integer> example
        Predicate<Integer> isDivisibleBy2 = n -> n % 2 == 0;
        Predicate<Integer> isDivisibleBy3 = n -> n % 3 == 0;

        System.out.println("\n6 divisible by 2 AND 3: " + isDivisibleBy2.and(isDivisibleBy3).test(6));
        System.out.println("4 divisible by 2 OR 3: " + isDivisibleBy2.or(isDivisibleBy3).test(4));
        System.out.println("6 NOT divisible by 2: " + isDivisibleBy2.negate().test(6));

        // 5. BiPredicate<T, U>: evaluates a boolean condition on two inputs
        BiPredicate<Hotel, Integer> isWithinBudget = (hotel, budget) -> hotel.getPricePerNight() <= budget;
        Hotel sampleHotel = new Hotel(5000, 3, HotelType.FOUR_STAR);
        System.out.println("\nSample hotel within 6000 budget: " + isWithinBudget.test(sampleHotel, 6000));
        System.out.println("Sample hotel within 4000 budget: " + isWithinBudget.test(sampleHotel, 4000));
    }

    /*
     * Predicate<T>:
     * - Single abstract method: boolean test(T t)
     * - Default methods for composition: and(other), or(other), negate()
     * - Static helpers: Predicate.isEqual(targetRef); Predicate.not(predicate) since Java 11
     * - BiPredicate<T, U>: boolean test(T t, U u)
     */
}