import java.util.HashSet;

class DIstinctArray {
    public static void main(String args[]) {
        int arr[] = { 1, 1, 1, 3, 3, 4, 3, 2, 4, 2 };
        int arr1[] = { 1, 2, 3, 4 };
        System.out.println(distinctArray(arr));
    }

    // Approach 1 - Brute Force (O(n^2))
    public static boolean distinctArray(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] == arr[j])
                    return true;
            }
        }
        return false;

    }

    // Approach 2 - using Sets (O(n))
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            } else {
                set.add(nums[i]);
            }
        }
        return false;
    }

}