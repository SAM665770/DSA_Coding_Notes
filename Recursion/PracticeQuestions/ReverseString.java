public class ReverseString {
    public static void main(String args[]){
        String str = "abcd";
        printReverse(str,str.length()-1);
    }

    // Time Complexity => O(n)
    public static void printReverse(String str,int idx){
        //base case
        if(idx==0){
            System.out.println(str.charAt(idx));
            return;
        }

        //kaam
        System.out.println(str.charAt(idx));
        printReverse(str, idx-1);
    }
}
