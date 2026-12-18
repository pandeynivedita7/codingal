// Parent Class
class BankAccount {
    String accountHolder;// variable 
    double balance;

    // Constructor
    BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Display account details
    void displayDetails() {// SOP
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: ₹" + balance);
    }
}

// Child Class
class BankDeposit extends BankAccount {// child class extends parents class
    double depositAmount;

    // Constructor
    BankDeposit(String accountHolder, double balance, double depositAmount) {
        super(accountHolder, balance);//Super keyword( variable name of parent class )
        this.depositAmount = depositAmount;// variable name of child class
    }

    // Deposit money
    void deposit() {// method of child class
        balance += depositAmount;// SOP
        System.out.println("Deposited Amount: ₹" + depositAmount);
        System.out.println("Updated Balance: ₹" + balance);
    }
}

// Main Class
public class MainBank {
    public static void main(String[] args) {

        // Create object of child class
        BankDeposit customer = new BankDeposit("Nivedita", 10000, 5000);// object of child class

        // Call inherited method
        customer.displayDetails();// object name.method name

        // Call child class method
        customer.deposit();// object name.method name
    }
}