public class PrimitiveCopyDemo {

    public static void main(String[] args) {

        // =====================================
        // Copy Integers
        // =====================================

        int originalInt = 42;// primitive variable actually values
        int copiedInt = originalInt;// copiedInt is a copy of the value of originalInt  copied 42

        copiedInt = 999;// modifies copiedInt, but originalInt remains unchanged

        System.out.println("===== Integer Example =====");
        System.out.println("originalInt : " + originalInt);
        System.out.println("copiedInt   : " + copiedInt);

        System.out.println();

        // =====================================
        // Copy Doubles
        // =====================================

        double originalDouble = 3.14;// primitive variable actually values
        double copiedDouble = originalDouble;// copiedDouble is a copy of the value of originalDouble  copied 3.14

        copiedDouble = 99.99;// modifies copiedDouble, but originalDouble remains unchanged

        System.out.println("===== Double Example =====");
        System.out.println("originalDouble : " + originalDouble);
        System.out.println("copiedDouble   : " + copiedDouble);

        System.out.println();

        // =====================================
        // Copy Booleans
        // =====================================

        boolean originalBool = true;// primitive variable actually values
        boolean copiedBool = originalBool;// copiedBool is a copy of the value of originalBool  copied true

        copiedBool = false;// modifies copiedBool, but originalBool remains unchanged

        System.out.println("===== Boolean Example =====");
        System.out.println("originalBool : " + originalBool);
        System.out.println("copiedBool   : " + copiedBool);

        System.out.println();

        // =====================================
        // Copy Characters
        // =====================================

        char originalChar = 'A';// primitive variable actually values
        char copiedChar = originalChar;// 

        copiedChar = 'Z';

        System.out.println("===== Character Example =====");
        System.out.println("originalChar : " + originalChar);
        System.out.println("copiedChar   : " + copiedChar);
    }
}