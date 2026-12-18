package driver;

import adapter.StudentAPI;
import adapter.StudentAPIImpl;
import model.Student;
import model.Statistics;
import util.FileIO;

public class Driver3 {

    public static void main(String[] args) {

        Student[] students = new Student[3];

        students[0] = new Student(1234);
        students[1] = new Student(5678);
        students[2] = new Student(1111);

        students[0].setScore(0,90);
        students[0].setScore(1,80);
        students[0].setScore(2,70);
        students[0].setScore(3,85);
        students[0].setScore(4,95);

        students[1].setScore(0,78);
        students[1].setScore(1,81);
        students[1].setScore(2,88);
        students[1].setScore(3,74);
        students[1].setScore(4,92);

        students[2].setScore(0,65);
        students[2].setScore(1,75);
        students[2].setScore(2,85);
        students[2].setScore(3,95);
        students[2].setScore(4,90);

        Statistics statistics = new Statistics();

        FileIO fileIO = new FileIO();

        StudentAPI api =
                new StudentAPIImpl(
                        students,
                        statistics,
                        fileIO);

        System.out.println("===== Student Statistics =====");

        api.printStudentStatistics();

        System.out.println("\n===== Student Scores (Valid ID) =====");

        api.printStudentScores(1234);

        System.out.println("\n===== Student Scores (Invalid ID) =====");

        api.printStudentScores(9999);

    }

}