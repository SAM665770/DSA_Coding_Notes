public class QuickSort {
    public static void main(String args[]) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        quickSort(arr, 0, arr.length - 1);
        printmatrix(arr);
    }

    public static void quickSort(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }
   
        // last element
        // int pIdx = partition(arr, si, ei);
        int pIdx = partition2(arr, si, ei);
        quickSort(arr, si, pIdx - 1); // left
        quickSort(arr, pIdx + 1, ei); // right
    }

    // taking last element as pivot
    public static int partition(int arr[], int si, int ei) {
        int pivot = arr[ei];
        int i = si - 1; // to make space for elements smaller than pivot

        for (int j = si; j < ei; j++) {
            if (arr[j] <= pivot) {
                i++;
                // swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        // putting pivot in right place
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;
        return i;
    }

    // taking first element as pivot
    public static int partition2(int[] arr,int si,int ei){
        int pivot = arr[si];
        int i=si,j=ei;
        while(i<j){
            while(arr[i]<=pivot && i<=ei-1)
            i++;
            while(arr[j]>pivot && j>=si+1)
            j--;
            if(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[j];
        arr[j] = arr[si];
        arr[si] = temp;
        return j;
    }

    public static void printmatrix(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
