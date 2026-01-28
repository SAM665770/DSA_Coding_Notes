
// Given a character array s, reverse the order of the words.
// A word is defined as a sequence of non-space characters. The words in s will be separated by a single space.
// Your code must solve the problem in-place, i.e. without allocating extra space.
// Example 1:

// Input: s = ["t","h","e"," ","s","k","y"," ","i","s"," ","b","l","u","e"]
// Output: ["b","l","u","e"," ","i","s"," ","s","k","y"," ","t","h","e"]

// Example 2:

// Input: s = ["a"]
// Output: ["a"]

// Constraints:

// 1 <= s.length <= 10^5
// s[i] is an English letter (uppercase or lowercase), digit, or space ' '.
// There is at least one word in s.
// s does not contain leading or trailing spaces.
// All the words in s are guaranteed to be separated by a single space.

public class ReverseWordsOfString2 {
    // Time Complexity: O(n) - single pass to reverse array + single pass to reverse
    // words
    // Space Complexity: O(1) - in-place modification, no extra space
    public static void reverseHelper(char[] s, int i, int j) {
        while (i < j) {
            char temp = s[i];
            s[i] = s[j];
            s[j] = temp;
            i++;
            j--;
        }
    }

    // Time Complexity: O(n) - where n is length of char array
    // Space Complexity: O(1) - in-place reversal
    public void reverseWords(char[] s) {
        // ["t","h","e"," ","s","k","y"," ","i","s"," ","b","l","u","e"]
        int i = 0;
        int j = s.length - 1;

        // ['e','u','l','b',' ','s','i',' ','y','k','s',' ','e','h','t' ]
        // reversing the whole array
        while (i < j) {
            char ch = s[i];
            s[i] = s[j];
            s[j] = ch;
            i++;
            j--;
        }

        // ['b','l','u','e',' ','i','s',' ','s','k','y',' ','e','h','t' ]
        // i
        // j
        i = 0;
        j = 0;
        while (j < s.length) {
            while (j < s.length && s[j] != ' ') {
                j++;
            }

            reverseHelper(s, i, j - 1);
            if (j >= s.length) {
                break;
            }

            i = j + 1;
            j = i;
        }
    }

    public static void main(String[] args) {
        ReverseWordsOfString2 solution = new ReverseWordsOfString2();

        char[] s1 = { 't', 'h', 'e', ' ', 's', 'k', 'y', ' ', 'i', 's', ' ', 'b', 'l', 'u', 'e' };
        solution.reverseWords(s1);
        System.out.println(s1);

        char[] s2 = { 'a', ' ', 'g', 'o', 'o', 'd', ' ', 'e', 'x', 'a', 'm', 'p', 'l', 'e' };
        solution.reverseWords(s2);
        System.out.println(s2);
    }
}
