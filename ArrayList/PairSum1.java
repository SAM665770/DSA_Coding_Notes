package ArrayList;

import java.util.ArrayList;

public class PairSum1 {
    public static void main(String args[]) {
        // sorted array list
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);
        System.out.println(pairSum1(arr, 9));
        System.out.println(getPairs(arr, 9));
    }

    // Brute Force
    // Time Complexity => O(n2), SC => O(1)
    public static boolean pairSum1(ArrayList<Integer> list,int target){
        for(int i=0;i<list.size();i++){
            for(int j=i+1;j<list.size();j++){
                if(list.get(i)+list.get(j)==target)
                return true;
            }
        }
        return false;
    }

    // Two-Pointer Approach(Optimized)
    // Time Complexity => O(n), SC => O(1) [if result list is not included]
    public static ArrayList<Integer> getPairs(ArrayList<Integer> arr, int target) {
        int s = 0;
        int e = arr.size() - 1;
        ArrayList<Integer> result = new ArrayList<>();
        while (s < e) {
            if (arr.get(s) + arr.get(e) == target) {
                result.add(arr.get(s));
                result.add(arr.get(e));
                return result;
            } else if (arr.get(s) + arr.get(e) > target)
                e--;
            else
                s++;
        }
        result.add(-1);
        result.add(-1);
        return result;
    }
}
