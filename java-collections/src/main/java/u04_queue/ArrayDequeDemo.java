package u04_queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 * ArrayDeque: a Deque stored in a resizable array.
 *
 * - add/remove at both ends: fast (amortized O(1))
 * - does not allow null elements
 * - the best choice for a queue or a stack in everyday code
 *   (the Javadoc says it is likely faster than LinkedList as a queue and than Stack as a stack)
 */
public class ArrayDequeDemo {

    public static void main(String[] args) {
        // As a queue (FIFO): offer at the tail, poll from the head
        Queue<String> line = new ArrayDeque<>();
        line.offer("Iddu");
        line.offer("Grace");
        line.offer("Rabia");
        System.out.println("Queue:    " + line);          // [Iddu, Grace, Rabia]
        System.out.println("poll():   " + line.poll());   // Iddu: first in, first out

        // As a stack (LIFO): push and pop both work at the head
        Deque<String> stack = new ArrayDeque<>();
        stack.push("page 1");
        stack.push("page 2");
        stack.push("page 3");
        System.out.println("Stack:    " + stack);         // [page 3, page 2, page 1]
        System.out.println("pop():    " + stack.pop());   // page 3: last in, first out
        System.out.println("peek():   " + stack.peek());  // page 2

        // null is not allowed
        try {
            stack.push(null);
        } catch (NullPointerException e) {
            System.out.println("ArrayDeque does not allow null");
        }
    }
}
