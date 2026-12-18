public class TypeCastingDemo {
    public static void main(String[] args) {
        // type casting is done in 2 ways: Widening Casting (automatically) and Narrowing Casting (manually)
        // --- 1. WIDENING CASTING (Automatic) ---
        int myInt = 9;// 9
        double myDouble = myInt; // Automatic casting: int to double 9.0

        System.out.println("--- Widening Casting ---");
        System.out.println("Original integer value: " + myInt);
        System.out.println("Converted double value: " + myDouble); 
        System.out.println();

        // --- 2. NARROWING CASTING (Manual) ---
        double originalDouble = 9.78;
        int convertedInt = (int) originalDouble; // Manual casting: double to int   (what datatyope you want to convert to int/double)variable name
        /* int a=10;
        double b=(double)a  10.0 */ 
        System.out.println("--- Narrowing Casting ---");
        System.out.println("Original double value: " + originalDouble);
        System.out.println("Converted integer value: " + convertedInt); // Note: Fractional part is lost
    }
}