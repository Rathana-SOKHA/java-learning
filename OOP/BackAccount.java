package OOP;

public class BackAccount {
    // Attributes
    public String accountHolder;
    private String accountNumber;
    private double balance;

    // Constructor
    public BackAccount(String accountHolder, String accountNumber, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;

        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("Initial balance cannot be negative.");
        }
        
    }

    


}




