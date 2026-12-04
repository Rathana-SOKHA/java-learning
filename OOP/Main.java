package OOP;

public class Main {
    public static void main(String[] args) {
        // Create student objects
        Student student = new Student("Rathana", 21);

        student.introduce();

        // Create teacher objects
        Teacher teacher = new Teacher("Y Rady", "IT Engineer");

        teacher.tech();
    }

}

