public class PrintSubarrayWithMaxSum {
    public static void main(String args[]){
        int arr[] = {-2,1,-3,4,-1,2,1,-5,4};
        maxSubarraySum(arr);
    }

    public static void maxSubarraySum(int arr[]){
        int c=0;
        int min = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0)
            c++;
            if(arr[i]>min)
            min=arr[i];
        }
        if(c==arr.length)
        System.out.println("Max subarray sum = "+min);

        // kadane's algorithm
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int start=0;
        int ansStart=-1,ansEnd=-1;
        for(int i=0;i<arr.length;i++){
            if(currSum==0) start=i; //starting index
            currSum+=arr[i];
            if(currSum<0){
                currSum =0 ;
            }
            if(currSum>maxSum){
                maxSum=currSum;
                ansStart=start;
                ansEnd=i;
            }
        }
        for(int i=ansStart;i<=ansEnd;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nMax Subarray sum = "+maxSum);
        
    }
}
