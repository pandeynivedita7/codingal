public class ArithmeticOperators {
    public static void main(String[] args) {
        // Initializing two numbers
        double a = 15.8; //  datatype int
        double b = 4.9;// datatype int
        // a=30;
        System.out.println("--- Initial Values ---");
        System.out.println("Number 1 (a) = " + a);
        System.out.println("Number 2 (b) = " + b);
        System.out.println("----------------------");

        // 1. Addition (+)
        int sum = a + b;// my fractional value will be ignored because of int datatype
        System.out.println("Addition (a + b)        = " + sum);
        System.out.println("5 + 4 = " + (5 + 4));
        // System.out.println(5 + 4); // This will concatenate instead of adding

        // 2. Subtraction (-)
        int difference = a - b;
        System.out.println("Subtraction (a - b)     = " + difference);

        // 3. Multiplication (*)
        int product = a * b;
        System.out.println("Multiplication (a * b)  = " + product);

        // 4. Division (/) 
        // Note: Integer division discards the remainder
        int quotient = a / b;
        System.out.println("Division (a / b)        = " + quotient);

        // 5. Modulus (%)
        // Note: This returns the remainder of the division
        int remainder = a % b;
        System.out.println("Modulus/Remainder (a % b) = " + remainder);
    }
}