import java.util.Stack;

public class QueueUsingTwoStacks {
    static class Queue {
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        public static boolean isEmpty() {
            return s1.isEmpty();
        }

        // Method 1:- Add[O(n)]
        /*
         * // Add [ O(n) ]
         * public static void add(int data) {
         * // Pushing all elements of s1->s2
         * while (!s1.isEmpty()) {
         * s2.push(s1.pop());
         * }
         * 
         * // Pushing the new element in s1
         * s1.push(data);
         * 
         * // Transfering back elements from s2->s1
         * while (!s2.isEmpty()) {
         * s1.push(s2.pop());
         * }
         * }
         * 
         * // Remove [O(1)]
         * public static int remove() {
         * if (s1.isEmpty()) {
         * System.out.println("Queue is empty");
         * return -1;
         * }
         * return s1.pop();
         * }
         * 
         * // Peek [O(1)]
         * public static int peek() {
         * if (s1.isEmpty()) {
         * System.out.println("Queue is empty");
         * return -1;
         * }
         * return s1.peek();
         * }
         */

        // Method 2:- Remove, Peek [O(n)]
        public static void add(int data) {
            s1.add(data);
        }

        public static int remove() {
            if (s1.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            int data = s2.pop();

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            return data;
        }

        public static int peek() {
            if (s1.isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            int data = s2.peek();

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
            return data;
        }
    }

    public static void main(String args[]) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
