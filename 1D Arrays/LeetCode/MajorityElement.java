// https://leetcode.com/problems/majority-element/description/

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    public static void main(String args[]){
        int arr[] = {7,7,5,7,5,1,5,7,5,5,7,7,5,5,5,};
        // System.out.println(majorityElement(arr));
        // System.out.println(majorityElement2(arr));
        System.out.println(majorityElement3(arr));
    }

    // Brute Force Approach
    // TC =< O(N^2), SC => O(1)
    public static int majorityElement(int arr[]){
        for(int i=0;i<arr.length;i++){
            int c=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j])
                c++;
            }
            if(c>arr.length/2)
            return arr[i];
        }
        return -1;
    }

    // Better Solution
    // TC =< O(N), SC => O(N)
    public static int majorityElement2(int arr[]){
        //declaring a map:
        HashMap<Integer,Integer> map = new HashMap<>();

        //storing the elements with its occurnce:
        for(int i=0;i<arr.length;i++){
            int value = map.getOrDefault(arr[i], 0);
            map.put(arr[i],value+1);
        }

        //searching for the majority element:
        for(Map.Entry<Integer,Integer> it: map.entrySet()){
            if(it.getValue()>arr.length/2)
            return it.getKey();
        }
        return -1;
    }

    // Optimal Solution
    // TC =< O(N), SC => O(1)
    public static int majorityElement3(int arr[]){
        int count=0; //count
        int el=0; //element

        // applying the algorithm
        for(int i=0;i<arr.length;i++){
            if(count==0){
                count=1;
                el=arr[i];
            }
            else if(el==arr[i])
            count++;
            else
            count--;
        }

        //checking if the stored element is the majority element:
        count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==el) count++;
        }
        if(count>arr.length/2) return el;
        return -1;
    }
}
