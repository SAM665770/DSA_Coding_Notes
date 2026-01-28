public class Abstract {
    public static void main(String args[]) {
        Dog d = new Dog();
        d.walk();

        Horse h = new Horse();
        h.walk();
    }
}

abstract class Animal {
    void eat() {
        System.out.println("animal eats");
    }

    abstract void walk();
}

class Dog extends Animal {
    void walk() {
        System.out.println("dog walks on 2 legs");
    }
}

class Horse extends Animal {
    void walk() {
        System.out.println("horse walks on 4 legs");
    }
}