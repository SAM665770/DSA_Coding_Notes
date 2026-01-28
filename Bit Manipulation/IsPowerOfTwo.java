public class IsPowerOfTwo {
    public static void main(String args[]){
        System.out.println(isPowerofTwo(16));
    }

    public static boolean isPowerofTwo(int n){
        return (n&(n-1))==0;
    }
}
