
public class AdjacentDuplicateCounter {

    public static int countAdjacentDuplicates(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {// Check if the current element is equal to the next element
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 1, 5, 3, 5, 5};
        int result = countAdjacentDuplicates(numbers);

        System.out.println("Adjacent duplicate pairs: " + result); // Output: 2
    }
}
