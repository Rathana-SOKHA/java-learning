package OOP;

public class Inheritance {
    // Inherritance allows one class to reuse the attributes and methods of other class.
    // super() calls the parent constructor
    // if child class need to change how an inherrited method behaves, please using methood overriding by key word @override

    public static void main (String[] args) {
        // System.out.println("Hello World");

        // Client client = new Client(1, "Rathana", "rathana@gmail.com");

        // client.displayInfo();
        // client.displayRole();
        // client.postJob();

        // Freelancer freelancer = new Freelancer(2, "Ya", "ya@gmail.com");

        // freelancer.displayInfo();
        // freelancer.displayRole();
        // freelancer.submitProposal();

        // Exercise 1
        SchoolStudent student = new SchoolStudent("Rathana", 21);
        student.displayInfo();
        student.study();

        SchoolTeacher teacher = new SchoolTeacher("Y Rady", 30);
        teacher.displayInfo();
        teacher.tech();
    }
}

// parent class
class User {
    private int id;
    private String name;
    private String email;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
    }

    // learn method overiding just create method displayRole
    public void displayRole() {
        System.out.println("Role: General Role");
    }

    public String getName() {
        return name;
    }
}

// child class
class Client extends User {
    
    public Client(int id, String name, String email) {
        super(id, name, email);
    }

    public void postJob() {
        System.out.println(getName() + " is posting a job.");
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Client Role");
    }
}

// child class
class Freelancer extends User {
    public Freelancer(int id, String name, String email) {
        super(id, name, email);
    }

    public void submitProposal() {
        System.out.println(getName() + " is submitting a proposal.");
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Freelancer Role");
    }
}

// =======================

// Exercise1 : Persion Management

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void displayInfo() {
        System.out.println("Name : " + getName());
        System.out.println("Age : " + getAge());
    }
}

class SchoolStudent extends Person {

    public SchoolStudent(String name, int age) {
        super(name, age);
    }

    public void study() {
        System.out.println(getName() + " is studying");
    }
    
}

class SchoolTeacher extends Person {

    public SchoolTeacher(String name, int age) {
        super(name, age);
    }

    public void tech() {
        System.out.println(getName() + " is teching");
    }
    
}