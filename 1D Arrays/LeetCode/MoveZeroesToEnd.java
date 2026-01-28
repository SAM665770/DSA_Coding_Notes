public class MoveZeroesToEnd {
    public static void main(String args[]){
        int arr[] = {1,5,0,8,9,0,4,5};
        moveZeroes(arr);
        printArr(arr);
    }

    public static void moveZeroes(int arr[]){
        int j=0; // for zero elements
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                j++;
            }
        }
    }
    public static void printArr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
