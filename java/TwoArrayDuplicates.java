public class TwoArrayDuplicates {

    public static boolean hasCommonDuplicates(int[] arr1, int[] arr2) {
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] firstArray = {3, 8, 12, 5};
        int[] secondArray = {9, 14, 8, 21};

        System.out.println("Arrays share a duplicate: " + hasCommonDuplicates(firstArray, secondArray)); // true
    }
}
