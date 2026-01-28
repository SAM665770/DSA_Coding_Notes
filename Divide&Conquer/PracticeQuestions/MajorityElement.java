
public class MajorityElement {
    public static void main(String args[]){
        // int arr[] = {3,2,3};
        int arr[] = {2,2,1,1,1,2,2};
        // System.out.println(findMajorityElement(arr));
    }

    // Brute Force[ O(n2) ]
    // public static int findMajorityElement(int arr[]){
    //     int majorityCount = arr.length/2;
    //     for(int i=0;i<arr.length;i++){
    //         int count=0;
    //         for(int j=0;j<arr.length;j++){
    //             if(arr[j]==arr[i]){
    //                 count+=1;
    //             }
    //         }
    //         if(count>majorityCount){
    //             return arr[i];
    //         }
    //     }
    //     return -1;
    // }

    // Using divide and conquer approach
    // Time Complexity -> O(n log n)
    public static int getMajorityElement(int arr[],int si,int ei){
        //base case
        if(si==ei){
            return arr[si];
        }

        //kaam
        //applying recursion on left and right halves
        int mid = si+(ei-si)/2;
        int left = getMajorityElement(arr, si, mid);
        int right = getMajorityElement(arr, mid+1, ei);

        //if both left and right agree on the majority element then return it
        if(left==right)
        return left;

        //otherwise count each element and return the "winner"
        int leftCount = getMajorityElement(arr, si, ei);
    }

    // public static int countInRange(int arr[],int num,int si,int ei){
    //     int count=0;
    //     for(int i=si;i<=ei;i++){
    //         if()
    //     }
    // }

}
