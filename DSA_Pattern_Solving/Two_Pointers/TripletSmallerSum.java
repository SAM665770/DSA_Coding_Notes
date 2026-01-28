import java.util.Arrays;

public class TripletSmallerSum {
    public static void main(String args[]){
        TripletSmallerSum solution = new TripletSmallerSum();
        long arr[] = {5, 1, 3, 4, 7};
        int n = arr.length;
        int sum = 12;
        long result = solution.countTriplets(n, sum, arr);
        System.out.println(result);
    }

    long countTriplets(int n, int sum, long arr[]) {
        Arrays.sort(arr);
        int c=0;
        for(int i=0;i<n-2;i++){
            int left = i+1;
            int right = arr.length-1;
            while(left<right){
                long s = arr[i]+arr[left]+arr[right];
                if(s<sum){
                    c = c+(right-left);
                    left++;
                }else{
                    right--;
                }
            }
        }
        return c;
    }
}
