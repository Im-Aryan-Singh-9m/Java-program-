class BankAccount {
    private String name;
    private double balance;

    BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(amount + " deposit ho gaya");
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println(amount + " nikal gaya");
        } else {
            System.out.println("Balance kam hai");
        }
    }

    void showBalance() {
        System.out.println(name + " ka balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Aryan", 5000);
        acc.showBalance();
        acc.deposit(2000);
        acc.withdraw(1000);
        acc.showBalance();
    }
}
