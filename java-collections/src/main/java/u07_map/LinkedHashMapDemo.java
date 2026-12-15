package u07_map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * LinkedHashMap: a HashMap that also remembers INSERTION ORDER.
 * It uses a little more memory than HashMap, because it keeps a linked list too.
 *
 * - put / get / remove: O(1) on average (same as HashMap)
 * - iteration: O(n), in insertion order
 */
public class LinkedHashMapDemo {

    public static void main(String[] args) {
        Map<String, Integer> hash = new HashMap<>();
        Map<String, Integer> linked = new LinkedHashMap<>();

        String[] names = {"Rabia", "Ahamed", "Grace", "Jenifer"};
        int mark = 70;
        for (String name : names) {
            hash.put(name, mark);
            linked.put(name, mark);
            mark += 5;
        }
        System.out.println("HashMap:       " + hash);     // the order may differ
        System.out.println("LinkedHashMap: " + linked);   // always the insertion order

        // Updating a key that is already there does not change its place
        linked.put("Ahamed", 99);
        System.out.println("After update Ahamed: " + linked);

        // Removed and added again: it goes to the end
        linked.remove("Rabia");
        linked.put("Rabia", 60);
        System.out.println("Rabia re-added:      " + linked);

        // Optional: access order (true) moves a key to the end each time it is used.
        // Overriding removeEldestEntry() on this kind of map makes a fixed-size LRU cache.
        Map<String, Integer> recent = new LinkedHashMap<>(16, 0.75f, true);
        recent.put("A", 1);
        recent.put("B", 2);
        recent.put("C", 3);
        recent.get("A");   // A was just used, so it moves to the end
        System.out.println("Access order:        " + recent);   // {B=2, C=3, A=1}
    }
}
