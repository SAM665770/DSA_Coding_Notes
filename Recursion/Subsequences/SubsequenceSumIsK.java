import java.sql.Time;
import java.util.ArrayList;

public class SubsequenceSumIsK {
    public static void main(String[] args){
        int arr[] = {1,2,1,4,5};
        int k=6;
        subsequenceKSum(new ArrayList<>(), 0, arr, k, 0);
        
    }

    // Time Complexity: O(n * 2^n)
    // Space Complexity: O(n) (excluding output; with output, O(n * 2^n))
    public static void subsequenceKSum(ArrayList<Integer>list,int i,int arr[],int k,int sum){
        // base case
        if(i==arr.length){
            if(sum==k){
                System.out.println(list);
            }
            return;
        }

        // recursion
        // take
        list.add(arr[i]);
        subsequenceKSum(list, i+1, arr, k, sum+arr[i]);

        // backtract: remove last element
        list.remove(list.size()-1);
        
        // not take
        subsequenceKSum(list, i+1, arr, k, sum);
       
        
    }
}
