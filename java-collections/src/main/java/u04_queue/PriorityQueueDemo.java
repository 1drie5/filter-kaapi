package u04_queue;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * PriorityQueue: the element with the highest priority is at the head.
 * By default, the SMALLEST value has the highest priority.
 *
 * - offer / poll: O(log n)
 * - peek:         O(1)
 * - does not allow null elements
 *
 * Printing or iterating over it does NOT guarantee sorted order.
 * Repeated poll() calls retrieve elements in priority order.
 */
public class PriorityQueueDemo {

    public static void main(String[] args) {
        PriorityQueue<Integer> numbers = new PriorityQueue<>();
        numbers.offer(5);
        numbers.offer(1);
        numbers.offer(8);
        numbers.offer(3);

        System.out.println("peek():  " + numbers.peek());      // 1: the smallest is at the head
        System.out.println("Printed: " + numbers); // heap order; not guaranteed to be sorted

        System.out.print("poll() order: ");
        while (!numbers.isEmpty()) {
            System.out.print(numbers.poll() + " ");            // 1 3 5 8
        }
        System.out.println();

        // Biggest first: reverse the ordering
        PriorityQueue<Integer> biggestFirst = new PriorityQueue<>(Collections.reverseOrder());
        biggestFirst.offer(5);
        biggestFirst.offer(1);
        biggestFirst.offer(8);
        System.out.println("Biggest first, peek(): " + biggestFirst.peek());   // 8
    }
}
