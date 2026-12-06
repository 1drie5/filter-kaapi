package u05_comparable_and_comparator;

public class StudentMarks {

    private final String name;
    private final int maths;
    private final int physics;
    private final int chemistry;

    public StudentMarks(String name, int maths, int physics, int chemistry) {
        this.name = name;
        this.maths = maths;
        this.physics = physics;
        this.chemistry = chemistry;
    }

    public String getName() {
        return name;
    }

    public double average() {
        return (maths + physics + chemistry) / 3.0;
    }

    @Override
    public String toString() {
        return name + " | Maths=" + maths
                + ", Physics=" + physics
                + ", Chemistry=" + chemistry
                + ", Average=" + String.format("%.2f", average());
    }
}