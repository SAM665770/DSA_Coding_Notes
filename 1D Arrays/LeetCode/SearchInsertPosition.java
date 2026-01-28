//  https://leetcode.com/problems/search-insert-position/description/?envType=problem-list-v2&envId=array



public class SearchInsertPosition {
    public static void main(String args[]) {
        int nums[] = { 1, 3, 5, 6 };
        int target = 7;
        System.out.println(searchInsertPosition(nums, target));

    }

    public static int searchInsertPosition(int arr[], int target) {
        int s = 0;
        int e = arr.length - 1;
        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] == target)
                return mid;
            else if (target > arr[mid])
                s = mid + 1;
            else 
                e = mid - 1;

        }
        return s;
    }
}
