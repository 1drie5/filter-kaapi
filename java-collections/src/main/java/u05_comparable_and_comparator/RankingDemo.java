package u05_comparable_and_comparator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class RankingDemo {

    public static void main(String[] args) {

        // Store students in a List
        List<StudentMarks> stMarks = new ArrayList<>();

        stMarks.add(new StudentMarks("Ahamed", 94, 95, 93)); // 94.00
        stMarks.add(new StudentMarks("Grace", 70, 80, 90));  // 80.00
        stMarks.add(new StudentMarks("Rabia", 100, 95, 85)); // 93.33
        stMarks.add(new StudentMarks("Jenifer", 55, 60, 65));// 60.00
        stMarks.add(new StudentMarks("Rapunzel", 90, 90, 90));   // 90.00

        // Custom Comparator: highest average first
        Comparator<StudentMarks> byAverage =
                (s1, s2) -> Double.compare(s2.average(), s1.average());

        // Create a PriorityQueue using our Comparator
        PriorityQueue<StudentMarks> queue = new PriorityQueue<>(byAverage);

        // Add all students to the PriorityQueue
        queue.addAll(stMarks);

        // Extract students in ranking order
        List<StudentMarks> rankedStudents = new ArrayList<>();

        while (!queue.isEmpty()) {
            rankedStudents.add(queue.poll());
        }

        // Display the ranking
        System.out.println("Students ranked by average:");

        for (int i = 0; i < rankedStudents.size(); i++) {
            System.out.println((i + 1) + ". " + rankedStudents.get(i));
        }
    }
}