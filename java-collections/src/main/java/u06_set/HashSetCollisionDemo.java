package u06_set;

import java.util.HashSet;
import java.util.Set;

/**
 * Collision: two DIFFERENT objects have the SAME hash code.
 *
 *   hashCode() -> helps determine the bucket (the "box") where the object is stored
 *   equals()   -> decides if two objects in the same bucket are really the same
 *
 * So a collision does not break a HashSet. Both objects are kept.
 */
public class HashSetCollisionDemo {

    public static void main(String[] args) {
        // "Aa" and "BB" are different Strings, but they have the same hash code
        System.out.println("\"Aa\".hashCode():  " + "Aa".hashCode());      // 2112
        System.out.println("\"BB\".hashCode():  " + "BB".hashCode());      // 2112
        System.out.println("\"Aa\".equals(\"BB\"): " + "Aa".equals("BB")); // false: different Strings

        Set<String> set = new HashSet<>();
        System.out.println("add Aa:       " + set.add("Aa"));        // true
        System.out.println("add BB:       " + set.add("BB"));        // true: same bucket, but equals() says different
        System.out.println("add Aa again: " + set.add("Aa"));        // false: equals() says duplicate

        System.out.println("size():       " + set.size());           // 2: both are kept
        System.out.println("contains BB:  " + set.contains("BB"));   // true: still found
    }
}
