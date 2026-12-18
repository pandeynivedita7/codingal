package adapter;

import exception.StudentGradingException;
import model.Student;
import model.Statistics;
import util.FileIO;

public class StudentAPIImpl extends StudentAPIAdapter {

    // Constructor
    public StudentAPIImpl(Student[] students,
                          Statistics statistics,
                          FileIO fileIO) {
        super(students, statistics, fileIO);
    }

    // Prints overall class statistics
    @Override
    public void printStudentStatistics() {
        System.out.println("\n========== CLASS STATISTICS ==========");
        // ✅ Use the instance variable, not the class name
        statistics.print();
    }

    // Prints scores for a specific student ID
    @Override
    public void printStudentScores(int studentID) {
        try {
            Student student = findStudentByID(studentID);

            if (student == null) {
                StudentGradingException exception =
                        new StudentGradingException(
                                "Student ID " + studentID + " was not found.",
                                "Searching Student",
                                null);

                exception.setRecoveryAction(
                        "No recovery possible. Verify the student ID.");
                exception.logException();

                throw exception; // ✅ ensure proper error propagation
            }

            System.out.println("\n========== STUDENT DETAILS ==========");
            student.print();

        } catch (StudentGradingException exception) {
            System.out.println("\nCustom Exception Caught");
            System.out.println(exception.getMessage());
        }
    }
}
