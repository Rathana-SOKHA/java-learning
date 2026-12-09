package OOP;

public class Interfaces {
    public static void main(String[] args) {
        // System.out.println("Hellow");

        Payment payment1 = new ABAPayment();
        Payment payment2 = new ACLEDAPayment();
        Payment payment3 = new CardPayment();

        payment1.pay(100);
        payment2.pay(200);
        payment3.pay(300);
    }
}

// interface (no constructure, chill class use key word implement)

interface Payment {

    void pay(double amount);
}

class ABAPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paying $" + amount + " through ABA.");
    }
}

class ACLEDAPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paying $" + amount + " through ACLEDA.");
    }
}

class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paying $" + amount + " through Card.");
    }
}
