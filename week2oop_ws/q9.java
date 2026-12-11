package week2oop_ws;

interface Runnable {
    void run();
}

class Cart implements Runnable {
    public void run() {
        System.out.println("Car is running");
    }
}

public class q9 {
    public static void main(String[] args) {
        Cart c = new Cart();
        c.run();
    }
}