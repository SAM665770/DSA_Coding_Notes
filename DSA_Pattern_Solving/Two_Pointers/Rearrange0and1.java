public class Rearrange0and1 {
    public static void segregate0and1(int[] arr) {
        int n = arr.length;
        int s = 0;
        int e = n - 1;
        while (s < e) {
            if (arr[s] == 0) {
                s++;
            } else if (arr[e] == 1) {
                e--;
            } else {
                // swap
                int temp = arr[s];
                arr[s] = arr[e];
                arr[e] = temp;
                s++;
                e--;
            }
        }
    }

    public static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String args[]) {
        int arr[] = {0,1,1,1,0,0,0,1};
        segregate0and1(arr);
        printArr(arr);
    }
}
