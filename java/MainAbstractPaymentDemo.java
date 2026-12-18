// Abstract class defining the common structure
abstract class PaymentProcessor { // Abstract class cannot be instantiated directly
    // Concrete method: Common logic shared by all payment methods
    public void processTransaction(double amount) {// Template method pattern
        System.out.println("Validating account balance...");
        System.out.println("Securing connection to server...");
        
        // Call the abstract method (defined by subclasses)
        executePayment(amount);
        
        System.out.println("Transaction logged. Sending receipt to user.\n");
    }

    // Abstract method: Forces subclasses to implement their specific payment logic
    protected abstract void executePayment(double amount);// access modifier can be protected or public, but not private
}

// Subclass for Credit Card payments
class CreditCardProcessor extends PaymentProcessor {// Concrete implementation of the abstract method
    @Override
    protected void executePayment(double amount) {// Overriding the abstract method to provide specific behavior for credit card payments
        System.out.println("Charging $" + amount + " to Credit Card via merchant gateway.");
    }
}

// Subclass for PayPal payments
class PayPalProcessor extends PaymentProcessor {//
    @Override
    protected void executePayment(double amount) {
        System.out.println("Redirecting to PayPal api. Deducting $" + amount + " from digital wallet.");
    }
}

// Main class to run the execution
public class MainAbstractPaymentDemo {
    public static void main(String[] args) {
        // You cannot do: PaymentProcessor p = new PaymentProcessor(); 

        PaymentProcessor card = new CreditCardProcessor();
        PaymentProcessor paypal = new PayPalProcessor();

        System.out.println("--- Processing Credit Card ---");
        card.processTransaction(150.00);

        System.out.println("--- Processing PayPal ---");
        paypal.processTransaction(45.50);
    }
}
