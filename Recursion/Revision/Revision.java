public class Revision {
    public static void main(String[] args){
        // printDecOrder(10);
        // printIncOrder(10);
        // System.out.println(getFactorial(5));
        // System.out.println(sumOfFirstNNumbers(10));
        // System.out.println(nthFibonacciNumber(6));

        int arr[] = {1,2,3,4,5};
        int arr1[] = {1,2,0,-1,0};
        // System.out.println(isSorted(arr1, 0));

        // System.out.println(firstOcc(arr1, 0, -1));
        System.out.println(lastOcc(arr1, 0, 0));
        
    }

    public static void printDecOrder(int n){
        // base case
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        // kaam
        System.out.print(n+" ");
        printDecOrder(n-1);
    }

    public static void printIncOrder(int n){
        // base case
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        // kaam 
        printIncOrder(n-1);
        System.out.print(n+" ");
    }

    public static int getFactorial(int n){
        // base case
        if(n==0)
        return 1;
        // recursion
        return n * getFactorial(n-1);
    }

    public static int sumOfFirstNNumbers(int n){
        // base case
        if(n==1)
        return 1;

        // recursion
        return n + sumOfFirstNNumbers(n-1);
    }

    public static int nthFibonacciNumber(int n){
        // base case
        if(n==0 || n==1)
        return n;

        // recursion
        return nthFibonacciNumber(n-1)+nthFibonacciNumber(n-2);
    }

    public static boolean isSorted(int arr[],int i){
        if(i==arr.length-1)
        return true;
        else if(arr[i+1]<arr[i])
        return false;
        else
        return isSorted(arr, i+1);
    }

    public static int firstOcc(int arr[],int i,int ele){
        if(i==arr.length)
        return -1;
        else if(arr[i]==ele)
        return i;
        else
        return firstOcc(arr, i+1, ele);
    }

    public static int lastOcc(int arr[],int i,int ele){
        if(i==arr.length)
        return -1;
        int isFound = lastOcc(arr, i+1, ele);
        if(isFound == -1 && arr[i]==ele){
            return i;
        }
        return isFound;
    }


}
