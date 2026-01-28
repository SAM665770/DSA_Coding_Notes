public class SquareOfSortedArray {
    // TC = O(n), SC = O(n)
    public static void squareOfSortedArray(int[] nums) {
        int res[] = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;
        int idx = nums.length - 1;
        while (left <= right) {
            int leftSq = nums[left] * nums[left];
            int rightSq = nums[right] * nums[right];
            if (leftSq >= rightSq) {
                res[idx--] = leftSq;
                left++;
            } else {
                res[idx--] = rightSq;
                right--;
            }
        }
        // return res;
        printArr(res);
    }

    public static void printArr(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String args[]) {
        int arr[] = { -7, -3, 2, 3, 11 };
        squareOfSortedArray(arr);
    }
}
