package u07_method_references;

import u00_model.Hotel;
import u00_model.HotelType;
import u06_builtin_functional_interfaces.HotelServiceWithPredicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.Predicate;

// Demonstrate static, bound-instance, and unbound-instance method references.
public class MethodReferencesDemo {
    public static void main(String[] args) {
        HotelServiceWithPredicate hotelService = new HotelServiceWithPredicate();

        // 1. Static method reference: ClassName::staticMethod
        // Lambda equivalent: s -> Integer.parseInt(s)
        Function<String, Integer> parseInt = Integer::parseInt;
        // Lambda equivalent: (a, b) -> Integer.max(a, b)
        IntBinaryOperator max = Integer::max;

        System.out.println("Static method references:");
        System.out.println("  Integer::parseInt(\"42\") = " + parseInt.apply("42"));
        System.out.println("  Integer::max(15, 25)    = " + max.applyAsInt(15, 25));

        // Custom static helper: hotel -> MethodReferencesDemo.isFiveStar(hotel)
        Predicate<Hotel> fiveStarPredicate = MethodReferencesDemo::isFiveStar;
        List<Hotel> fiveStarHotels = hotelService.filterHotels(fiveStarPredicate);
        System.out.println("\n5-star hotels (static method reference):");
        // 2a. Bound instance method reference: System.out::println -> h -> System.out.println(h)
        fiveStarHotels.forEach(System.out::println);

        // 2b. Bound instance method reference on a specific object: instance::method
        // Lambda equivalent: hotel -> budget2000.isWithinBudget(hotel)
        BudgetChecker budget2000 = new BudgetChecker(2000);
        List<Hotel> hotelsUpTo2000 = hotelService.filterHotels(budget2000::isWithinBudget);
        System.out.println("\nHotels priced <= 2000 (bound instance reference):");
        hotelsUpTo2000.forEach(System.out::println);

        // 3. Unbound instance method reference: ClassName::instanceMethod
        // The first parameter becomes the target object on which the method is called.

        // Single-parameter case: hotel -> hotel.getPricePerNight()
        Function<Hotel, Integer> getPrice = Hotel::getPricePerNight;
        Hotel sampleHotel = new Hotel(5000, 3, HotelType.FOUR_STAR);
        System.out.println("\nUnbound instance references:");
        System.out.println("  Hotel::getPricePerNight -> " + getPrice.apply(sampleHotel));

        // Two-parameter case: (text, prefix) -> text.startsWith(prefix)
        BiPredicate<String, String> startsWith = String::startsWith;
        System.out.println("  String::startsWith(\"filter-kaapi\", \"filter\") -> "
                + startsWith.test("filter-kaapi", "filter"));

        // Two-parameter Comparator: (a, b) -> a.compareToIgnoreCase(b)
        List<String> hotelBrands = new ArrayList<>(List.of("taj", "Oberoi", "itc", "Marriott"));
        hotelBrands.sort(String::compareToIgnoreCase);
        System.out.println("  Sorted brands (String::compareToIgnoreCase): " + hotelBrands);
    }

    private static boolean isFiveStar(Hotel hotel) {
        return hotel.getHotelType() == HotelType.FIVE_STAR;
    }

    private static class BudgetChecker {
        private final int maxBudget;

        BudgetChecker(int maxBudget) {
            this.maxBudget = maxBudget;
        }

        boolean isWithinBudget(Hotel hotel) {
            return hotel.getPricePerNight() <= maxBudget;
        }
    }

    /*
     * Method Reference Types (shorthand when a lambda only delegates to an existing method):
     *
     * 1. Static method:                ClassName::staticMethod        (args) -> ClassName.staticMethod(args)
     * 2. Bound instance method:        instance::instanceMethod       (args) -> instance.instanceMethod(args)
     * 3. Unbound instance method:      ClassName::instanceMethod      (obj, args) -> obj.instanceMethod(args)
     * 4. Constructor (see next demo):  ClassName::new                 (args) -> new ClassName(args)
     *
     * When to stay with a lambda:
     * - If you need extra logic or argument transformation (e.g., h -> h.getPricePerNight() <= 2000),
     *   a method reference cannot express it directly - keep the lambda.
     */
}