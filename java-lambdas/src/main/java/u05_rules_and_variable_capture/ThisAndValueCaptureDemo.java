package u05_rules_and_variable_capture;

import u00_model.Hotel;
import u00_model.HotelType;
import u02_passing_functions_without_lambdas.FilteringCondition;
import u02_passing_functions_without_lambdas.HotelService;

import java.util.ArrayList;
import java.util.List;

// Contrast 'this' in lambdas vs. anonymous inner classes, and show effective finality.
public class ThisAndValueCaptureDemo {
    private int maxPrice = 5000;
    private static int staticChecks = 0;

    public static void main(String[] args) {
        ThisAndValueCaptureDemo demo = new ThisAndValueCaptureDemo();
        demo.demonstrateThis();
        demo.demonstrateVariableCapture();
    }

    public void demonstrateThis() {
        Hotel sampleHotel = new Hotel(1000, 1, HotelType.THREE_STAR);

        // Anonymous inner class creates its own scope and its own 'this'
        FilteringCondition anonymousCondition = new FilteringCondition() {
            private int maxPrice = 1000; // shadows ThisAndValueCaptureDemo.this.maxPrice

            @Override
            public boolean test(Hotel hotel) {
                System.out.println("  [Anonymous] this class = " + this.getClass().getName());
                System.out.println("  [Anonymous] this.maxPrice = " + this.maxPrice
                        + ", enclosing maxPrice = " + ThisAndValueCaptureDemo.this.maxPrice);
                return hotel.getPricePerNight() <= this.maxPrice;
            }
        };

        System.out.println("Anonymous inner class 'this':");
        anonymousCondition.test(sampleHotel);

        // A lambda is lexically scoped and does not introduce its own 'this'.
        // 'this' refers to the enclosing instance.
        // (Inside a static method like main, 'this' cannot be used in a lambda either.)
        FilteringCondition lambdaCondition = hotel -> {
            System.out.println("  [Lambda] this class = " + this.getClass().getName());
            System.out.println("  [Lambda] this.maxPrice = " + this.maxPrice);
            return hotel.getPricePerNight() <= this.maxPrice;
        };

        System.out.println("\nLambda 'this':");
        lambdaCondition.test(sampleHotel);
    }

    public void demonstrateVariableCapture() {
        HotelService hotelService = new HotelService();

        // 1. Explicitly final local variable
        final int minRating = 3;

        // 2. Effectively final local variable (no 'final' keyword, never reassigned)
        int localPriceCap = 5000;
        // localPriceCap = 10000; // Compile error: local variable must be final or effectively final

        List<Hotel> filtered = hotelService.filterHotels(
                hotel -> hotel.getRating() >= minRating && hotel.getPricePerNight() <= localPriceCap
        );
        System.out.println("\nCaptured final/effectively-final locals (rating >= 3, price <= 5000):");
        for (Hotel hotel : filtered) {
            System.out.println(hotel);
        }

        // 3. Effectively final reference to a mutable object (reference stays fixed; contents can change)
        // Note: shown only to illustrate the rule; avoid mutating external lists inside real predicates.
        List<String> matchedTypes = new ArrayList<>();
        hotelService.filterHotels(hotel -> {
            if (hotel.getRating() >= minRating) {
                matchedTypes.add(hotel.getHotelType().name());
                return true;
            }
            return false;
        });
        // matchedTypes = new ArrayList<>(); // Compile error: reassigning breaks effective finality
        System.out.println("\nMutated contents of captured list (rating >= 3): " + matchedTypes);

        // 4. Instance and static fields can be read or updated; they need not be effectively final.
        this.maxPrice = 5000;
        staticChecks = 0;

        FilteringCondition dynamicPriceFilter = hotel -> {
            staticChecks++;
            return hotel.getPricePerNight() <= this.maxPrice;
        };

        List<Hotel> firstRun = hotelService.filterHotels(dynamicPriceFilter);
        System.out.println("\nInstance field maxPrice = " + this.maxPrice
                + " -> matched " + firstRun.size() + " hotels (staticChecks = " + staticChecks + ")");

        this.maxPrice = 10000;
        List<Hotel> secondRun = hotelService.filterHotels(dynamicPriceFilter);
        System.out.println("Instance field maxPrice = " + this.maxPrice
                + " -> matched " + secondRun.size() + " hotels (staticChecks = " + staticChecks + ")");
    }

    /*
     * 'this' and Shadowing:
     * - Anonymous inner class: 'this' is the anonymous object. Its fields can shadow
     *   fields of the enclosing instance (as demonstrated by maxPrice).
     * - Lambda expression: 'this' refers to the enclosing instance; a lambda does not
     *   create a new 'this' context.
     * - Local variables: a lambda parameter or local cannot reuse the name of a local
     *   variable in the enclosing method (compile error). An anonymous class method can.
     *
     * Why captured local variables must be final or effectively final:
     * - A lambda may outlive the method in which it was created.
     * - It captures the local variable's value (a reference value for objects).
     * - The effectively-final rule keeps the captured local binding stable.
     * - This does NOT make captured mutable objects or shared state thread-safe.
     * - Instance and static fields are not subject to this restriction;
     *   lambdas access their current values through the enclosing instance or class.
     */
}