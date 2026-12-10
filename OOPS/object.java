package JAVA.OOPS;

public class object {
    public static void main(String[] args) {
        // Object - instance of class
        Car car1 = new Car();
        car1.name = "Koenigsegg Jesko Absolut"; // assigning attributes
        car1.topspeed = 330;
        car1.drive(); // using methods of class

        Car car2 = new Car();
        car2.drive();
    }
}