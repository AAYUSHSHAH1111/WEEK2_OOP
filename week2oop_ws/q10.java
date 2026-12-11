package week2oop_ws;

interface Swimable {
    void swim();
}

interface Flies {
    void fly();
}

class Duck implements Swimable, Flies {
    public void swim() {
        System.out.println("Duck swims");
    }

    public void fly() {
        System.out.println("Duck flies");
    }
}

public class q10 {
    public static void main(String[] args) {
        Duck d = new Duck();
        d.swim();
        d.fly();
    }
}