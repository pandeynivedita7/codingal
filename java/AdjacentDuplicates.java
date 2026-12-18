public class AdjacentDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 1, 5, 3, 5, 5};
        System.out.println("Adjacent duplicates: " + countAdjacentDuplicates(arr));
    }

    public static int countAdjacentDuplicates(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                count++;
            }
        }
        return count;
    }
}