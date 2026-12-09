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

        Calculator calculator = new Calculator();

        System.out.println(calculator.add(10, 20));

        System.out.println(calculator.add(10, 20, 30));

        System.out.println(calculator.add(10.5, 20.5));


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