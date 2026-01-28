public class RemoveDuplicatesFromSortedArray {
    public static int removeDuplicates(int[]nums){
        int i=0;
        int k=1;
        for(int j=1;j<nums.length;j++){
            if(nums[i]!=nums[j]){
                nums[i+1]=nums[j];
                i++;
                k++;
            }
        }
        return k;
    }

    public static void main(String args[]){
        int arr[] = {1,1,2,2,3,4,4,5};
        int length = removeDuplicates(arr);
        System.out.println("Length of array after removing duplicates: " + length);
        System.out.print("Array after removing duplicates: ");
        for(int i=0;i<length;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
