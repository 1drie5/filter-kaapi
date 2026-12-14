package u07_map;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

/**
 * HashMap vs Hashtable
 *
 *                 HashMap         Hashtable
 *   null key      one allowed     NOT allowed
 *   null value    allowed         NOT allowed
 *   synchronized  no              yes (legacy synchronized methods)
 *   since         Java 1.2        Java 1.0 (legacy)
 *
 * For new code, prefer HashMap; use ConcurrentHashMap when concurrent access is required.
 */
public class HashMapVsHashtableDemo {

    public static void main(String[] args) {
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put(null, 1);          // null key: fine
        hashMap.put("Grace", null);    // null value: fine
        System.out.println("HashMap:   " + hashMap);

        Map<String, Integer> hashtable = new Hashtable<>();
        hashtable.put("Grace", 91);
        System.out.println("Hashtable: " + hashtable);

        try {
            hashtable.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("Hashtable null key:   NullPointerException");
        }

        try {
            hashtable.put("Rabia", null);
        } catch (NullPointerException e) {
            System.out.println("Hashtable null value: NullPointerException");
        }
    }
}