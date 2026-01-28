import java.util.*;

public class StrobogrammaticNumber {
    /*
     * Problem: Strobogrammatic Number
     * 
     * A strobogrammatic number is a number that looks the same when rotated 180
     * degrees.
     * Valid digits after 180° rotation:
     * 0 → 0, 1 → 1, 6 → 9, 8 → 8, 9 → 6
     * Invalid digits: 2, 3, 4, 5, 7 (don't have valid rotations)
     * 
     * Examples:
     * "69" → true (6 rotates to 9, 9 rotates to 6, becomes "69")
     * "88" → true (8 rotates to 8, becomes "88")
     * "962" → false (2 has no valid rotation)
     * "1" → true (1 rotates to 1)
     * "6" → false (6 rotates to 9, not the same)
     * "198861" → true
     */

    /*
     * // Function to check if a number is strobogrammatic
     * public boolean isStrobogrammatic(String num) {
     * int i = 0;
     * int j = num.length() - 1;
     * 
     * while (i <= j) {
     * char left = num.charAt(i);
     * char right = num.charAt(j);
     * 
     * // Check if characters form valid strobogrammatic pairs
     * if (!isValidPair(left, right)) {
     * return false;
     * }
     * 
     * i++;
     * j--;
     * }
     * 
     * return true;
     * }
     * 
     * // Helper method to check if two characters form a valid strobogrammatic pair
     * private boolean isValidPair(char left, char right) {
     * if (left == '0' && right == '0') return true;
     * if (left == '1' && right == '1') return true;
     * if (left == '6' && right == '9') return true;
     * if (left == '8' && right == '8') return true;
     * if (left == '9' && right == '6') return true;
     * return false;
     * }
     */
    public boolean isStrobogrammatic(String s) {
        Map<Character, Character> map = new HashMap<>();
        map.put('0', '0');
        map.put('1', '1');
        map.put('6', '9');
        map.put('9', '6');
        map.put('8', '8');

        int i = 0;
        int j = s.length() - 1;
        while (i <= j) {
            char left = s.charAt(i);
            char right = s.charAt(j);

            if (map.containsKey(left)) {
                if (map.get(left) != right) {
                    return false;
                } else {
                    i++;
                    j--;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        StrobogrammaticNumber solution = new StrobogrammaticNumber();

        // Test cases
        System.out.println(solution.isStrobogrammatic("69")); // true
        System.out.println(solution.isStrobogrammatic("88")); // true
        System.out.println(solution.isStrobogrammatic("962")); // false
        System.out.println(solution.isStrobogrammatic("1")); // true
        System.out.println(solution.isStrobogrammatic("6")); // false
        System.out.println(solution.isStrobogrammatic("198861")); // true
    }
}
