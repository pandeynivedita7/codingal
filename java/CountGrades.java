public class CountGrades {
    public static void main(String[] args) {
        String[] grades = {"A", "C", "B", "A", "B", "A"};
        int count = 0;

        for (String grade : grades) {
            if (grade.equals("A")) {
                count++;
            }
        }
        
        System.out.println("Number of A grades: " + count);
    }
}
