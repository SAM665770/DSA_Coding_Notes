public class MaxConsecutiveOnes {
    public static void main(String args[]){
        // int arr[] = {1,1,0,1,1,1};
        int arr[] = {1,0,1,1,0,1};
        System.out.println(findMaxConsecutiveOnes(arr));
    }

    public static int findMaxConsecutiveOnes(int[] nums){
        int c=0;
        int maxCount=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==1){
                c++;
                maxCount = Math.max(c,maxCount);
            }else{
                c=0;
            }
        }
        return maxCount;
    }
}
