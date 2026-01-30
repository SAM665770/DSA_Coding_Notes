import java.util.HashSet;

public class HappyNumber {
    public static void main(String[] args) {
        HappyNumber solution = new HappyNumber();

        System.out.println(solution.isHappy(19)); // true
        System.out.println(solution.isHappy(2)); // false
        System.out.println(solution.isHappy(7)); // true

        System.out.println(solution.isHappyOptimized(19)); // true
        System.out.println(solution.isHappyOptimized(2)); // false
        System.out.println(solution.isHappyOptimized(7)); // true
    }

    public static int squareOfDigits(int n) {
        int res = 0;
        while (n > 0) {
            int d = n % 10;
            res = res + d * d; // Optimized: avoid Math.pow
            n /= 10;
        }
        return res;
    }

    // HashSet Approach
    // Time Complexity: O(log n) - number of digits in n determines iterations
    // Space Complexity: O(log n) - HashSet stores visited numbers
    public boolean isHappy(int n) {
        HashSet<Integer> set = new HashSet<>();
        int sqN = squareOfDigits(n);
        while (sqN != 1) {
            if (set.contains(sqN)) {
                return false;
            }
            set.add(sqN);
            sqN = squareOfDigits(sqN);
        }
        return true;
    }

    // Optimized Floyd's Cycle Detection (Two Pointers)
    // Time Complexity: O(log n) - same iterations but no extra space
    // Space Complexity: O(1) - no additional data structures
    public boolean isHappyOptimized(int n) {
        int slow = n;
        int fast = n;

        while (fast != 1) {
            slow = squareOfDigits(slow); // Move slow by 1 step
            fast = squareOfDigits(squareOfDigits(fast)); // Move fast by 2 steps

            if (fast == 1) {
                return true;
            }

            if (slow == fast) {
                return false;
            }
        }
        return true;
    }
}
