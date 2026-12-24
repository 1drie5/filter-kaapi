package u06_builtin_functional_interfaces;

import u00_model.Hotel;
import u00_model.HotelType;

import java.util.function.Supplier;

// Demonstrate Supplier<T> for on-demand value generation and lazy evaluation.
public class SupplierDemo {
    public static void main(String[] args) {
        // 1. Basic Supplier<T>: takes no input, produces a value on each get() call
        Supplier<Double> randomValue = () -> Math.random();
        System.out.println("Random value 1: " + randomValue.get());
        System.out.println("Random value 2: " + randomValue.get());

        // 2. Factory-style Supplier creating a fresh object each time get() is invoked
        Supplier<Hotel> defaultHotelSupplier = () -> new Hotel(1500, 3, HotelType.THREE_STAR);
        Hotel first = defaultHotelSupplier.get();
        Hotel second = defaultHotelSupplier.get();
        System.out.println("\nSupplied hotel: " + first);
        System.out.println("Distinct instances on each get(): " + (first != second));

        // 3. Lazy evaluation: the lambda only runs if the condition actually needs the value
        System.out.println("\nLazy logging with Supplier:");
        logIfEnabled(false, () -> {
            System.out.println("  (This line will NOT run because logging is disabled)");
            return "Expensive debug payload";
        });
        logIfEnabled(true, () -> {
            System.out.println("  Computing log message...");
            return "Application started";
        });
    }

    private static void logIfEnabled(boolean enabled, Supplier<String> messageSupplier) {
        if (enabled) {
            System.out.println("[LOG] " + messageSupplier.get());
        }
    }

    /*
     * Supplier<T>:
     * - Single abstract method: T get()
     * - Takes no parameters and returns a result of type T.
     * - Common uses: lazy evaluation (logging, Optional.orElseGet), factories, and value generators.
     */
}