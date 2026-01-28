import java.util.ArrayList;
import java.util.HashSet;

public class UnionOfArrays {
    public static void main(String args[]) {
        int arr1[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int arr2[] = { 2, 3, 4, 4, 5, 11, 12 };
        // System.out.println(union(arr1, arr2));
        System.out.println(findUnion(arr1, arr2));
    }

    // Brute Force Approach
    // Time Compleixty : O( (m+n)log(m+n)
    public static HashSet<Integer> union(int arr1[], int arr2[]) {
        int n = arr1.length;
        int m = arr2.length;
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            set.add(arr1[i]);
        }
        for (int i = 0; i < m; i++) {
            set.add(arr2[i]);
        }
        return set;
    }

    // Optimal Approach (Tow-Pointer Approach)
    // Time Complexity => O(n+m)
    // Space Complexity => O(n+m) [When all elements are unique in both arrays]
    public static ArrayList<Integer> findUnion(int arr1[], int arr2[]) {
        int n = arr1.length;
        int m = arr2.length;
        int i = 0, j = 0; // pointers
        ArrayList<Integer> Union = new ArrayList<>(); // Union ArrayList
        while (i < n && j < m) {
            if (arr1[i] <= arr2[j]) // Case 1 and 2
            {
                if (Union.size() == 0 || Union.get(Union.size() - 1) != arr1[i])
                    Union.add(arr1[i]);
                i++;
            } else // case 3
            {
                if (Union.size() == 0 || Union.get(Union.size() - 1) != arr2[j])
                    Union.add(arr2[j]);
                j++;
            }
        }
        while (i < n) // IF any element left in arr1
        {
            if (Union.get(Union.size() - 1) != arr1[i])
                Union.add(arr1[i]);
            i++;
        }
        while (j < m) // If any elements left in arr2
        {
            if (Union.get(Union.size() - 1) != arr2[j])
                Union.add(arr2[j]);
            j++;
        }
        return Union;
    }
}
