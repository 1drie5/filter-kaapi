package u07_map;

import java.util.NoSuchElementException;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * SortedMap: a Map whose keys are kept in sorted order.
 *
 *   firstKey(), lastKey()   smallest / largest key
 *   headMap(to)             entries with keys LESS than to
 *   tailMap(from)           entries with keys GREATER THAN OR EQUAL to from
 *   subMap(from, to)        from is included, to is NOT included
 *
 * Complexity in TreeMap (SortedMap itself makes no promise):
 * - firstKey / lastKey: O(log n)
 * - headMap / tailMap / subMap: O(1) to create the view (no copying)
 * - get / put / firstKey / lastKey on a view: O(log n)
 */
public class SortedMapMethodsDemo {

    public static void main(String[] args) {
        SortedMap<Integer, String> map = new TreeMap<>();
        map.put(30, "C");
        map.put(10, "A");
        map.put(50, "E");
        map.put(20, "B");
        map.put(40, "D");
        System.out.println("Map:              " + map);                  // {10=A, 20=B, 30=C, 40=D, 50=E}

        System.out.println("firstKey():       " + map.firstKey());       // 10
        System.out.println("lastKey():        " + map.lastKey());        // 50
        System.out.println("headMap(30):      " + map.headMap(30));      // {10=A, 20=B}
        System.out.println("tailMap(30):      " + map.tailMap(30));      // {30=C, 40=D, 50=E}
        System.out.println("subMap(20, 40):   " + map.subMap(20, 40));   // {20=B, 30=C}
        System.out.println("comparator():     " + map.comparator());     // null means natural ordering

        // These are VIEWS of the original map, not copies
        SortedMap<Integer, String> head = map.headMap(30);
        map.put(5, "Z");
        System.out.println("head after put(5): " + head);                // {5=Z, 10=A, 20=B}

        // A view only accepts keys inside its range
        try {
            head.put(35, "X");
        } catch (IllegalArgumentException e) {
            System.out.println("head.put(35): IllegalArgumentException");
        }

        // firstKey() and lastKey() throw an exception if the map is empty
        SortedMap<Integer, String> empty = new TreeMap<>();
        try {
            empty.firstKey();
        } catch (NoSuchElementException e) {
            System.out.println("empty.firstKey(): NoSuchElementException");
        }
    }
}
