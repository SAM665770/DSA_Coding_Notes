public class FirstAndLastOccurrence {
    public static int first = -1;
    public static int last = -1;
    public static void main(String args[]){
        String str = "abaacdaefaah";
        findOccurrence(str,0, 'a');
    }

    //Time Complexity => O(n)
    public static void findOccurrence(String str,int idx,char target){
        //base case
        if(idx==str.length()){
            System.out.println(first);
            System.out.println(last);
            return;
        }

        //kaam
        char currChar = str.charAt(idx);
        if(currChar==target){
            if(first==-1){
                first=idx;
            }else{
                last = idx;
            }
        }
        findOccurrence(str, idx+1, target);
    }
}
