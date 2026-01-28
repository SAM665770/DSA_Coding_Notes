public class RearrangArrayElementsBySign {
    public static void main(String args[]){
        int nums[] = {3,1,-2,-5,2,-4};
        int arr[] = rearrangeArray(nums);
        printArray(arr);
    }

    // Brute Force Approach
    // TC => O(2N), SC => O(N)
    public static int[] rearrangeArray(int[] nums) {
       int pos[] = new int[nums.length/2];
        int neg[] = new int[nums.length/2];
        int idx1=0,idx2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0)
            neg[idx2++]=nums[i];
            else
            pos[idx1++]=nums[i];
        }
        idx1=0;
        idx2=0;
        for(int i=0;i<nums.length;i++){
            if(i%2==0)
            nums[i]=pos[idx1++];
            else
            nums[i]=neg[idx2++];
        }
        return nums;
    }

    /// Optimal Approach
    // TC => O(N), SC => O(N)
    public static int[] rearrangeArray2(int[] nums){
        int ans[] = new int[nums.length];
        int pos=0,neg=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                ans[neg]=nums[i];
                neg+=2;
            }
            else{
                ans[pos]=nums[i];
                pos+=2;
            }
        }
        return ans;
    }


    public static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
