import java.util.Scanner;// take input from the user
// import used to class library
public class AllScannerTypes {// give class name
    public static void main(String[] args) {// calling main program

        Scanner sc = new Scanner(System.in);// new is keyword for object creation/allocation . we require object for memory allocation
// clAss name objectname=ne classname(System.in/out)
        // String
        System.out.print("Enter name: ");//STring class
        String name = sc.nextLine();// datattype variable name = object name .method name() to read string input from the user
// datatype varname(store)=obj_nmae.methodname(); method are written in () call a method you require . operator 
//       
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        // Double
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();

        System.out.println(name);
        System.out.println(age);
        System.out.println(salary);

        sc.close();
    }
}

/* nextInt() → Reads an integer
nextDouble() → Reads a decimal number
next() → Reads a single word
nextLine() → Reads an entire line string
nextBoolean() → Reads a boolean value  */