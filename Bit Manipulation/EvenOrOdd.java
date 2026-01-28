public class EvenOrOdd {
    public static void main(String args[]){
        evenOrOdd(3);
        evenOrOdd(5);
        evenOrOdd(14);
        evenOrOdd(18);
    }

    public static void evenOrOdd(int n){
        int bitMask = 1;
        if((n & bitMask)==0)
        System.out.println("even");
        else
        System.out.println("odd");
    }
}
