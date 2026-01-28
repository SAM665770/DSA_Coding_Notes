// Print Nth row of 

public class Variation2 {
    public static void main(String args[]){
        int n=6;
        printNthRow(n);
    }

    public static void printNthRow(int n){
        int ans=1;
        System.out.print(ans+" ");
        for(int i=1;i<n;i++){
            ans = ans * (n-i);
            ans = ans/i;
            System.out.print(ans+" ");
        }
    }
}
