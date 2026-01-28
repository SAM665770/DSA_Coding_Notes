// Very IMP:- Technique to print one answer
// 1) Base case strategy:- if condition is satisfied return true else return false
// 2) if(f() == true){
//       return true;    
//    }else{
//       return false;
//   }

import java.sql.Time;
import java.util.ArrayList;

public class PrintOneSubsequence {
    public static void main(String args[]){
        int arr[] = {1,2,1};
        int k=2;
        printOne(new ArrayList<>(), arr, 0, k, 0);

    }

    // Time Complexity: O(2^n) (worst case)
    // Space Complexity: O(n)
    public static boolean printOne(ArrayList<Integer>list,int arr[],int i,int k,int sum){
        // base case
        if(i==arr.length){
            // condition satisfied
            if(sum==k){
                System.out.println(list);
                return true;
            }
            // condition not satisfied
            else return false;
        }

        // recursion
        // take
        list.add(arr[i]);
        if(printOne(list, arr, i+1, k, sum+arr[i]) == true) return true;

        // backtrack: remove last element
        list.remove(list.size()-1);

        // dont take
        if(printOne(list, arr, i+1, k, sum) == true) return true;

        return false;
    }
}
