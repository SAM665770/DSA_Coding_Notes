

public class ToThePower {
    public static void main(String args[]){
        // System.out.println(pow(2, 10));
        System.out.println(optimizedPower(2, 5));
    }

    public static int pow(int x,int n){
        if(n==0)
        return 1;
        return x*pow(x,n-1);
    }

    public static int optimizedPower(int x,int n){
        if(n==0){
            return 1;
        }
        int halfPower = optimizedPower(x, n/2);
        int halfPowerSq = halfPower*halfPower;

        //check if n is odd
        if(n%2!=0){
            halfPowerSq = x * halfPowerSq;
        }
        return halfPowerSq;
    }  
}
