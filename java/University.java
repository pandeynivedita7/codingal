// Parent Class
class Employee {
    int employeeId = 101;
    double salary = 50000;
    String hireDate = "15-Jan-2025";

    void displayDetails() {
        System.out.println("Employee ID : " + employeeId);
        System.out.println("Salary      : " + salary);
        System.out.println("Hire Date   : " + hireDate);
    }
}

// Child Class 1
class Professor extends Employee {
    void teach() {
        System.out.println("Professor teaches students.");
    }
}

// Child Class 2
class Counselor extends Employee {
    void advise() {
        System.out.println("Counselor advises students.");
    }
}

// Child Class 3
class Administrator extends Employee {
    void manage() {
        System.out.println("Administrator manages departments.");
    }
}

// Main Class
public class University {
    public static void main(String[] args) {

        System.out.println("----- Professor -----");
        Professor p = new Professor();
        p.displayDetails();
        p.teach();

        System.out.println();

        System.out.println("----- Counselor -----");
        Counselor c = new Counselor();
        c.displayDetails();
        c.advise();

        System.out.println();

        System.out.println("----- Administrator -----");
        Administrator a = new Administrator();
        a.displayDetails();
        a.manage();
    }
}