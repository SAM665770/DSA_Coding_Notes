package Inheritance;

public class Inheritance {
    public static void main(String args[]) {
        Puppy obj = new Puppy();
        obj.eat();
        obj.bark();
    }
}

class Animal {
    String color;

    void eat() {
        System.out.println("eats");
    }

    void breathe() {
        System.out.println("breathes");
    }
}

class Dog extends Animal {
    int legs;

    void bark() {
        System.out.println("dog barks");
    }
}

class Puppy extends Dog {
    void bark() {
        System.out.println("puppy barks");
    }
}
