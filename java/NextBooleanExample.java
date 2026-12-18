import java.util.Scanner;

public class NextBooleanExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // next()
        System.out.print("Enter a word: ");
        String word = sc.next();

        // nextBoolean()
        System.out.print("Enter true or false: ");
        boolean value = sc.nextBoolean();

        System.out.println("Word: " + word);
        System.out.println("Boolean: " + value);

        sc.close();
    }
}