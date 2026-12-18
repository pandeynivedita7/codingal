public class ArrayAverage {
    public static void main(String[] args) {
        int[] scores = {80, 92, 91, 68, 88};
        int sum = 0;

        for (int score : scores) {
            sum += score;
        }

        double average = (double) sum / scores.length;
        System.out.println("Average: " + average);
    }
}
