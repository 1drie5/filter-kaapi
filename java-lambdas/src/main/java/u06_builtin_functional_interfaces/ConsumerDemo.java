package u06_builtin_functional_interfaces;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

// Demonstrate Consumer<T>, chaining with andThen(...), List.forEach, and BiConsumer<T, U>.
public class ConsumerDemo {
    public static void main(String[] args) {
        // 1. Basic Consumer<T>: takes one input, performs an action, returns void
        Consumer<Integer> printNumber = n -> System.out.println("Number: " + n);
        printNumber.accept(42);

        // 2. Passing a Consumer to Iterable.forEach(...)
        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        System.out.println("\nIterating with List.forEach:");
        numbers.forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 3. Chaining Consumers with andThen(...): runs first, then second on the same input
        Consumer<String> printUpper = s -> System.out.print(s.toUpperCase());
        Consumer<String> printLength = s -> System.out.println(" (length = " + s.length() + ")");
        Consumer<String> combined = printUpper.andThen(printLength);

        System.out.println("\nChained Consumer (andThen):");
        combined.accept("java");
        combined.accept("lambdas");

        // 4. BiConsumer<T, U>: takes two inputs, returns void (also used by Map.forEach)
        BiConsumer<String, Integer> printTariff = (label, price) ->
                System.out.println(label + " -> Rs. " + price);

        System.out.println("\nBiConsumer:");
        printTariff.accept("Standard Room", 2000);
        printTariff.accept("Luxury Suite", 20000);
    }

    /*
     * Consumer<T>:
     * - Single abstract method: void accept(T t)
     * - Used when you want side effects (printing, logging, saving) without returning a value.
     * - Default method: andThen(after) runs this consumer followed by after.
     * - BiConsumer<T, U>: void accept(T t, U u) (commonly used with Map.forEach).
     */
}