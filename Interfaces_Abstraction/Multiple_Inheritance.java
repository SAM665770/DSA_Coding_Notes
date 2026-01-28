public class Multiple_Inheritance {
    public static void main(String args[]) {
        Bear b = new Bear();
        b.eatGrass();
        b.eatMeat();
    }
}

interface Herbivore {
    void eatGrass();
}

interface Carnivore {
    void eatMeat();
}

class Bear implements Herbivore, Carnivore {
    public void eatGrass() {
        System.out.println("bear eats grass");
    }

    public void eatMeat() {
        System.out.println("bear eats meat");
    }
}