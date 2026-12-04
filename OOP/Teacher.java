package OOP;

public class Teacher {
    // Attributes
    public String name;
    public String subject;

    // Constructor
    public Teacher(String name, String subject) {
        this.name = name;
        this.subject = subject;
    }

    // method
    public void tech() {
        System.out.println("Hello, my name is " + name + " and I teach " + subject + ".");
    }
}
