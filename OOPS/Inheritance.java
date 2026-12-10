package JAVA.OOPS;

// Inheritance : child class Inherits from parent class
// JAVA supports these below types of Inheritance :

// Single Inheritance : single child Inherits from single parent
// Base Class
class Animal {
    void eat() {
        System.out.println("Animal eats food...");
    }
}

// Derived Class
class Lion extends Animal {
    void roar() {
        System.out.println("Lion roars in jungle!");
    }
}

// Hierarchial Inheritance : two child Inherits from (same) single parent
class Cat extends Animal {
    void meow() {
        System.out.println("Cat meows in wild!");
    }
}

// Multi-level Inheritance : class inherits from the parent of his parent class
class Parent {
    void human() {
        System.out.println("This is Human!");
    }

    void old() {
        System.out.println("He is 60 years old!");
    }
}

class Child extends Parent {
    void adult() {
        System.out.println("He is 30 years old!");
    }
}

class GrandChild extends Child {
    void newborn() {
        System.out.println("He is 1 year old!");
    }
}

// Multiple Inheritance : single child inherits from multiple parent
// doen't supported by JAVA, supported in C++

public class Inheritance {
    public static void main(String[] args) {
        Lion sherkhan = new Lion();
        sherkhan.eat(); // Inherited method from Base class
        sherkhan.roar(); // own method

        Cat billi = new Cat();
        billi.eat(); // Hierarchial Inherited method from Base class like sherkhan
        billi.meow();

        Parent David = new Parent();
        David.human();
        David.old();
        Child Mark = new Child();
        Mark.human();
        Mark.adult();
        GrandChild Ayyob = new GrandChild();
        Ayyob.human();
        Ayyob.newborn();
    }
}