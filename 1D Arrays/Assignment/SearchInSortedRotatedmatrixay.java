

public class SearchInSortedRotatedmatrixay {
    public static void main(String args[]) {
        int nums[] = { 4, 5, 6, 7, 0, 1, 2 };
        int nums1[] = { 40, 50, 10, 20, 30 };
        int nums2[] = { 1 };
        System.out.println(searchSortedRotatedmatrixay(nums, 3));
    }

    // Time Complexity => O(log n)
    public static int searchSortedRotatedmatrixay(int[] matrix, int target) {
        int n = matrix.length;
        int s = 0;
        int e = n - 1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (target == matrix[mid])
                return mid;

            else if (matrix[s] <= matrix[mid]) {
                if (target >= matrix[s] && target <= matrix[mid])
                    e = mid - 1;
                else
                    s = mid + 1;
            } else {
                if (target >= matrix[mid + 1] && target <= matrix[e])
                    s = mid + 1;
                else
                    e = mid - 1;
            }
        }
        return -1;
    }
}
