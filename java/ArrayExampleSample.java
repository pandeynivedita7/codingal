import java.util.Arrays;

public class ArrayExampleSample {
    public static void main(String[] args) {

        int[] salaries = new int[3];

        salaries[0] = 10000;
        salaries[1] = 20000;
        salaries[2] = 30000;

        System.out.println("Salaries: " + Arrays.toString(salaries));
    }
}
