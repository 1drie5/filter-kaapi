package u06_set;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * TreeSet: a Set that keeps its elements SORTED.
 *
 * - add / remove / contains: O(log n)
 * - natural ordering (Comparable) by default, or a Comparator you give
 * - "duplicate" means compareTo() / compare() returns 0, not equals()
 * - no null with natural ordering
 */
public class TreeSetBasicsDemo {

    public static void main(String[] args) {
        // Natural ordering; the duplicate 3 is ignored
        Set<Integer> numbers = new TreeSet<>(List.of(5, 1, 8, 3, 3));
        System.out.println("Numbers:      " + numbers);   // [1, 3, 5, 8]

        Set<String> names = new TreeSet<>(List.of("Rabia", "Ahamed", "Grace"));
        System.out.println("Names:        " + names);     // [Ahamed, Grace, Rabia]

        // A Comparator changes the order: Z to A
        Set<String> reversed = new TreeSet<>(Collections.reverseOrder());
        reversed.addAll(names);
        System.out.println("Z to A:       " + reversed);  // [Rabia, Grace, Ahamed]

        // The Comparator decides what a duplicate is: these three compare as 0, so only the first is kept
        Set<String> ignoreCase = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        ignoreCase.add("ahamed");
        ignoreCase.add("AhAmEd");
        ignoreCase.add("AHAMED");
        System.out.println("Ignore case:  " + ignoreCase);    // [ahamed]: the first one added stays

        // null cannot be compared
        try {
            names.add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet does not allow null");
        }
    }
}
