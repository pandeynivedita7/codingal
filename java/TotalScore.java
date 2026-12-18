public class TotalScore {
    public static void main(String[] args) {
        // 3D array storing scores of students
        // Dimension 1 -> Students (rows)
        // Dimension 2 -> Exams (columns)
        // Dimension 3 -> Two parts of each exam
        double[][][] scores = {
                {{7.5, 20.5}, {9.0, 22.5}, {15, 33.5}, {13, 21.5}, {15, 2.5}},
                {{4.5, 21.5}, {9.0, 22.5}, {15, 34.5}, {12, 20.5}, {14, 9.5}},
                {{6.5, 30.5}, {9.4, 10.5}, {11, 33.5}, {11, 23.5}, {10, 2.5}},
                {{6.5, 23.5}, {9.4, 32.5}, {13, 34.5}, {11, 20.5}, {16, 7.5}},
                {{8.5, 26.5}, {9.4, 52.5}, {13, 36.5}, {13, 24.5}, {16, 2.5}},
                {{9.5, 20.5}, {9.4, 42.5}, {13, 31.5}, {12, 20.5}, {16, 6.5}}
        };

        // Print table heading
        System.out.printf("%-12s %-12s%n", "Student", "Total Score");
        System.out.println("----------------------------");

        // Loop through each student
        for (int student = 0; student < scores.length; student++) {
            double total = 0; // total marks of one student

            // Loop through each exam
            for (int exam = 0; exam < scores[student].length; exam++) {
                // Loop through each part of the exam
                for (int part = 0; part < scores[student][exam].length; part++) {
                    total += scores[student][exam][part];
                }
            }

            // Print student number and total score
            System.out.printf("%-12s %-12.1f%n", "Student " + (student + 1), total);
        }
    }
}
