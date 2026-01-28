public class RotateArrayKStepsToRight {
    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
        // rotateArray(arr, 3);
        // printArr(arr);

        rotateArray2(arr, 3);
        printArr(arr);
    }

    // Brute Force Approach
    // TC => O(n*k), SC => O(1)
    // public static void rotateArray(int arr[], int k) {
    //     int n = arr.length;
    //     for (int i = 1; i <= k; i++) {
    //         int last = arr[n - 1];
    //         for (int j = n - 1; j > 0; j--) {
    //             arr[j] = arr[j - 1];
    //         }
    //         arr[0] = last;
    //     }
    // }

    // Optimal Approach
    // TC => O(n), SC => O(1)
    public static void rotateArray2(int arr[], int k) {
        reverse(arr, 0, arr.length-1); // reverse full array
        reverse(arr,0,k-1); // reverse 0 to k-1
        reverse(arr,k,arr.length-1); // reverse k to n-1
    }

    public static void reverse(int arr[], int s, int e) {
        while(s<e){
            int temp = arr[s];
            arr[s] = arr[e];
            arr[e]  = temp;
            s++;
            e--;
        }
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
