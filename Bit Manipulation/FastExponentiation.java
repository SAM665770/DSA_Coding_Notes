public class FastExponentiation {
    public static void main(String args[]){
        System.out.println(fastExpo(3,5));
    }

    public static int fastExpo(int n,int a){
        int ans=1;
        while(n>0){
            if((n&1)!=0){ //checking if LSB is equal to 1 or not
                ans = ans*a;
            }
            a=a*a;
            n = n>>1;
        }
        return ans;
    }
}
