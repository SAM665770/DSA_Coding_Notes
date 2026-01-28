public class RemoveDuplicatesString {
    public static boolean[] map = new boolean[26];
    public static void main(String args[]){
        String str = "abbccda";
        removeDuplicates(str, 0, "");
        removeDuplicatesString(str, 0, "");
    }

    public static void removeDuplicates(String str,int idx,String newStr){
        // base case
        if(idx==str.length()){
            System.out.println(newStr);
            return;
        }

        // kaam
        char currChar = str.charAt(idx);
        if(newStr.indexOf(currChar) == -1){
            newStr+=currChar;
            removeDuplicates(str, idx+1, newStr);
        }else{
            removeDuplicates(str, idx+1, newStr);
        }
    }

    public static void removeDuplicatesString(String str,int idx,String newStr){
        // base case
        if(idx==str.length()){
            System.out.println(newStr);
            return;
        }

        // kaam
        char currChar = str.charAt(idx);
        if(map[currChar-'a']){
            removeDuplicatesString(str, idx+1, newStr);
        }else{
            newStr+=currChar;
            map[currChar-'a'] = true;
            removeDuplicatesString(str, idx+1, newStr);
        }
    }
}
