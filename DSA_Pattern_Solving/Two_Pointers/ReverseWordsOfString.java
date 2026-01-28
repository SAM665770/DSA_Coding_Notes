public class ReverseWordsOfString {
    // Time Complexity: O(n) - where n is length of string
    // Space Complexity: O(n) - for words array and StringBuilder
    public String reverseWords(String s) {
        String[] words = s.trim().split("\\s+");
        StringBuilder reversed = new StringBuilder();
        
        for (int i = words.length - 1; i >= 0; i--) {
            reversed.append(words[i]);
            if (i != 0) {
                reversed.append(" ");
            }
        }
        
        return reversed.toString();
    }

    // Time Complexity: O(n) - single pass through string
    // Space Complexity: O(n) - for StringBuilder result
    public String reverseWords2(String s){
        // "  hello world  "
        // e 
        //   s
        // result = "world hello"
        StringBuilder result = new StringBuilder();
        int end = s.length() - 1;

        while (end >= 0) {
            while (end >= 0 && s.charAt(end) == ' ') {
                end--;
            }
            if (end < 0) break;

            int start = end;
            while (start >= 0 && s.charAt(start) != ' ') {
                start--;
            }

            if (result.length() > 0) {
                result.append(' ');
            }
            result.append(s.substring(start + 1, end + 1));
            end = start - 1;
        }

        return result.toString();
    }
    public static void main(String[] args) {
        ReverseWordsOfString solution = new ReverseWordsOfString();
        
        System.out.println(solution.reverseWords("the sky is blue"));
        System.out.println(solution.reverseWords("  hello world  "));
        System.out.println(solution.reverseWords("a good   example"));
        
        System.out.println(solution.reverseWords2("the sky is blue"));
        System.out.println(solution.reverseWords2("  hello world  "));
        System.out.println(solution.reverseWords2("a good   example"));
    }
}
