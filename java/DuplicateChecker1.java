public class DuplicateChecker1 {

    public static boolean hasDuplicates(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {// j starts from i + 1 to avoid comparing the same elements and to prevent unnecessary comparisons
                if (arr[i] == arr[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] numbersWithDuplicates = {4, 7, 2, 9, 4, 1};
        int[] uniqueNumbers = {10, 20, 30, 40, 50};

        System.out.println("Array 1 has duplicates: " + hasDuplicates(numbersWithDuplicates)); // true
        System.out.println("Array 2 has duplicates: " + hasDuplicates(uniqueNumbers));         // false
    }
}