package u06_set;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A HashSet decides "duplicate or not" with hashCode() and equals().
 * To identify objects with the same logical data as duplicates,
 * override BOTH equals() and hashCode().
 * Rule: if a.equals(b) is true, a.hashCode() must equal b.hashCode().
 */
public class HashSetCustomObjectsDemo {

    // No equals() or hashCode(): every object is different, even with the same data.
    static class PlainStudent {
        final String name;
        final int id;

        PlainStudent(String name, int id) {
            this.name = name;
            this.id = id;
        }

        @Override
        public String toString() {
            return name + "(" + id + ")";
        }
    }

    // equals() and hashCode() use the same fields: same data means same student.
    static class Student {
        final String name;
        final int id;

        Student(String name, int id) {
            this.name = name;
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof Student)) {
                return false;
            }
            Student other = (Student) o;
            return id == other.id && name.equals(other.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, id);
        }

        @Override
        public String toString() {
            return name + "(" + id + ")";
        }
    }

    public static void main(String[] args) {
        Set<PlainStudent> plain = new HashSet<>();
        plain.add(new PlainStudent("Ahamed", 1));
        plain.add(new PlainStudent("Ahamed", 1));   // same data, but treated as a new object
        System.out.println("Without equals/hashCode: size = " + plain.size());                                 // 2
        System.out.println("contains Ahamed(1):        " + plain.contains(new PlainStudent("Ahamed", 1)));        // false

        Set<Student> students = new HashSet<>();
        students.add(new Student("Ahamed", 1));
        students.add(new Student("Ahamed", 1));     // same data: ignored
        System.out.println("With equals/hashCode:    size = " + students.size());                              // 1
        System.out.println("contains Ahamed(1):        " + students.contains(new Student("Ahamed", 1)));          // true
    }
}
