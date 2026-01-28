package PracticeQuestions;

public class Ques_1 {
    public static void main(String args[]){
        System.out.println(toThePowerOfX(5));
    }

    public static int toThePowerOfX(int x){
        int ans=1;
        int a=x;
        while(x>0){
            if((x&1)!=0){
                ans=ans*a;
            }
            a=a*a;
            x=x>>1;
        }
        return ans;
    }
}
