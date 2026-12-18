public class DuplicateChecker {
    public static void main(String[] args) {
        int[] numbers = {4, 7, 2, 9, 4, 1};
        
        System.out.println("Contains duplicates: " + hasDuplicates(numbers));
    }

    public static boolean hasDuplicates(int[] arr) {
        // Outer loop selects each element up to the second-to-last index
        for (int i = 0; i < arr.length - 1; i++) {
            // Inner loop compares it against all elements that come after it
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    return true; // Duplicate found, exit immediately
                }
            }
        }
        return false; // No duplicates found
    }
}
