package week2oop_ws;

abstract class Shape {
    abstract void area();
}

class Circle extends Shape {
    void area() {
        System.out.println("Circle area: " + (3.14 * 5 * 5));
    }
}

class Rectangle extends Shape {
    void area() {
        System.out.println("Rectangle area: " + (5 * 4));
    }
}

public class q7 {
    public static void main(String[] args) {
        new Circle().area();
        new Rectangle().area();
    }
}