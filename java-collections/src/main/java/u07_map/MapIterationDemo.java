package u07_map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * A Map is not Iterable, so you cannot loop over it directly.
 * Loop over one of its three views instead:
 *
 *   keySet()    the keys
 *   values()    the values
 *   entrySet()  the key-value pairs (Map.Entry)   <- usually the best choice
 *
 * HashMap does not guarantee iteration order.
 */
public class MapIterationDemo {

    public static void main(String[] args) {
        Map<String, Integer> marks = new HashMap<>();
        marks.put("Ahamed", 80);
        marks.put("Grace", 91);
        marks.put("Rabia", 75);
        marks.put("Jenifer", 88);

        // 1. keySet(): just the keys
        for (String name : marks.keySet()) {
            System.out.println("key:   " + name);
        }

        // 2. values(): just the values
        // Use Integer, not int: a map can hold null values, and unboxing null into int would crash
        for (Integer mark : marks.values()) {
            System.out.println("value: " + mark);
        }

        // 3. entrySet(): key and value together, with one lookup per pair
        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // 4. forEach() with a lambda: the shorter way
        marks.forEach((name, mark) -> System.out.println(name + " scored " + mark));

        // 5. An entry can change its value while you loop
        for (Map.Entry<String, Integer> entry : marks.entrySet()) {
            entry.setValue(entry.getValue() + 5);   // 5 grace marks for everyone
        }
        System.out.println("After +5:          " + marks);

        // 6. Iterator: the safe way to remove while looping
        Iterator<Map.Entry<String, Integer>> iterator = marks.entrySet().iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getValue() < 85) {
                iterator.remove();   // removes Rabia (80); Ahamed (85) is not below 85, so he stays
            }
        }
        System.out.println("After iterator.remove(): " + marks);

        // 7. removeIf() on a view: the shorter way
        marks.entrySet().removeIf(entry -> entry.getKey().startsWith("J"));   // removes Jenifer
        System.out.println("After removeIf():        " + marks);

        // Changing the map itself while looping causes ConcurrentModificationException
        try {
            for (String name : marks.keySet()) {
                marks.put(name + "2", 0);   // adds a new key during the loop
            }
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("put() during loop: ConcurrentModificationException");
        }
    }
}
