package PracticeQuestions;

public class Ques_2 {
    public static void main(String args[]){
        int x=3,y=4;
        System.out.println("Before swap: x="+x+" and y="+y);
        x=x^y; // x=7
        y=x^y; // y=3
        x=x^y; // x=4
        System.out.println("After swap: x="+x+" and y="+y);
        
    }
}
