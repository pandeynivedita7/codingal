public class DataTypesAndOperators {
    public static void main(String[] args) {

        // Primitive data types
        int age = 25;// int number data type variable name=value
        double salary = 45678.50;// double number data type variable name=value
        char grade = 'A';// character data type variable name=value
        boolean isEmployee = true;// boolean value true and false
        System.out.println("Data Types and Operators Example");
        System.out.println(age);
        // Print data types
        System.out.println("Age: " + age + " years"); // Integer + string concatenation join stringa nd variable +
        System.out.print(grade); // Character
        System.out.println("Salary: " + salary); // Double
        System.out.println("Grade: " + grade); // Character
        System.out.println("Is Employee: " + isEmployee); // Boolean
        // Print formatted output if its int %d \n newline string %s double %.3f  char %c boolean %b
        System.out.printf("Age: %d, Salary: %.2f, Grade: %c, Is Employee: %b\n", age, salary, grade, isEmployee);// formatted output

        // Operators
        int a = 10;
        int b = 3;

        // Arithmetic Operators
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));

        // Relational Operators
        System.out.println("a > b: " + (a > b));
        System.out.println("a == b: " + (a == b));

        // Logical Operator
        System.out.println("(a > 5) && (b < 5): " + ((a > 5) && (b < 5)));
    }
}
