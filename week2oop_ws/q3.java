package week2oop_ws;

class Anima{
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Anima {
    void sound() {
        System.out.println("Bark");
    }
}

class Cat extends Anima{
    void sound() {
        System.out.println("Meow");
    }
}

public class q3 {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        c.sound();
    }
}