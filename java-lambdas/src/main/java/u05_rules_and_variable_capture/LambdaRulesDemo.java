package u05_rules_and_variable_capture;

import u00_model.Hotel;
import u00_model.HotelType;
import u02_passing_functions_without_lambdas.FilteringCondition;
import u02_passing_functions_without_lambdas.HotelService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Simplify lambda syntax step by step and cover 0-, 1-, and 2-parameter forms.
public class LambdaRulesDemo {
    public static void main(String[] args) {
        HotelService hotelService = new HotelService();

        // 1. Full syntax (same as u04)
        List<Hotel> fullSyntax = hotelService.filterHotels((Hotel hotel) -> {
            return hotel.getPricePerNight() <= 2000;
        });

        // 2. Omit parameter type (compiler infers Hotel from FilteringCondition.test)
        List<Hotel> inferredType = hotelService.filterHotels((hotel) -> {
            return hotel.getPricePerNight() <= 2000;
        });

        // 3. Omit parentheses when there is exactly one inferred-type parameter
        List<Hotel> noParens = hotelService.filterHotels(hotel -> {
            return hotel.getPricePerNight() <= 2000;
        });

        // 4. Expression body: omit { }, return, and ; for a single expression
        List<Hotel> expressionBody = hotelService.filterHotels(hotel -> hotel.getPricePerNight() <= 2000);

        System.out.println("Step 1 (full syntax) count: " + fullSyntax.size());
        System.out.println("Step 2 (type inferred) count: " + inferredType.size());
        System.out.println("Step 3 (no parentheses) count: " + noParens.size());
        System.out.println("Step 4 (expression body) - Hotels priced <= 2000:");
        for (Hotel hotel : expressionBody) {
            System.out.println(hotel);
        }

        // 5. Multiple statements require a block body; value-returning block bodies use return.
        List<Hotel> midRangeHotels = hotelService.filterHotels(hotel -> {
            int price = hotel.getPricePerNight();
            return price >= 2000 && price <= 10000;
        });
        System.out.println("\nHotels priced between 2000 and 10000 (inclusive):");
        for (Hotel hotel : midRangeHotels) {
            System.out.println(hotel);
        }

        // 6. Store a lambda in a functional interface variable and pass it around
        FilteringCondition isFiveStar = hotel -> hotel.getHotelType() == HotelType.FIVE_STAR;
        List<Hotel> fiveStarHotels = hotelService.filterHotels(isFiveStar);
        System.out.println("\n5-star hotels:");
        for (Hotel hotel : fiveStarHotels) {
            System.out.println(hotel);
        }

        // 7. Two parameters: parentheses are required even when types are inferred
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        // Same descending sort as u04, using Integer.compare to avoid overflow
        Collections.sort(numbers, (a, b) -> Integer.compare(b, a));
        System.out.println("\nSorted descending: " + numbers);

        // 8. Zero parameters: empty parentheses () are required; void single statement needs no { }
        Runnable task = () -> System.out.println("\nZero-parameter lambda executed.");
        task.run();
    }

    /*
     * Lambda Syntax Rules Summary:
     *
     * - Parentheses ():
     *   - Optional only for a single parameter with an inferred type: x -> ...
     *   - Required for 0 parameters: () -> ...
     *   - Required for 2+ parameters: (a, b) -> ...
     *   - Required whenever parameter types (or var in Java 11+) are written: (Hotel h) -> ...
     *
     * - Parameter types:
     *   - Either specify types (or var) on ALL parameters, or omit them on ALL parameters.
     *   - Mixing is a compile error (e.g., (Integer a, b) or (var a, Integer b)).
     *
     * - Braces { } and return:
     *   - Single expression (non-void): omit { }, return, and ;  ->  h -> h.getRating() >= 4
     *   - Single statement (void): omit { } and trailing ;        ->  () -> System.out.println("hi")
     *   - A block-bodied lambda that returns a value must use return and ;
     *
     * - Checked exceptions:
     *   - A lambda cannot throw a checked exception unless the functional interface method declares it.
     */
}