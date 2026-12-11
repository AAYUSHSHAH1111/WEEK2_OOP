package week2oop_ws;

class janwar {
    janwar() {
        System.out.println("Animal created");
    }
}

class billa extends Animal {
    billa() {
        super();
        System.out.println("billa created");
    }
}

public class q5 {
    public static void main(String[] args) {
       billa d = new billa();
    }
}