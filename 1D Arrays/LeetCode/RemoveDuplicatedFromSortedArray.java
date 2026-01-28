import java.util.HashSet;

public class RemoveDuplicatedFromSortedArray {
    public static void main(String [] args){
        int arr[] = {0,0,1,1,1,2,2,3,3,4};
        System.out.println(removeDuplicates2(arr));
        printArr(arr);

    }

    // Brute Force Approach
    // TC => O(n + k), SC => O(n)
    public int removeDuplicates(int[] nums) {
       HashSet<Integer> set = new HashSet<>();
       for(int i=0;i<nums.length;i++){
        set.add(nums[i]);
       }
       for(Integer i:set){
        nums[i] = i;
       }
       return set.size();
    }

    // Optimal Approach
    // TC => O(n), SC => O(1)
    public static int removeDuplicates2(int[] arr){
        int i=0;
        for(int j=1;j<arr.length;j++){
            if(arr[i]!=arr[j]){
                arr[i+1]=arr[j];
                i++;
            }
        }
        return i+1;
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
