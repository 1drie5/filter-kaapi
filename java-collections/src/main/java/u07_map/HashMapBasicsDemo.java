package u07_map;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap: a Map stored in a hash table. It holds key -> value pairs.
 *
 * - put / get / remove / containsKey: O(1) on average
 * - keys are unique; values can repeat
 * - allows one null key and many null values
 * - NO promise about the order of the entries
 */
public class HashMapBasicsDemo {

    public static void main(String[] args) {
        Map<String, Integer> marks = new HashMap<>();

        // put() adds or replaces a pair. It returns the previous value,
        // or null if there was no previous mapping or its value was null.
        System.out.println("put Ahamed 80:  " + marks.put("Ahamed", 80));   // null: new key
        marks.put("Grace", 91);
        marks.put("Rabia", 75);
        System.out.println("put Ahamed 95:  " + marks.put("Ahamed", 95));   // 80: old value replaced
        System.out.println("Map:            " + marks);                    // the order may differ
        System.out.println("size():         " + marks.size());             // 3

        // Reading
        System.out.println("get Grace:      " + marks.get("Grace"));       // 91
        System.out.println("get Nadia:      " + marks.get("Nadia"));       // null: no such key
        System.out.println("getOrDefault:   " + marks.getOrDefault("Nadia", 0));   // 0: the fallback value

        // Searching
        System.out.println("containsKey Grace:  " + marks.containsKey("Grace"));   // true
        System.out.println("containsValue 75:   " + marks.containsValue(75));      // true (slower: checks every value)

        // putIfAbsent() adds the value if the key is missing OR currently mapped to null
        marks.putIfAbsent("Grace", 0);    // ignored: Grace already has 91
        marks.putIfAbsent("Jenifer", 88);
        System.out.println("After putIfAbsent:  " + marks);

        // putAll() copies every pair from another map (the Map version of addAll).
        // If a key already exists, the incoming value replaces the old one.
        Map<String, Integer> extraMarks = Map.of("Liam", 82, "Grace", 99);
        marks.putAll(extraMarks);   // adds Liam (82) and updates Grace to 99
        System.out.println("After putAll:       " + marks);

        // Removing
        System.out.println("remove Rabia:   " + marks.remove("Rabia"));    // 75: the removed value
        System.out.println("remove Nadia:   " + marks.remove("Nadia"));    // null: not in the map

        // One null key is allowed, and values can be null too
        marks.put(null, 50);
        marks.put("Ghost", null);
        System.out.println("get null key:   " + marks.get(null));          // 50
        System.out.println("get Ghost:      " + marks.get("Ghost"));       // null: the value IS null
        System.out.println("containsKey Ghost: " + marks.containsKey("Ghost"));   // true: this tells them apart

        marks.clear();
        System.out.println("isEmpty():      " + marks.isEmpty());          // true
    }
}