import java.util.*;

public class QueueUsingJCF {
    public static void main(String args[]) {
        // Queue<Integer> q = new LinkedList<>();
        Queue<Integer> q = new ArrayDeque<>();

        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}

// LinkedList vs ArrayDeque for Queue:

// LinkedList:
// Uses doubly-linked nodes
// O(1) add/remove but higher memory overhead per element (3 references: data, next, prev)
// Slower due to pointer chasing and poor cache locality
// Implements both Queue and Deque interfaces

// ArrayDeque (Recommended):
// Uses resizable circular array
// O(1) add/remove with better performance
// Lower memory overhead, better cache locality
// Faster in practice for most operations
// Does NOT allow null elements (LinkedList does)

// Performance:
// ArrayDeque is generally 2-3x faster than LinkedList for queue operations
// ArrayDeque is the preferred choice for queue/deque implementations
// When to use LinkedList:
// When you need null elements
// When you're frequently adding/removing from middle (using iterator)

// When to use ArrayDeque (most cases):
// Standard queue/deque operations
// Better performance and memory efficiency

// Bottom line: Use ArrayDeque unless you specifically need LinkedList features.