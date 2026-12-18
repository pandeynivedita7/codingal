public class GradeChecker {

    public static boolean hasAtLeastOnePassing(int[] grades, int passing) {
        for (int grade : grades) {
            if (grade >= passing) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] studentGrades = {45, 58, 72, 39};
        int passingScore = 60;

        boolean result = hasAtLeastOnePassing(studentGrades, passingScore);
        System.out.println("Has at least one passing grade: " + result); // Outputs: true
    }
}
