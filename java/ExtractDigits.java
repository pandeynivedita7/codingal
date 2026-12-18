public class ExtractDigits {
    public static void main(String[] args) {
        int num = 345;

        while (num > 0) {
            // Get the last digit using modulus
            int digit = num % 10;
            System.out.println(digit);

            // Remove the last digit via integer division
            num /= 10;
        }
    }
}