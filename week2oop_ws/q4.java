package week2oop_ws;

interface Flyable {
    void fly();
}

class Animal {
    void eat() {
        System.out.println("Animal eats");
    }
}

class Eagle extends Animal implements Flyable {
    public void fly() {
        System.out.println("Eagle flies");
    }
}

public class q4 {
    public static void main(String[] args) {
        Eagle e = new Eagle();
        e.eat();
        e.fly();
    }
}