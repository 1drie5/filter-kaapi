package u04_queue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Deque (say "deck") = double-ended queue. You can add and remove at BOTH ends.
 * Deque extends Queue, so it can work as a FIFO queue or as a LIFO stack.
 *
 *   addFirst(...)  --> [ first ... last ] <--  addLast(...)
 *   removeFirst()  <-- [ first ... last ] -->  removeLast()
 *
 *                 throws an exception     returns a special value
 *   add first     addFirst(e)             offerFirst(e)
 *   add last      addLast(e)              offerLast(e)
 *   remove first  removeFirst()           pollFirst()
 *   remove last   removeLast()            pollLast()
 *   look first    getFirst()              peekFirst()
 *   look last     getLast()               peekLast()
 *
 * Queue methods work on the ends like this: add = addLast, offer = offerLast,
 * remove = removeFirst, poll = pollFirst, element = getFirst, peek = peekFirst.
 * Stack methods: push = addFirst, pop = removeFirst.
 */
public class DequeDemo {

    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();

        // Add at both ends
        deque.addLast("B");       // [B]
        deque.addFirst("A");      // [A, B]
        deque.offerLast("C");     // [A, B, C]
        deque.offerFirst("Z");    // [Z, A, B, C]
        deque.push("Y");          // [Y, Z, A, B, C]       push = addFirst
        deque.addLast("D");       // [Y, Z, A, B, C, D]
        System.out.println("Deque:         " + deque);

        // Look at both ends without removing
        System.out.println("peekFirst():   " + deque.peekFirst());   // Y
        System.out.println("peekLast():    " + deque.peekLast());    // D
        System.out.println("getFirst():    " + deque.getFirst());    // Y
        System.out.println("getLast():     " + deque.getLast());     // D

        // Remove from both ends
        System.out.println("pollFirst():   " + deque.pollFirst());   // Y
        System.out.println("pollLast():    " + deque.pollLast());    // D
        System.out.println("pop():         " + deque.pop());         // Z   pop = removeFirst
        System.out.println("removeFirst(): " + deque.removeFirst()); // A
        System.out.println("removeLast():  " + deque.removeLast());  // C
        System.out.println("Deque now:     " + deque);               // [B]
    }
}
