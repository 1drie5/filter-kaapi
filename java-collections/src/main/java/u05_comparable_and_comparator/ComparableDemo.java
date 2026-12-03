package u05_comparable_and_comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;

/**
 * Comparable<T>: a class says "this is how my objects are ordered naturally".
 * It has one method: int compareTo(T other).
 *
 *   negative  -> this object comes BEFORE other
 *   zero      -> same position
 *   positive  -> this object comes AFTER other
 *
 * String and Java's primitive wrapper classes (such as Integer and Double)
 * already implement Comparable.
 */
public class ComparableDemo {

    public static void main(String[] args) {
        // compareTo() on built-in types
        System.out.println("\"Grace\".compareTo(\"Iddu\"): " + "Grace".compareTo("Iddu"));   // negative: G comes before I
        System.out.println("\"Iddu\".compareTo(\"Iddu\"):  " + "Iddu".compareTo("Iddu"));    // 0
        System.out.println("Integer 5 vs 3:           " + Integer.valueOf(5).compareTo(3));  // positive: 5 comes after 3

        // compareTo() on our own class
        Student iddu = new Student("Iddu", 85);
        Student rabia = new Student("Rabia", 90);
        System.out.println("iddu.compareTo(rabia):    " + iddu.compareTo(rabia));            // negative: I comes before R

        // Sorting uses compareTo() automatically
        List<Student> students = new ArrayList<>();
        students.add(rabia);
        students.add(iddu);
        students.add(new Student("Grace", 90));
        students.add(new Student("Jenifer", 70));
        System.out.println("Before sort: " + students);   // [Rabia(90), Iddu(85), Grace(90), Jenifer(70)]

        Collections.sort(students);
        System.out.println("After sort:  " + students);   // [Grace(90), Iddu(85), Jenifer(70), Rabia(90)]

        // A TreeSet also keeps its elements in natural order
        TreeSet<Student> set = new TreeSet<>(students);
        System.out.println("TreeSet:     " + set);        // [Grace(90), Iddu(85), Jenifer(70), Rabia(90)]
    }
}
