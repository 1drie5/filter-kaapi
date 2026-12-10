package u06_set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * LinkedHashSet: a HashSet that also remembers INSERTION ORDER.
 * It uses a little more memory than HashSet, because it keeps a linked list too.
 */
public class LinkedHashSetDemo {

    public static void main(String[] args) {
        Set<String> hash = new HashSet<>();
        Set<String> linked = new LinkedHashSet<>();

        for (String name : List.of("Rabia", "Ahamed", "Grace", "Jenifer")) {
            hash.add(name);
            linked.add(name);
        }
        System.out.println("HashSet:       " + hash);     // the order may differ
        System.out.println("LinkedHashSet: " + linked);   // always the insertion order

        // Adding an element that is already there does not change its place
        linked.add("Ahamed");
        System.out.println("After add Ahamed: " + linked);

        // Removed and added again: it goes to the end
        linked.remove("Rabia");
        linked.add("Rabia");
        System.out.println("Rabia re-added: " + linked);
    }
}
