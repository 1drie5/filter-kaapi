package u05_comparable_and_comparator;

/**
 * Student has a NATURAL ordering: alphabetical by name.
 * It is defined once, inside the class, by implementing Comparable.
 */
public class Student implements Comparable<Student> {

    private final String name;
    private final int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    // negative: this comes first | 0: same position | positive: this comes later
    @Override
    public int compareTo(Student other) {
        return name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return name + "(" + marks + ")";
    }
}
