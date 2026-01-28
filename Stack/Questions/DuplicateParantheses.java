import java.util.Stack;

public class DuplicateParantheses {
    public static boolean duplicateParantheses(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // opening brackets, operators, operands
            if (ch != ')') {
                s.push(ch);
            } else {
                // closing bracket
                int count = 0;
                while (s.peek() != '(') {
                    count++;
                    s.pop();
                }
                if (count < 1)
                    return true; // duplicate exists
                else
                    s.pop(); // opening pair
            }

        }
        return false;
    }

    public static void main(String args[]) {
        String str = "(((a+b))+c)"; //true
        // String str = "((a+b) + (c+d))"; // false
        System.out.println(duplicateParantheses(str));
    }
}
