// Parent Class
class Bank {
    void interestRate() {
        System.out.println("Bank Interest Rate: 5%");
    }
}

// Child Class
class SBI extends Bank {
    @Override
    void interestRate() {
        System.out.println("SBI Interest Rate: 6.5%");
    }
}

// Main Class
public class MainBankOverriding {
    public static void main(String[] args) {

        SBI customer = new SBI();

        // Calls overridden method
        customer.interestRate();
    }
}