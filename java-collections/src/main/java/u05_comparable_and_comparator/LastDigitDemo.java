package u05_comparable_and_comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Sort integers by their last digit instead of their value.
 * For a non-negative number, n % 10 is its last digit.
 */
public class LastDigitDemo {

    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(List.of(23, 41, 15, 38, 12));

        Collections.sort(numbers);   // natural ordering: by value
        System.out.println("By value:      " + numbers);

        numbers.sort((a, b) -> Integer.compare(a % 10, b % 10));   // custom ordering: by last digit
        System.out.println("By last digit: " + numbers);
    }
}
