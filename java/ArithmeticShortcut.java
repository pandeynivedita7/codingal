public class ArithmeticShortcut {
    public static void main(String[] args) {
        int a = 10;

        a += 5;
        System.out.println("After += : " + a);

        a -= 3;
        System.out.println("After -= : " + a);

        a *= 2;
        System.out.println("After *= : " + a);

        a /= 4;
        System.out.println("After /= : " + a);
        a=a+1;
        System.out.println("After a=a+1 : " + a);
            a++;
        
        a=a-1;
        System.out.println("After a=a-1 : " + a);
            a--;// ++a and a++ are the same when used alone, but they differ when used in an expression. ++a increments the value before using it, while a++ uses the current value and then increments it. 
    }
}