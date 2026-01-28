public class ReverseArray {
    public static void main(String args[]) {
        int arr[] = { 5,2,9,0,-1 };
        // reverseArray(arr, 0, arr.length - 1);
        reverseArray2(arr, 0);
    }

    // Using two pointers
    public static void reverseArray(int arr[], int l, int r) {
        // base case
        if (l >= r) {
            printArr(arr);
            return;
        }

        // recursion
        swap(arr, l, r);
        reverseArray(arr, l + 1, r - 1);

    }

    // Using single pointer
    public static void reverseArray2(int arr[],int i){
        int n = arr.length;

        // base case
        if(i>=n/2){
            printArr(arr);
            return;
        }

        // recursion
        swap(arr,i,n-i-1);
        reverseArray2(arr, i+1);
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
