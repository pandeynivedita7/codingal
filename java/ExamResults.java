public class ExamResults {
    public static void main(String[] args) {
        int[] grades = {55, 70, 85, 90, 45};
        
        System.out.println("At least one passed: " + hasAtLeastOnePassing(grades, 60));
        System.out.println("All passed: " + areAllPassing(grades, 60));
    }

    // Returns true immediately when a passing grade (>= threshold) is found
    public static boolean hasAtLeastOnePassing(int[] grades, int threshold) {
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] >= threshold) {
                return true;
            }
        }
        return false;
    }

    // Returns false immediately when a failing grade (< threshold) is found
    public static boolean areAllPassing(int[] grades, int threshold) {
        for (int i = 0; i < grades.length; i++) {
            if (grades[i] < threshold) {
                return false;
            }
        }
        return true;
    }
}
