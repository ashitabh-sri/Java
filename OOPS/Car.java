package JAVA.OOPS;

// Class : Blueprint for object

// Access modifiers : 
// public : can be accessed inside or outside of class
// protected : can be accessed anywhere except outside class
// default : can be accessed within class or package only
public class Car {
    // Fields
    String name;
    int topspeed;

    // Constructor : assign default or given values to fields
    public Car() {
        name = "model";
        topspeed = 0;
    }

    // Method : performs operations on object
    void drive() {
        System.out.println("Driving the " + name + " car at top speed of " + topspeed + " mph!");
    }
}