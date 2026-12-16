package u07_map;

import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/**
 * TreeMap: a Map that keeps its keys SORTED.
 *
 * - put / get / remove / containsKey: O(log n)
 * - natural ordering (Comparable) by default, or a Comparator you give
 * - "same key" means compareTo() / compare() returns 0, not equals()
 * - no null key with natural ordering (null values are allowed)
 */
public class TreeMapBasicsDemo {

    public static void main(String[] args) {
        // Natural ordering: keys come out sorted, whatever order you add them
        Map<String, Integer> marks = new TreeMap<>();
        marks.put("Rabia", 75);
        marks.put("Ahamed", 80);
        marks.put("Grace", 91);
        System.out.println("Sorted by key: " + marks);   // {Ahamed=80, Grace=91, Rabia=75}

        // A put() with an existing key replaces the value, like HashMap
        marks.put("Grace", 95);
        System.out.println("After update:  " + marks);   // {Ahamed=80, Grace=95, Rabia=75}

        // A Comparator changes the order: Z to A
        Map<String, Integer> reversed = new TreeMap<>(Collections.reverseOrder());
        reversed.putAll(marks);
        System.out.println("Z to A:        " + reversed);   // {Rabia=75, Grace=95, Ahamed=80}

        // The Comparator decides what "same key" means: these compare as 0, so it is ONE key
        Map<String, Integer> ignoreCase = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        ignoreCase.put("ahamed", 1);
        ignoreCase.put("AHAMED", 2);
        System.out.println("Ignore case:   " + ignoreCase);   // {ahamed=2}: first key kept, value replaced

        // null cannot be compared, so a null key is not allowed
        try {
            marks.put(null, 0);
        } catch (NullPointerException e) {
            System.out.println("TreeMap does not allow a null key");
        }
    }
}
