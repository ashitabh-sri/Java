package JAVA.OOPS;

// Abstraction : Hiding Implementation details and only showing Required stuff

abstract class People {
    abstract void hii(); // method declaration without implementation

    abstract void bye(); // hidden & defined in derived classes accordingly

    void sleep() { // common for all derived classes
        System.out.println("zzz...zzz");
    }
}

class Indian extends People {
    @Override
    void hii() { // defining the method's implementation
        System.out.println("Namaste");
    }

    @Override
    void bye() {
        System.out.println("Dhyan Rakhiega");
    }
}

class American extends People {
    @Override
    void hii() {
        System.out.println("Hello");
    }

    @Override
    void bye() {
        System.out.println("Take Care");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Indian ind = new Indian();
        ind.hii();
        ind.bye();
        ind.sleep();

        American ame = new American();
        ame.hii();
        ame.bye();
        ame.sleep();
    }
}