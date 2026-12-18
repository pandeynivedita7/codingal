package driver;

import model.Student;
import model.Statistics;
import model.StudentGrade;
import util.FileIO;
import exception.StudentGradingException;

public class Driver2 {

    public static void main(String[] args) {

        try {

            // Create a Student object
            Student student = new Student(1234);

            student.setScore(0, 95);
            student.setScore(1, 88);
            student.setScore(2, 79);
            student.setScore(3, 91);
            student.setScore(4, 84);

            // Create Statistics object
            Statistics statistics = new Statistics();

            // Create StudentGrade object
            StudentGrade grade =
                    new StudentGrade(student, statistics);

            // Create FileIO object
            FileIO fileIO = new FileIO();

            // Serialize object
            fileIO.serializeStudentGrade(
                    grade,
                    "StudentGrade.ser");

            System.out.println("StudentGrade object serialized successfully.");

            // Deserialize object
            StudentGrade restored =
                    fileIO.deserializeStudentGrade(
                            "StudentGrade.ser");

            System.out.println("\nDeserialized StudentGrade:");

            restored.print();

        }

        catch (StudentGradingException e) {

            e.logException();

            System.out.println(e.getMessage());

        }

    }

}