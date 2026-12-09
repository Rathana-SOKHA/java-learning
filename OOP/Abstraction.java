package OOP;

public class Abstraction {
    // Abstraction mean hiding implementation details and exposting only essential functionality
    // 1. Abstract class is a class cannot be instantiated directly.

    public static void main(String[] args) {
        
        // create object
        Dog dog = new Dog("Kiki");
        Cat cat = new Cat("Kaka");

        dog.makeSound();
        dog.sleep();
        cat.makeSound();
        cat.sleep();
    }
}

// Abstract class
abstract class Animal {

    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // abstract methood (don't have body, and child class must implement)
    public abstract void makeSound();

    public void sleep() {
        System.out.println(getName() + " is sleeping...");
    }
}

class  Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " say: Woof!");
    }
}

class  Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " say: Meww!");
    }
}
