public class FindAllSubsets {
    public static void main(String args[]){
        // String str = "abc";
        // findSubsets(str, 0, "");

        StringBuilder str = new StringBuilder("abc");
        findSubsets2(str, 0, new StringBuilder(""));
    }

    public static void findSubsets(String str,int idx,String ans){
        //base case
        if(idx==str.length()){
            System.out.println(ans);
            return;
        }
        //recursion
        //Yes choice
        findSubsets(str, idx+1, ans+str.charAt(idx));
        //No choice
        findSubsets(str, idx+1, ans);
    }

    // Using StringBuilder
    public static void findSubsets2(StringBuilder str,int idx,StringBuilder ans){
        // base case
        if(idx==str.length()){
            System.out.println(ans);
            return;
        }

        //Yes choice
        findSubsets2(str, idx+1, ans.append(str.charAt(idx)));
        ans.deleteCharAt(ans.length()-1);

        //No choice
        findSubsets2(str,idx+1,ans);


    }
}
