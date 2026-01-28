import java.sql.Time;
import java.util.*;
public class CountSubsequences {
    public static void main(String[] args){
        int arr[] = {1,2,1};
        int k=2;
        System.out.println(countSubsequences(new ArrayList<>(), arr, 0, k, 0));
    }

    // Time Complexity: O(2^n)
    // Space Complexity: O(n)   
    public static int countSubsequences(ArrayList<Integer>list,int arr[],int i,int k,int sum){
        // condition not satisfied
        // strictly done if array coontains positives only
        if(sum>k) return 0;

        // base case
        if(i==arr.length){
            // conditon satisfied
            if(k==sum) return 1;
            // condition not satisfied
            else return 0;
        }

        // recursion
        // take
        list.add(arr[i]);
        int left = countSubsequences(list, arr, i+1, k, sum+arr[i]);

        // backtrack: remove last element
        list.remove(list.size()-1);

        // dont take
        int right = countSubsequences(list, arr, i+1, k, sum);
        return left+right;
    }
}
