import java.util.Scanner;

public class IfElseIfExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);// input -6

        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();// interger input

        if (marks >= 90) {// if(condition){ stmt}
            System.out.println("Grade A");
        }
        else if (marks >= 75) {// true
            System.out.println("Grade B");// print stmt
        }
        else if (marks >= 60) {
            System.out.println("Grade C");
        }
        else if (marks >= 40) {
            System.out.println("Grade D");
        }
        else {
            System.out.println("Fail");
        }

        sc.close();
    }
}