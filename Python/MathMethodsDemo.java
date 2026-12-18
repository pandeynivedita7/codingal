public class MathMethodsDemo {
    public static void main(String[] args) {

        double a = 25.75;// datatype double a= value
        double b = 4.50;// 4 
        int x = -15;// string not a datatype

        System.out.println("===== JAVA MATH CLASS METHODS =====");
        System.out.printf("a = %.2f%n", a);// f formating function % s string % d int % f float % n new line
        System.out.printf("b = %.2f%n", b);// / n SOPLN
        System.out.printf("x = %d%n", x);// SOPLN("string" + variable name) or printf("string",variable name)

        // Absolute Value
        System.out.println("abs(" + x + ") = " + Math.abs(x));// abs() method returns the absolute value of a number -ve to +ve no of parameters 1

        // Maximum and Minimum
        System.out.println("max(25.75, 4.50) = " + Math.max(a, b));// max() method returns the maximum of two numbers
        System.out.println("min(25.75, 4.50) = " + Math.min(a, b));// min() method returns the minimum of two numbers

        // Square Root
        System.out.println("sqrt(25) = " + Math.sqrt(25));// sqrt() method returns the square root of a number

        // Cube Root
        System.out.println("cbrt(27) = " + Math.cbrt(27));//lib.methodname() cbrt() method returns the cube root of a number

        // Power
        System.out.println("pow(2,5) = " + Math.pow(2, 5));// pow() method returns the value of the first argument raised to the power of the second argument

        // Round
        System.out.println("round(25.75) = " + Math.round(a));// round() method returns the closest long or int to the argument, with ties rounding up 25.75 =26

        // Floor
        System.out.println("floor(25.75) = " + Math.floor(a));// floor() method returns the largest integer less than or equal to the argument 25.75=25

        // Ceiling
        System.out.println("ceil(25.75) = " + Math.ceil(a));// ceil() method returns the smallest integer greater than or equal to the argument 25.75=26

                // Exponential
        System.out.println("exp(2) = " + Math.exp(2));// exp() method returns Euler's number e raised to the power of the argument

        // Natural Log
        System.out.println("log(10) = " + Math.log(10));// log() method returns the natural logarithm of a number   

        // Base-10 Log
        System.out.println("log10(1000) = " + Math.log10(1000));                

        // Trigonometric Functions
        System.out.println("sin(90°) = " + Math.sin(Math.toRadians(90)));//math.sin(90)=
        System.out.println("cos(0°) = " + Math.cos(Math.toRadians(0)));
        System.out.println("tan(45°) = " + Math.tan(Math.toRadians(45)));

        // Inverse Trigonometric Functions
        System.out.println("asin(1) = " + Math.toDegrees(Math.asin(1)));
        System.out.println("acos(1) = " + Math.toDegrees(Math.acos(1)));
        System.out.println("atan(1) = " + Math.toDegrees(Math.atan(1)));

        // Convert Degrees and Radians
        System.out.println("toRadians(180) = " + Math.toRadians(180));
        System.out.println("toDegrees(3.14159) = " + Math.toDegrees(3.14159));

        // Sign
        System.out.println("signum(-15) = " + Math.signum(x));

        // Copy Sign
        System.out.println("copySign(10, -5) = " + Math.copySign(10, -5));//

        // Hypotenuse
        System.out.println("hypot(3,4) = " + Math.hypot(3, 4));

        // IEEE Remainder
        System.out.println("IEEEremainder(10,3) = " + Math.IEEEremainder(10, 3));

        // Exact Arithmetic
        System.out.println("addExact(10,20) = " + Math.addExact(10, 20));// addExact() method returns the sum of two numbers, throwing an exception if the result overflows an int or long
        System.out.println("subtractExact(20,10) = " + Math.subtractExact(20, 10));
        System.out.println("multiplyExact(5,6) = " + Math.multiplyExact(5, 6));
        System.out.println("incrementExact(10) = " + Math.incrementExact(10));
        System.out.println("decrementExact(10) = " + Math.decrementExact(10));
        System.out.println("negateExact(10) = " + Math.negateExact(10));

        // Next Number
        System.out.println("nextUp(5.5) = " + Math.nextUp(5.5));// nextUp() method returns the floating-point value adjacent to the argument in the direction of positive infinity
        System.out.println("nextDown(5.5) = " + Math.nextDown(5.5));

        // Next After
        System.out.println("nextAfter(5.5,10) = " + Math.nextAfter(5.5, 10));

        // Scalb
        System.out.println("scalb(2.0,3) = " + Math.scalb(2.0f, 3));

        // Constants
        System.out.println("PI = " + Math.PI);
        System.out.println("E = " + Math.E);
    }
}