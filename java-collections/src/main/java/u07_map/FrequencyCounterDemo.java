package u07_map;

import java.util.HashMap;
import java.util.Map;

/**
 * Frequency counter: count how many times each item appears.
 * The item is the KEY and its count is the VALUE.
 *
 * - Time: O(n) on average | Space: O(k), where k is the number of unique items
 */
public class FrequencyCounterDemo {

    public static void main(String[] args) {
        String[] words = {"java", "map", "java", "set", "map", "java"};

        // Way 1: getOrDefault()
        Map<String, Integer> count = new HashMap<>();
        for (String word : words) {
            count.put(word, count.getOrDefault(word, 0) + 1);   // not seen yet? start from 0
        }
        System.out.println("Way 1: " + count);   // java=3, map=2, set=1 (order may differ)

        // Way 2: merge() - shorter. If the key is new, it stores 1; otherwise it adds 1.
        Map<String, Integer> count2 = new HashMap<>();
        for (String word : words) {
            count2.merge(word, 1, Integer::sum);
        }
        System.out.println("Way 2: " + count2);

        // Counting characters works the same way
        Map<Character, Integer> letters = new HashMap<>();
        for (char c : "banana".toCharArray()) {
            letters.put(c, letters.getOrDefault(c, 0) + 1);
        }
        System.out.println("banana: " + letters);   // a=3, b=1, n=2 (order may differ)
    }
}
