public class Employee {// creating class Employee
// int variable name=value;
    int id;// instance variable
    String name;
    double salary;
// constructor is a special method that is used to initialize objects. The constructor is called when an object of a class is created. It can be used to set initial values for object attributes. It has the same name as the class and does not have a return type.
    // Parameterized constructor initializing instance variables
    // constrcutor with parameters or with arguments empl() default constructor no parameters
    // constructor name is same as class name
    Employee(int empId, String empName, double empSalary) {// initialize instance variables 
        id = empId;
        name = empName;
        salary = empSalary;
    }

    // Method to display details  method behaviour
    void display() {// does not return any value not use return stamtement
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
    }
public String toString() {// defualt method of object class display a string representation of object
    return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
}

public int addBonus(int bonus) {// created a method to add bonus to salary
    return (int) (salary + bonus);
}
    // Main method
    public static void main(String[] args) {// create object of Employee class keyword new
        // Passing values to constructor
        Employee e1 = new Employee(101, "Rahul", 45000.50);// create object of Employee class
        Employee e2 = new Employee(102, "Priya", 52000.75);// class name
        // int name;
        e1.display();// call method  objectname.methodname()  e1 is object of Employee class
        System.out.println("------------------");
        e2.display();
    }
}
// void/public datatype methodname( ) {statements}  void method does not return any value

