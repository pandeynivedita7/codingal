public class ScoreCounter {

    public static int countBelow(int[] scores, int threshold) {
        int count = 0;
        for (int score : scores) {
            if (score < threshold) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] studentScores = {80, 92, 55, 68, 49, 88};
        int threshold = 70;

        int belowCount = countBelow(studentScores, threshold);
        System.out.println("Number of scores below " + threshold + ": " + belowCount); // Outputs: 3
    }
}
