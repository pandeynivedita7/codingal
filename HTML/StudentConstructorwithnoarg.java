class StudentConstructorwithnoarg {
    int rollNo;
    String name;

    StudentConstructorwithnoarg() {
        rollNo = 101;
        name = "Nivedita";
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
    }
}

public class StudentTester {
    public static void main(String[] args) {
        Student s = new Student();

        s.display();
    }
}