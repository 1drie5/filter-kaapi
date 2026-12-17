package u07_map;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/**
 * NavigableMap: a SortedMap that can also find the CLOSEST key.
 *
 *   lowerKey(k)    greatest key LESS than k
 *   floorKey(k)    greatest key LESS than or EQUAL to k
 *   ceilingKey(k)  smallest key GREATER than or EQUAL to k
 *   higherKey(k)   smallest key GREATER than k
 *   pollFirstEntry() / pollLastEntry()   remove and return the first / last entry
 *
 * If there is no such key, these methods return null
 * (they do not throw NoSuchElementException).
 *
 * headMap(), tailMap(), subMap() and descendingMap() return live VIEWS,
 * not copies: a change in the view shows up in the map, and the other way round.
 *
 * Complexity in TreeMap:
 * - lowerKey / floorKey / ceilingKey / higherKey: O(log n)
 * - pollFirstEntry / pollLastEntry: O(log n)
 */
public class NavigableMapMethodsDemo {

    public static void main(String[] args) {
        NavigableMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");
        map.put(50, "E");

        System.out.println("lowerKey(30):    " + map.lowerKey(30));     // 20
        System.out.println("floorKey(30):    " + map.floorKey(30));     // 30
        System.out.println("floorKey(25):    " + map.floorKey(25));     // 20
        System.out.println("ceilingKey(25):  " + map.ceilingKey(25));   // 30
        System.out.println("ceilingKey(30):  " + map.ceilingKey(30));   // 30
        System.out.println("higherKey(30):   " + map.higherKey(30));    // 40

        // The Entry versions give the key AND the value
        Map.Entry<Integer, String> entry = map.floorEntry(25);
        System.out.println("floorEntry(25):  " + entry.getKey() + " = " + entry.getValue());   // 20 = B

        // No match: null, not an exception
        System.out.println("lowerKey(10):    " + map.lowerKey(10));     // null: nothing is smaller
        System.out.println("higherKey(50):   " + map.higherKey(50));    // null: nothing is larger

        // You choose whether the end key is included
        System.out.println("headMap(30, true):          " + map.headMap(30, true));           // {10=A, 20=B, 30=C}
        System.out.println("tailMap(30, false):         " + map.tailMap(30, false));          // {40=D, 50=E}
        System.out.println("subMap(20, true, 40, true): " + map.subMap(20, true, 40, true));  // {20=B, 30=C, 40=D}

        System.out.println("descendingMap(): " + map.descendingMap());   // {50=E, 40=D, 30=C, 20=B, 10=A}

        // pollFirstEntry() and pollLastEntry() remove and return the first / last entry
        System.out.println("pollFirstEntry(): " + map.pollFirstEntry());   // 10=A
        System.out.println("pollLastEntry():  " + map.pollLastEntry());    // 50=E
        System.out.println("Map now:          " + map);                   // {20=B, 30=C, 40=D}

        // On an empty map they return null
        NavigableMap<Integer, String> empty = new TreeMap<>();
        System.out.println("empty.pollFirstEntry(): " + empty.pollFirstEntry());   // null
    }
}
