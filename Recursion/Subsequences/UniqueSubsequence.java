import java.util.HashSet;

public class UniqueSubsequence {
    public static void main(String args[]){
        String str = "aaa";
        HashSet<String> set = new HashSet<>();
        printUniqueSubsequence(str, 0, "", set);
    }

    // Time Complexity: O(2^n)
    // Space Complexity: O(2^n)
    public static void printUniqueSubsequence(String str,int idx,String newStr, HashSet<String> set){
        // base case
        if(idx==str.length()){
            if(set.contains(newStr)){
                return;
            }else{
                System.out.println(newStr);
                set.add(newStr);
                return;
            }
        }

        // kaam
        char currChar = str.charAt(idx);

        // choose to be
        printUniqueSubsequence(str, idx+1, newStr+currChar,set);

        // choose not to be
        printUniqueSubsequence(str, idx+1, newStr,set);
    }
}
