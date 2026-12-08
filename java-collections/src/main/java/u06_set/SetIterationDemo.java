package u06_set;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * A Set has no index-based access like get(i).
 * Use the enhanced for-loop or an Iterator.
 */
public class SetIterationDemo {

    public static void main(String[] args) {
        Set<String> names = new HashSet<>(List.of("Ahamed", "Grace", "Rabia", "Jenifer"));

        // 1. Enhanced for-loop (the order is not guaranteed)
        for (String name : names) {
            System.out.println(name);
        }

        // 2. Iterator: the safe way to remove while looping
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().startsWith("J")) {
                iterator.remove();   // removes Jenifer
            }
        }
        System.out.println("After iterator.remove(): " + names);

        // 3. removeIf(): the shorter way
        names.removeIf(name -> name.length() == 5);   // removes Grace and Rabia
        System.out.println("After removeIf():        " + names);
    }
}
