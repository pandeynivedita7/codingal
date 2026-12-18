public class SpecialSavings extends SavingsAccount {

    // Default constructor
    public SpecialSavings() {
        super();
    }

    // Overloaded constructor
    public SpecialSavings(double savingsBalance) {
        super(savingsBalance);
    }

    // Override monthly interest
    @Override
    public double calculateMonthlyInterest() {

        double rate;

        if (getSavingsBalance() > 10000)
            rate = 0.10;
        else
            rate = 0.04;

        double interest = getSavingsBalance() * rate / 12;

        setSavingsBalance(getSavingsBalance() + interest);

        return interest;
    }

    // Print account information
    @Override
    public void print() {

        System.out.printf("Balance : $%.2f%n", getSavingsBalance());

        if (getSavingsBalance() > 10000)
            System.out.println("Interest Rate : 10%");
        else
            System.out.println("Interest Rate : 4%");
    }
}