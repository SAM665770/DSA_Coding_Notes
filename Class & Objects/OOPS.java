public class OOPS {
    public static void main(String args[]) {
        Pen p1 = new Pen();
        p1.setColor("blue");
        System.out.println(p1.color);

        BankAccount myAcc = new BankAccount();
        myAcc.setPassword("abcd1234");
        System.out.println(myAcc.getPassword());
    }

}

class BankAccount {
    private String password;

    String getPassword() {
        return this.password;
    }

    void setPassword(String pwd) {
        password = pwd;
    }
}

class Pen {
    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}