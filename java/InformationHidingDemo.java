class BankAccount {// The BankAccount class represents a simple bank account with basic operations such as deposit, withdraw, and checking the balance. It encapsulates the balance data member to ensure controlled access and modification.
    private double balance = 10000;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class InformationHidingDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();

        account.deposit(5000);
        account.withdraw(2000);

        System.out.println("Balance: " + account.getBalance());

        // Not allowed:
        // account.balance = 50000; // Compilation Error
    }
}