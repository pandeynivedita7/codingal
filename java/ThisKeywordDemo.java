class Student {

    int id;// 2 intsance variables
    String name;

    Student(int id, String name) {// constructor with parameters
        this.id = id;// this keyword is used to refer to the current object
        this.name = name;
    }

    void display() {//not return value
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
    }
}

public class ThisKeywordDemo {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Alice");//n ew Student object is created with id 101 and name Alice
        Student s2 = new Student(102, "Bob");//

        s1.display();// display method is called for s1 object object name.methodName() is used to call a method of an object
        System.out.println();

        s2.display();
    }
}