import java.util.*;

public class PrintAllSubsets {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3 };
        ArrayList<ArrayList<Integer>> subsets = printSubsets(arr);
        for (ArrayList<Integer> subset : subsets) {
            System.out.println(subset);
        }
    }

    public static ArrayList<ArrayList<Integer>> printSubsets(int arr[]) {
        ArrayList<ArrayList<Integer>> finalList = new ArrayList<>();
        int n = arr.length;
        for (int i = 0; i < (1 << n); i++) {
            ArrayList<Integer> list = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                if ((i & (1 << j)) != 0)
                    list.add(arr[j]);
            }
            finalList.add(list);
        }
        return finalList;
    }

}
