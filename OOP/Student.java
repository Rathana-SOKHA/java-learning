package OOP;

public class Student {
    // Attributes
    public String name;
    public int age;

    // Contructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void introduce() {
        System.out.println("Hello, my name is " + name + " and I am " + age + " years old.");
    }
}
