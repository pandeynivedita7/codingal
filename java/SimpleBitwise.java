public class SimpleBitwise {
    public static void main(String[] args) {
        // Variables
        int a = 5; // In binary: 0101
        int b = 3; // In binary: 0011

        System.out.println("Variable a = " + a);
        System.out.println("Variable b = " + b);
        System.out.println("------------------");

        // 1. Bitwise AND (&) 
        // Compares each bit; returns 1 if both bits are 1.
        // 0101 & 0011 = 0001 (which is 1)
        int andResult = a & b;
        System.out.println("a AND b (&) = " + andResult);

        // 2. Bitwise OR (|)
        // Compares each bit; returns 1 if at least one bit is 1.
        // 0101 | 0011 = 0111 (which is 7)
        int orResult = a | b;
        System.out.println("a OR b (|)  = " + orResult);

        // 3. Bitwise XOR (^)
        // Compares each bit; returns 1 if the bits are different.
        // 0101 ^ 0011 = 0110 (which is 6)
        int xorResult = a ^ b;
        System.out.println("a XOR b (^) = " + xorResult);
    }
}