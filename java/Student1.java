class Student1 {

    int rollNumber; // instance variables
    String name;

    // Default constructor (no parameters)
    // Default constructore measn it will have no paramtere
    //Student1( int rollNumber, String name) {
    Student1() {
        rollNumber = 1;     // assigning default values
        name = "Nisheetha";
    }

    Student1(int rollNumber, String name) {
        this.rollNumber = rollNumber; // assigning values using this keyword
        this.name = name;
    }

    Student1(int r, String n) {
        rollNumber = r; // assigning values using this keyword
        name = n;
    }

    // Method to display details
    void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + name);
    }

    public static void main(String[] args) {

        // Creating object using default constructor
        Student s1 = new Student();// class name objectname= new class name();

        // Displaying values set by default constructor
        s1.display();
    }
}
