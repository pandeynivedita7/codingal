public class SpecialSavingsDriver {

    public static void main(String[] args) {

        SpecialSavings saver1 = new SpecialSavings(2000.00);
        SpecialSavings saver2 = new SpecialSavings(12000.00);

        System.out.println("===== INITIAL ACCOUNTS =====");

        saver1.print();
        System.out.println();
        saver2.print();

        // Valid Deposit
        System.out.println("\n===== VALID DEPOSIT =====");

        boolean result = saver1.deposit(9000);

        System.out.println("Deposit $9000 : " + result);
        saver1.print();

        // Invalid Deposit
        System.out.println("\n===== INVALID DEPOSIT =====");

        result = saver1.deposit(-500);

        System.out.println("Deposit -500 : " + result);

        // Valid Withdrawal
        System.out.println("\n===== VALID WITHDRAWAL =====");

        result = saver2.withdraw(500);

        System.out.println("Withdraw $500 : " + result);
        saver2.print();

        // Invalid Withdrawal
        System.out.println("\n===== INVALID WITHDRAWAL =====");

        result = saver2.withdraw(50000);

        System.out.println("Withdraw $50000 : " + result);

        // Interest Calculation
        System.out.println("\n===== MONTHLY INTEREST =====");

        double interest1 = saver1.calculateMonthlyInterest();
        double interest2 = saver2.calculateMonthlyInterest();

        System.out.printf("Saver1 Interest : $%.2f%n", interest1);
        saver1.print();

        System.out.println();

        System.out.printf("Saver2 Interest : $%.2f%n", interest2);
        saver2.print();

        // Polymorphism
        System.out.println("\n===== POLYMORPHISM =====");

        SavingsAccount account1 = new SavingsAccount(5000);
        SavingsAccount account2 = new SpecialSavings(15000);

        SavingsAccount.modifyInterestRate(0.04);

        System.out.printf("SavingsAccount Interest : $%.2f%n",
                account1.calculateMonthlyInterest());

        System.out.printf("SpecialSavings Interest : $%.2f%n",
                account2.calculateMonthlyInterest());
    }
}