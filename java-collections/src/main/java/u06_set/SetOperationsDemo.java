package u06_set;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Math-style set operations.
 *
 * addAll(), retainAll(), and removeAll() modify the set
 * they are called on, so we perform them on copies.
 *
 * containsAll() only checks whether all elements are present.
 *
 *   union         addAll()
 *   intersection  retainAll()
 *   difference    removeAll()
 *   subset        containsAll()   (a.containsAll(b): is b a subset of a?)
 *
 * HashSet does not guarantee iteration order.
 */
public class SetOperationsDemo {

    public static void main(String[] args) {
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4));
        Set<Integer> b = new HashSet<>(List.of(3, 4, 5, 6));

        Set<Integer> union = new HashSet<>(a);
        union.addAll(b);                // everything in a or b
        System.out.println("Union:        " + union);

        Set<Integer> intersection = new HashSet<>(a);
        intersection.retainAll(b);      // only what is in both
        System.out.println("Intersection: " + intersection);

        Set<Integer> difference = new HashSet<>(a);
        difference.removeAll(b);        // in a, but not in b
        System.out.println("Difference:   " + difference);

        System.out.println("a contains all of {3, 4}: " + a.containsAll(Set.of(3, 4)));   // true
        System.out.println("a contains all of b:      " + a.containsAll(b));              // false
        System.out.println("a is unchanged:           " + a);
    }
}
