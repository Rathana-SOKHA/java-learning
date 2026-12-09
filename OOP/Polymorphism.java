package OOP;

// Polymorphism mean one thing can take many forms.
// if we have 3 user types like Client, Freelancer, Admin, we can call the same method, displayInfo(), and each class can provide its own behavior.
// 2 type of polymorphism 
// - Compile-time polymorphism (Method Overloading)
// - create multiple method with the same name but difference parameter lists.
// - Runtime polymorphism (Method Overriding)
// - happend when child class provides its own implementation of an inherited method.

public class Polymorphism {
    public static void main(String[] args) {
        // System.out.println("Hello Polymorphism");

        // Calculator calculator = new Calculator();

        // System.out.println(calculator.add(10, 20));

        // System.out.println(calculator.add(10, 20, 30));

        // System.out.println(calculator.add(10.5, 20.5));

        // create employee object
        Employee developer = new Employee("Rathana", 1000);
        Employee manager = new Employee("Sreydeth", 2000);

        // store object in Employee array
        Employee[] employees = {developer, manager};

        // loop through the array
        for (Employee emp : employees) {

            System.out.println("Name: " + emp.getName());
            System.out.println("Salary: $" + emp.getSalary());
            System.out.println("Bonus: $" + emp.calculateBonus());

            System.out.println("--------------------");
        }

    }
}

// example of method overloading

class Calculator {
    public int add (int a, int b) {
        return a + b;
    }

    public int add (int a, int b, int c) {
        return a + b + c;
    }

    public double add (double a, double b) {
        return a + b;
    }
} 


// =====================
// Exercise: Employee System

class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public double calculateBonus() {
        return 0;
    }
}

// child class
class Developer extends Employee {

    public Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double  calculateBonus() {
        return getSalary() * 0.10;
    }
    
}

// child class
class Manager extends Employee {

    public Manager(String name, double salary) {
        super(name, salary);
    }

    public double calculateBonus() {
        return getSalary() * 0.20;
    }
}