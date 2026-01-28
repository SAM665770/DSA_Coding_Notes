public class SearchRotatedSortedmatrixay {
    public static void main(String[] args) {
        int matrix[] = { 4, 5, 6, 7, 0, 1, 2 };
        // System.out.println(findElement(matrix, 6));
        System.out.println(search(matrix, 0, 0, matrix.length - 1));
    }

    // using a single loop
    public static int findElement(int matrix[], int target) {
        int s = 0;
        int e = matrix.length - 1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (matrix[mid] == target)
                return mid;
            else if (matrix[s] <= matrix[mid]) {
                if (target >= matrix[s] && target <= matrix[mid])
                    e = mid - 1;
                else
                    s = mid + 1;
            } else {
                if (target > matrix[mid] && target <= matrix[e])
                    s = mid + 1;
                else
                    e = mid - 1;
            }
        }
        return -1;
    }

    // using recursion
    public static int search(int matrix[], int target, int s, int e) {
        // base case
        if (s > e) {
            return -1;
        }

        // kaam
        int mid = s + (e - s) / 2;

        // case FOUND
        if (matrix[mid] == target)
            return mid;

        // mid on L1
        if (matrix[s] <= matrix[mid]) {
            // case a: left
            if (matrix[s] <= target && target <= matrix[mid]) {
                return search(matrix, target, s, mid);
            } else {
                // case b: right
                return search(matrix, target, mid + 1, e);
            }
        }

        // mid on L2
        else {
            // case c: right
            if (matrix[mid] <= target && target <= matrix[e]) {
                return search(matrix, target, mid + 1, e);
            } else {
                // case d: left
                return search(matrix, target, s, mid - 1);
            }
        }

    }
}
