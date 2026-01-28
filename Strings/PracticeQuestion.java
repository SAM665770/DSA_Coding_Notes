package Strings;

import java.util.*;

public class PracticeQuestion {

    public static int getLowerCaseVowels(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o'
                    || str.charAt(i) == 'u') {
                count++;
            }
        }
        return count;
    }
    
    // not the best method
    // Solution:- 1
    public static boolean getAnagrams(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        char arr1[] = str1.toCharArray();
        char arr2[] = str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        return Arrays.equals(arr1,arr2);
    }

    // Solution:- 2
    // Most optimized method
    // Time -> O(n) && Space -> O(1)
    public static boolean getAnagrams2(String str1, String str2){
        int []count = new int[26];
        int n1 = str1.length();
        int n2 = str2.length();

        if(n1!=n2) return false;
        
        for(int i=0;i<n1;i++){
            count[str1.charAt(i)-'a']++;
            count[str2.charAt(i)-'a']--;
        }

        for(int i=0;i<26;i++){
            if(count[i]!=0) return false;
        }
        return true;
    }


    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.next();
        System.out.print("Enter second string: ");
        String str2 = sc.next();
        // System.out.println(getAnagrams(str1, str2));
        System.out.println(getAnagrams2(str1, str2));

        // System.out.print("Enter a string: ");
        // String str = sc.nextLine();
        // System.out.println("Count of Lower Case Vowels: " + getLowerCaseVowels(str));
    }

}

