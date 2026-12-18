package driver;

import exception.StudentGradingException;

public class Driver1 {

    public static void main(String[] args) {

        System.out.println("Starting Exception Handling Demo\n");

        int studentID = 1234;
        int quizScore = 150;

        try {

            validateScore(quizScore);

            System.out.println("Score accepted: " + quizScore);

        } 
        catch (StudentGradingException exception) {

            System.out.println("Custom Exception Caught");
            System.out.println("Error: " + exception.getMessage());

            // Log exception
            exception.logException();

            // Recovery
            quizScore = 100;

            exception.setRecoveryAction(
                    "Invalid score replaced with maximum allowed score 100.");

            System.out.println("Recovery Applied");
            System.out.println("Corrected Score: " + quizScore);
        }

        System.out.println("\nProgram continues after exception recovery.");
        System.out.println("Student ID: " + studentID);
        System.out.println("Final Quiz Score: " + quizScore);

    }


    // Method to validate quiz score
    public static void validateScore(int score)
            throws StudentGradingException {

        if (score < 0 || score > 100) {

            throw new StudentGradingException(
                    "Invalid quiz score: " + score,
                    "Validating Quiz Score",
                    null);
        }
    }
}