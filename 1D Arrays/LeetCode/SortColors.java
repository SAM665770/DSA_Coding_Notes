public class SortColors {
    public static void main(String args[]){
        int arr[] = {0,1,1,0,1,2,1,2,0,0,0};
        // sortColors(arr);
        sortColors2(arr);
    }

    // Better Solution
    // TC => O(2N), SC => O(N)
    public static void sortColors(int [] nums){
        int c0=0,c1=0,c2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) c0++;
            if(nums[i]==1) c1++;
            if(nums[i]==2) c2++;
        }
        for(int i=0;i<c0;i++){
            nums[i]=0;
        }
        for(int i=c0;i<c0+c1;i++){
            nums[i]=1;
        }
        for(int i=c0+c1;i<nums.length;i++){
            nums[i]=2;
        }

        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]+" ");
        }
    }

    // Optimal Solution
    // TC => O(N), SC => O(1)
    public static void sortColors2(int nums[]){
        int low=0,mid=0;
        int high = nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;mid++;
            }else if(nums[mid]==1){
                mid++;
            }else{
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
        for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]+" ");
        }
    }
}
