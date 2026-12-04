package u05_comparable_and_comparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/**
 * Comparator<T>: an ordering defined OUTSIDE the class.
 * It has one method: int compare(T a, T b)   (same negative / zero / positive rule).
 *
 * Use it when you want a different order than the natural one,
 * or when the class has no natural order. You can have many comparators.
 */
public class ComparatorDemo {

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Iddu", 85));
        students.add(new Student("Rabia", 90));
        students.add(new Student("Grace", 90));
        students.add(new Student("Jenifer", 70));

        // A Comparator written as a lambda
        Comparator<Student> byMarks = (a, b) -> Integer.compare(a.getMarks(), b.getMarks());
        System.out.println("compare(Iddu, Rabia): " + byMarks.compare(students.get(0), students.get(1)));  // negative: 85 < 90

        // Sort by marks, lowest first
        students.sort(byMarks);
        System.out.println("By marks:             " + students);   // [Jenifer(70), Iddu(85), Rabia(90), Grace(90)]

        // reversed(): highest first
        students.sort(byMarks.reversed());
        System.out.println("Marks, highest first: " + students);   // [Rabia(90), Grace(90), Iddu(85), Jenifer(70)]

        // thenComparing(): break a tie with a second rule
        Comparator<Student> byMarksThenName =
                Comparator.comparingInt(Student::getMarks).reversed().thenComparing(Student::getName);
        students.sort(byMarksThenName);
        System.out.println("Marks, then name:     " + students);   // [Grace(90), Rabia(90), Iddu(85), Jenifer(70)]

        // Natural ordering: pass null (uses compareTo)
        students.sort(null);
        System.out.println("Natural (by name):    " + students);   // [Grace(90), Iddu(85), Jenifer(70), Rabia(90)]

        // A TreeSet can take a Comparator too
        TreeSet<Student> set = new TreeSet<>(Comparator.comparing(Student::getName).reversed());
        set.addAll(students);
        System.out.println("TreeSet, Z to A:      " + set);       // [Rabia(90), Jenifer(70), Iddu(85), Grace(90)]
    }
}
