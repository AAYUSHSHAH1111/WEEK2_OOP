package week2oop_ws;

class Vehcle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class  bike extends Vehcle {
    void start() {
        super.start();
        System.out.println("bike started");
    }
}

public class q6 {
    public static void main(String[] args) {
        bike c = new bike();
        c.start();
    }
}