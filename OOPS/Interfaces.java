package JAVA.OOPS;

// Interface : Blueprint for Class, class can take methods from Interface and define them accordingly

interface Camera { // interface
    // default : public static final
    int megapixels = 52; // can't be changed later & access directly without making instance

    void capture(); // public abstract : by default

    default void frontcapture() { // default method : can be overriden if needed
        System.out.println("Clicked a Selfie!");
    }
}

interface Phone {
    static boolean dial(long num) { // static method : used directly without instance
        if (num > 1000000000l && num < 9999999999l) {
            return true;
        }

        return false;
    }

    void call();
}

class SmartPhone implements Camera, Phone { // Kind of Multiple Inheritance achieved
    @Override
    public void capture() { // can't make less accessible
        System.out.println("Clicks the Photo!");
    }

    @Override
    public void call() { // will remain public
        System.out.println("Calling the Number!");
    }

    void makeCall(long num) { // own method
        // using static method of Phone
        if (Phone.dial(num)) {
            call();
        } else {
            System.out.println("Invalid Number!");
        }
    }
}

public class Interfaces {
    public static void main(String[] args) {
        SmartPhone moto = new SmartPhone();
        moto.capture();
        moto.makeCall(1234567890l);
        moto.makeCall(123456l);
    }
}
