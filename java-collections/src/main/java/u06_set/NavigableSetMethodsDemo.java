package u06_set;

import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;

/**
 * NavigableSet: a SortedSet that can also find the CLOSEST element.
 *
 *   lower(e)    greatest element LESS than e
 *   floor(e)    greatest element LESS than or EQUAL to e
 *   ceiling(e)  smallest element GREATER than or EQUAL to e
 *   higher(e)   smallest element GREATER than e
 *   pollFirst() remove and return the smallest element
 *   pollLast()  remove and return the largest element
 *
 * If there is no such element, these methods return null
 * (they do not throw NoSuchElementException).
 */
public class NavigableSetMethodsDemo {

    public static void main(String[] args) {
        NavigableSet<Integer> set = new TreeSet<>(List.of(10, 20, 30, 40, 50));

        System.out.println("lower(30):    " + set.lower(30));     // 20
        System.out.println("floor(30):    " + set.floor(30));     // 30
        System.out.println("floor(25):    " + set.floor(25));     // 20
        System.out.println("ceiling(25):  " + set.ceiling(25));   // 30
        System.out.println("ceiling(30):  " + set.ceiling(30));   // 30
        System.out.println("higher(30):   " + set.higher(30));    // 40

        // No match: null, not an exception
        System.out.println("lower(10):    " + set.lower(10));     // null: nothing is smaller
        System.out.println("higher(50):   " + set.higher(50));    // null: nothing is larger

        // You choose whether the end value is included
        System.out.println("headSet(30, true):          " + set.headSet(30, true));             // [10, 20, 30]
        System.out.println("tailSet(30, false):         " + set.tailSet(30, false));            // [40, 50]
        System.out.println("subSet(20, true, 40, true): " + set.subSet(20, true, 40, true));    // [20, 30, 40]

        System.out.println("descendingSet(): " + set.descendingSet());   // [50, 40, 30, 20, 10]

        // pollFirst() and pollLast() remove and return the smallest / largest
        System.out.println("pollFirst():  " + set.pollFirst());   // 10
        System.out.println("pollLast():   " + set.pollLast());    // 50
        System.out.println("Set now:      " + set);              // [20, 30, 40]

        // On an empty set they return null
        NavigableSet<Integer> empty = new TreeSet<>();
        System.out.println("empty.pollFirst(): " + empty.pollFirst());   // null
    }
}
