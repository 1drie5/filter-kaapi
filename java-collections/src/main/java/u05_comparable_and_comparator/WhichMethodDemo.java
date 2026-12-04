package u05_comparable_and_comparator;

import java.util.ArrayList;
import java.util.List;

/**
 * Which method does Java call when it needs to compare two objects?
 *
 *   a Comparator is given  -> Comparator.compare(a, b)
 *   no Comparator          -> Comparable.compareTo()  (natural ordering)
 *   neither is available   -> ClassCastException
 */
public class WhichMethodDemo {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(List.of(
                new Student("Rabia", 90), new Student("Grace", 95), new Student("Iddu", 85)));

        students.sort(null);   // no Comparator: uses Student.compareTo() (by name)
        System.out.println("No Comparator:   " + students);

        students.sort((a, b) -> Integer.compare(a.getMarks(), b.getMarks()));   // Comparator: uses compare()
        System.out.println("With Comparator: " + students);

        List<Object> plain = new ArrayList<>(List.of(new Object(), new Object()));
        try {
            plain.sort(null);   // Object is not Comparable, and there is no Comparator
        } catch (ClassCastException e) {
            System.out.println("Neither:         ClassCastException");
        }
    }
}
