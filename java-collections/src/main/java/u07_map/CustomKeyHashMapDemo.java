package u07_map;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * A HashMap finds keys with hashCode() and equals().
 * If you use your own class as a key, override BOTH,
 * or two objects with the same data will count as different keys.
 *
 * - put / get / remove: O(1) on average, as long as hashCode() spreads keys well
 */
public class CustomKeyHashMapDemo {

    // No equals() or hashCode(): distinct objects are treated as different keys
    static class PlainStudent {
        final String name;
        final int id;

        PlainStudent(String name, int id) {
            this.name = name;
            this.id = id;
        }
    }

    // equals() and hashCode() use the same fields: same data means same key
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
            return id == other.id && Objects.equals(name, other.name);   // safe even if name is null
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
        Map<PlainStudent, String> plain = new HashMap<>();
        plain.put(new PlainStudent("Ahamed", 1), "A");
        plain.put(new PlainStudent("Ahamed", 1), "B");   // same data, but a new key
        System.out.println("Without equals/hashCode: size = " + plain.size());                                  // 2
        System.out.println("get Ahamed(1):             " + plain.get(new PlainStudent("Ahamed", 1)));           // null

        Map<Student, String> students = new HashMap<>();
        students.put(new Student("Ahamed", 1), "A");
        students.put(new Student("Ahamed", 1), "B");     // same key: the value is replaced
        System.out.println("With equals/hashCode:    size = " + students.size());                              // 1
        System.out.println("get Ahamed(1):             " + students.get(new Student("Ahamed", 1)));            // B
        System.out.println("Map:                       " + students);                                          // {Ahamed(1)=B}
    }
}
