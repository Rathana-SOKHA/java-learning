// package OOP;

// public class Encapsulation {
//     // Encapsulation mean hiding the data and providing access through methods
//     // Access modifiers use to control where classes, attributes, constructor, and methods can be accessed.
//     // public: accessible from anywhere
//     // private: accessible only within the class
//     // protected: accessible within the package and subclasses
//     // default: accessible within the package

//     // When an attribute is private, other classes cannot access it directly.
//     // we use getter and setter methods to access and update the value of private attributes.

//     public static void main(String[] args) {
//         System.out.println("Encapsulation in Java");

//         // Create Student Object
//         EncapsulatedStudent student = new EncapsulatedStudent("Rathana", 21, "rathana@gmail.com");

//         // Update student information
//         student.setName("Vannak");
//         student.setAge(22);
//         student.setEmail("vannak@gmail.com");

//         // Display student information
//         System.out.println("Name: " + student.getName());
//         System.out.println("Age: " + student.getAge());
//         System.out.println("Email: " + student.getEmail());
//     }
// }

// // Exercise1: Student Encapsulation
// class EncapsulatedStudent {
//     // Attributes
//     private String name;
//     private int age;
//     private String email;

//     // Constructor
//     EncapsulatedStudent(String name, int age, String email) {
//         setName(name);
//         setAge(age);
//         setEmail(email);
//     }

//     // Name Getter and Setter
//     public String getName() {
//         return name;
//     }

//     public void setName(String name) {
//         if (name != null && !name.trim().isEmpty()) {
//             this.name = name;
//         } else {
//             System.out.println("Name cannot be empty.");
//         }
//     }

//     // Age Getter and Setter
//     public int getAge() {
//         return age;
//     }

//     public void setAge(int age) {
//         if (age >= 1 && age <= 120) {
//             this.age = age;
//         } else {
//             System.out.println("Age must be between 1 and 120.");
//         }
//     }

//     // Email Getter and Setter
//     public String getEmail() {
//         return email;
//     }

//     public void setEmail(String email) {
//         if (email != null && !email.trim().isEmpty()) {
//             this.email = email;
//         } else {
//             System.out.println("Email cannot be empty.");
//         }
//     }
// }


// please learn Encapsulation in java with me together. 

package OOP;

public class Encapsulation {
    public static void main(String[] args) {
        // System.out.println("Hello World");

        // create student object
        Student student = new Student("Rathana", 21, "rathanacoder@gmail.com");
            

    }
}

class Student {
    // attribute
    private String name;
    private int age;
    private String email;

    // Constructure
    public Student(String name, int age, String email) {
        setName(name);
        setAge(age);
        setEmail(email);
    }

    // Name Getter and Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    // Age Getter and Setter
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 1 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Age must between 1 and 120");
        }
    }

    // Email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email != null && !email.trim().isEmpty()) {
            this.email = email;
        } else {
            System.out.println("Email cannot be empty");
        }
    }
}