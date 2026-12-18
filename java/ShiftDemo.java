public class ShiftDemo {
    public static void main(String[] args) {
        
        // --- LEFT SHIFT (<<) ---
        int number1 = 5;
        int leftShiftResult = number1 << 2; // Shifts bits left by 2
        int leftShiftResult2 = number1 << 1; // Shifts bits left by 1
        int leftShiftResult3 = number1 << 3; // Shifts bits left by 3
        
        System.out.println("--- Left Shift ---");
        System.out.println("Original number: " + number1);
        System.out.println("5 << 2 equals  : " + leftShiftResult); // (5 * 2 * 2 = 20)
        System.out.println("5 << 1 equals  : " + leftShiftResult2); // (5 * 2 = 10)
        System.out.println("5 << 3 equals  : " + leftShiftResult3); // (5 * 2 * 2 * 2 = 40)
        
        
        // --- RIGHT SHIFT (>>) ---
        int number2 = 20;
        int rightShiftResult = number2 >> 2; // Shifts bits right by 2
        int rightShiftResult2 = number2 >> 1; // Shifts bits right by 1
        int rightShiftResult3 = number2 >> 3; // Shifts bits right by 3

        System.out.println("\n--- Right Shift ---");
        System.out.println("Original number: " + number2);
        System.out.println("20 >> 2 equals : " + rightShiftResult); // (20 / 2 / 2 = 5)
        System.out.println("20 >> 1 equals : " + rightShiftResult2); // (20 / 2 = 10)
        System.out.println("20 >> 3 equals : " + rightShiftResult3); // (20 / 2 / 2 / 2 = 2)
    }
}