// Class and Object Example

class Student {// basic program to demonstrate the concept of class and object in Java
    // Data members (variables)
    String name;
    int age;

    // Method
    void display() {// void doesnt return any value
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class mainStudent {
    public static void main(String[] args) {

        // Creating an object of Student class
        Student s1 = new Student();// class name object name= new class name();
        // reason you create object is to use class members (variables and methods) in your program
        // Assigning values
        s1.name = "Rahul";// object name.variable name= value;
        s1.age = 20;

        // Calling method
        s1.display();
    }
}