class Calculator {

    // Method with 2 parameters
    void add(int a, int b) {
        System.out.println("Sum = " + (a + b));
    }

    // Method with 3 parameters
    void add(int a, int b, int c) {
        System.out.println("Sum = " + (a + b + c));
    }
}

public class MainCalculator {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        c.add(10, 20);
        c.add(10, 20, 30);
    }
}