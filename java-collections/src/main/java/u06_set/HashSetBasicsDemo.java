package u06_set;

import java.util.HashSet;
import java.util.Set;

/**
 * HashSet: a Set stored in a hash table. It never holds duplicates.
 *
 * - add / remove / contains: O(1) on average
 * - no index, so there is no get(i)
 * - allows one null element
 * - NO promise about the order of the elements
 */
public class HashSetBasicsDemo {

    public static void main(String[] args) {
        Set<String> names = new HashSet<>();

        // add() returns true if the element was added, false if it was already there
        System.out.println("add Ahamed:       " + names.add("Ahamed"));
        names.add("Grace");
        names.add("Rabia");
        System.out.println("add Ahamed again: " + names.add("Ahamed"));   // false: duplicate ignored
        System.out.println("Set:            " + names);              // the order may differ
        System.out.println("size():         " + names.size());       // 3

        System.out.println("contains Grace: " + names.contains("Grace"));
        System.out.println("remove Rabia:   " + names.remove("Rabia"));   // true
        System.out.println("remove Zed:     " + names.remove("Zed"));     // false: not in the set

        // One null is allowed
        names.add(null);
        names.add(null);   // ignored: null is already in the set
        System.out.println("With null:      " + names);

        names.clear();
        System.out.println("isEmpty():      " + names.isEmpty());
    }
}
