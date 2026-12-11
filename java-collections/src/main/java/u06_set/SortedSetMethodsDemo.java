package u06_set;

import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

/**
 * SortedSet: a Set whose elements are kept in sorted order.
 *
 *   first(), last()     smallest / largest element
 *   headSet(to)         elements LESS than to
 *   tailSet(from)       elements GREATER THAN OR EQUAL to from
 *   subSet(from, to)    from is included, to is NOT included
 *
 * Because the elements are sorted, a for-each loop (or an Iterator)
 * visits them in that order.
 */
public class SortedSetMethodsDemo {

    public static void main(String[] args) {
        // Added in random order, but stored sorted
        SortedSet<Integer> set = new TreeSet<>(List.of(30, 10, 50, 20, 40));

        // A for-each loop follows the set's ordering
        for (int x : set) {
            System.out.print(x + " ");
        }
        System.out.println();                                                // 10 20 30 40 50

        System.out.println("first():         " + set.first());              // 10
        System.out.println("last():          " + set.last());               // 50
        System.out.println("headSet(30):     " + set.headSet(30));          // [10, 20]
        System.out.println("tailSet(30):     " + set.tailSet(30));          // [30, 40, 50]
        System.out.println("subSet(20, 40):  " + set.subSet(20, 40));       // [20, 30]
        System.out.println("comparator():    " + set.comparator());         // null means natural ordering

        // These are VIEWS of the original set, not copies
        SortedSet<Integer> head = set.headSet(30);
        set.add(5);
        System.out.println("head after set.add(5): " + head);               // [5, 10, 20]

        // A view only accepts values inside its range
        try {
            head.add(35);
        } catch (IllegalArgumentException e) {
            System.out.println("head.add(35): IllegalArgumentException");
        }

        // first() and last() throw an exception if the set is empty
        SortedSet<Integer> empty = new TreeSet<>();
        try {
            empty.first();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("empty.first(): NoSuchElementException");
        }
    }
}
