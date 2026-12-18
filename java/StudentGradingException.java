package exception;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class StudentGradingException extends Exception {

    private static final long serialVersionUID = 1L;

    private String operation;
    private String recoveryAction;

    // Default Constructor
    public StudentGradingException() {
        super();
    }

    // Constructor with message
    public StudentGradingException(String message) {
        super(message);
    }

    // Constructor with message and original cause
    public StudentGradingException(String message, Throwable cause) {
        super(message, cause);
    }

    // Constructor with message, operation and cause
    public StudentGradingException(String message,
                                   String operation,
                                   Throwable cause) {
        super(message, cause);
        this.operation = operation;
    }

    // Getter
    public String getOperation() {
        return operation;
    }

    // Setter
    public void setOperation(String operation) {
        this.operation = operation;
    }

    // Getter
    public String getRecoveryAction() {
        return recoveryAction;
    }

    // Setter
    public void setRecoveryAction(String recoveryAction) {
        this.recoveryAction = recoveryAction;
    }

    // Log exception to default file
    public void logException() {
        logException("StudentGradingErrors.txt");
    }

    // Log exception to specified file
    public void logException(String fileName) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try (PrintWriter writer =
                     new PrintWriter(
                             new BufferedWriter(
                                     new FileWriter(fileName, true)))) {

            writer.println("Date/Time : "
                    + LocalDateTime.now().format(formatter));

            writer.println("Operation : "
                    + (operation == null ? "Unknown" : operation));

            writer.println("Exception : "
                    + getClass().getSimpleName());

            writer.println("Message   : "
                    + getMessage());

            if (getCause() != null) {
                writer.println("Cause     : "
                        + getCause().getClass().getSimpleName());

                writer.println("Cause Msg : "
                        + getCause().getMessage());
            }

            if (recoveryAction != null) {
                writer.println("Recovery  : "
                        + recoveryAction);
            }

            writer.println("--------------------------------------------------");

        } catch (IOException e) {
            System.out.println("Unable to write exception log.");
            e.printStackTrace();
        }
    }

    @Override
    public String toString() {
        return "StudentGradingException {" +
                "message='" + getMessage() + '\'' +
                ", operation='" + operation + '\'' +
                ", recoveryAction='" + recoveryAction + '\'' +
                '}';
    }
}