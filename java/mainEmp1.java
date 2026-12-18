// Employee Class and Object Example

class Employee {
    // Data members
    int empId;
    String empName;
    double salary;

    // Method
    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
    }
}

public class mainEmp1 {
    public static void main(String[] args) {

        // Creating first object
        Employee e1 = new Employee();
        e1.empId = 101;
        e1.empName = "Amit";
        e1.salary = 50000;

        // Creating second object
        Employee e2 = new Employee();
        e2.empId = 102;
        e2.empName = "Priya";
        e2.salary = 60000;

        // Display employee details
        System.out.println("Employee 1 Details:");
        e1.display();

        System.out.println();

        System.out.println("Employee 2 Details:");
        e2.display();
    }
}