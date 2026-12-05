package u05_comparable_and_comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Sort strings by their length instead of alphabetically.
 */
public class StringLengthDemo {

    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("pineapple", "banana", "kiwi", "pomegranate", "apple", "fig"));

        Collections.sort(words);   // natural ordering: alphabetical
        System.out.println("Alphabetical: " + words);

        words.sort((a, b) -> Integer.compare(a.length(), b.length()));   // custom ordering: by length
        System.out.println("By length:    " + words);
    }
}
