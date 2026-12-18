public class SavingsAccount {

    // Instance Variable
    private double savingsBalance;

    // Static Variable (shared by all objects)
    private static double annualInterestRate;

    // Default Constructor
    public SavingsAccount() {
        savingsBalance = 0.0;
    }

    // Overloaded Constructor
    public SavingsAccount(double savingsBalance) {
        if (savingsBalance >= 0) {
            this.savingsBalance = savingsBalance;
        } else {
            this.savingsBalance = 0.0;
            System.out.println("Invalid opening balance. Balance set to 0.");
        }
    }

    // Protected Getter
    protected double getSavingsBalance() {
        return savingsBalance;
    }

    // Protected Setter
    protected void setSavingsBalance(double savingsBalance) {
        if (savingsBalance >= 0) {
            this.savingsBalance = savingsBalance;
        }
    }

    // Calculate Monthly Interest
    public double calculateMonthlyInterest() {

        double monthlyInterest =
                savingsBalance * annualInterestRate / 12;

        savingsBalance += monthlyInterest;

        return monthlyInterest;
    }

    // Modify Interest Rate
    public static void modifyInterestRate(double newInterestRate) {

        if (newInterestRate >= 0) {
            annualInterestRate = newInterestRate;
        } else {
            System.out.println("Interest rate cannot be negative.");
        }
    }

    // Print Account Details
    public void print() {

        System.out.printf("Current Balance : $%.2f%n", savingsBalance);
        System.out.printf("Annual Interest : %.2f%%%n",
                annualInterestRate * 100);
    }
}