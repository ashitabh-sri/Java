package JAVA.OOPS;

public class Encapsulation {
    // Encapsulation : bundle the data like capsule + protected data
    private String name; // private : only accessible within the class
    private int salary;

    // Setter
    public void setName(String name) {
        this.name = name; // this : for the current object
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // Getter
    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        Encapsulation person1 = new Encapsulation();
        person1.setName("Ashitabh Srivastava");
        person1.setSalary(100000);
        System.out.println(person1.getName() + " has a salary of " + person1.getSalary() + " (1 Lakh/month!)");
    }
}