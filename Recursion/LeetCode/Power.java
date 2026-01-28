public class Power {
    public static void main(String[] args){
        // System.out.println(myPow(2,-2));
        // System.out.println(myPow2(2.1, 3));
        System.out.println(myPow3(7, 11));
    }

    // BRUTE FORCE
    // TC = O(N), SC = O(1)
    public static double myPow(double x, int n) {
        long N = n;
        if(N<0){
            x=1.0/x;
            N = -N;
        }

        double result = 1.0;
        for(long i=0;i<N;i++){
            result = result*x;
        }
        return result;
    }


    // Optimized Approach — Fast Exponentiation
    // TC = O(log N), SC = O(1)
    public static double myPow2(double x, int n){
        long N = n;

        // base case
        if(N==0)
        return 1;

        if(N<0){
            x = 1/x;
            N = -N;
        }

        // recursion
        double halfPower = myPow2(x, (int)N/2);
        double halfPowerSq = halfPower*halfPower;

        if(N%2!=0)
        return x*halfPowerSq;
        else
        return halfPowerSq;

    }

    // Optimized (Iterative binary exponentiation)
    // TC = O(log N), SC = O(1)
    public static double myPow3(double x, int n){
        long N=n;
        if(N<0){
            x = 1/x;
            N = -N;
        }

        double res=1.0;
        double current=x;
        while(N!=0){
            if((N&1)==1) 
            res = res*current;
            current = current*current;
            N = N>>1;
        }
        return res;
    }
}
