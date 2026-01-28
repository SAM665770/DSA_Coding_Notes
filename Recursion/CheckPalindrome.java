public class CheckPalindrome {
    public static void main(String[]args){
        System.out.println(checkPalindrome("naman", 0));
    }

    public static boolean checkPalindrome(String str,int i){
        int n = str.length();
        // base case
        if(i>=n/2)
        return true;

        // recursion
        if(str.charAt(i) == str.charAt(n-i-1)){
            return checkPalindrome(str, i+1);
        }
        return false;
    }
}
