package adapter;

import model.Student;
import model.Statistics;
import util.FileIO;

public abstract class StudentAPIAdapter implements StudentAPI {

    protected Student[] students;
    protected Statistics statistics;
    protected FileIO fileIO;

    // Constructor
    public StudentAPIAdapter(Student[] students,
                             Statistics statistics,
                             FileIO fileIO) {

        if (students == null || statistics == null || fileIO == null) {
            throw new IllegalArgumentException("Arguments cannot be null.");
        }

        this.students = students;
        this.statistics = statistics;
        this.fileIO = fileIO;
    }

    // Helper method to find a student by ID
    protected Student findStudentByID(int studentID) {

        for (Student student : students) {
            if (student != null && student.getStudentID() == studentID) {
                return student;
            }
        }

        return null;
    }

    // Shared implementation
    @Override
    public void printStudentStatistics() {
        statistics.print();
    }

    // To be implemented in StudentAPIImpl
    @Override
    public abstract void printStudentScores(int studentID);
}