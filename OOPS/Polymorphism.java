package JAVA.OOPS;

// Polymorphism : Many Forms, 
// Two Types of Polymorphism :

// Static / Compile-time Polymorphism : Method Overloading
class Calculator {
    void add(int a, int b) {
        System.out.println(a + b);
    }

    void add(int a, int b, int c) { // Method Overloading : same Name but different Parameters
        System.out.println(a + b + c);
    }
}

// Dynamic / Runtime Polymorphism : Method Overriding
class Country {
    void lang() {
        System.out.println("This country has a Language!");
    }
}

class Ind extends Country {
    void lang() { // Method Overriding : same Name but different working..
        System.out.println("India has Hindi language!");
    }
}

class Swiss extends Country {
    void lang() { // .. in different Classes
        System.out.println("Switzerland has German language!");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.add(543, 2234);
        calc.add(2342, 8234, 24324);

        Country failed = new Ind(); // Upcasting
        Country alive = new Swiss(); // parent Reference to child Object
        failed.lang(); // method decided on runtime..
        alive.lang(); // ..to use as per object
    }
}