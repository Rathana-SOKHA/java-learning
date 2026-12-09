package OOP;

public class Main {
    public static void main(String[] args) {
        // Create student objects
        Student student = new Student("Rathana", 21);

        student.introduce();

        // Create teacher objects
        Teacher teacher = new Teacher("Y Rady", "IT Engineer");

        teacher.tech();

        // Create back account objects
        BackAccount account = new BackAccount("Rathana", "123456789", 1000.0);
        account.displayAccountInfo();

        account.deposit(500.0);
        account.withdraw(1600.0);
    }

}

