package u04_lambdas_and_functional_interfaces;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Use a lambda expression with Comparator (a built-in @FunctionalInterface).
public class ComparatorLambdaDemo {
    public static void main(String[] args) {
        // Wrapped in ArrayList because List.of(...) alone is immutable and throws
        // UnsupportedOperationException when sorted with Collections.sort.
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));

        System.out.println("Before sorting: " + numbers);

        // Comparator<Integer> has one new abstract method: int compare(Integer a, Integer b).
        // Returning b - a sorts descending (for extreme values, prefer Integer.compare(b, a) to avoid overflow).
        Collections.sort(numbers, (Integer a, Integer b) -> {
            return b - a;
        });

        System.out.println("After sorting (descending): " + numbers);
    }

    /*
     * Built-in @FunctionalInterface examples from the lecture:
     *
     * 1. Comparator<T>: int compare(T o1, T o2)
     *    (Also redeclares equals(Object), which is ignored because it comes from java.lang.Object.)
     *
     * 2. Runnable: void run()
     *    (Used with Thread in java-multithreading: new Thread(() -> System.out.println("hi")).start();)
     */
}