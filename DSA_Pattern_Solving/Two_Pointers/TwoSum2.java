// Input array is sorted
public class TwoSum2 {
    public int[] twoSum(int[] numbers, int target) {
        int i=0,j=numbers.length-1;
        while(i<j){
            int sum = numbers[i]+numbers[j];
            if(sum == target){
                return new int[] {i+1,j+1};
            }else if(sum>target){
                j--;
            }else{
                i++;
            }
        }
        return new int[]{};
    }

    public static void main(String args[]){
        int arr[] = {2,7,11,15};
        int target=9;
        
        TwoSum2 solution = new TwoSum2();
        int[] result = solution.twoSum(arr, target);
        System.out.println("[" + result[0] + ", " + result[1] + "]");
    }
}
