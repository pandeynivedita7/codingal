/*Java Input/Output Functions and Formatting Techniques
scanner input function
Common Scanner methods:
scanner input function methods:

nextInt() → Reads an integer
nextDouble() → Reads a decimal number
next() → Reads a single word
nextLine() → Reads an entire line
nextBoolean() → Reads a boolean value 

import java.util.Scanner; library is used to take input from the user. It is a part of java.util package. To use Scanner class, we need to import it first.

Scanner sc = new Scanner(System.in);     scanner object is created to read input from the user. System.in is used to read input from the console.
class name object name = new class name();  object is created to access the methods of the Scanner class.
object used for memory */
import java.util.Scanner;

public class ExampleScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);// create object of Scanner class to read input from the user

         System.out.print("Enter your age: ");
       int age = sc.nextInt();// object name .method name() to read integer input from the user

        System.out.println("Your age is: " + age);
    }
}