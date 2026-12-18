public class MinValueInArray {

    public static int findMin(int[] arr) {
        // 1. Initialize tracking variable to the first element
        int min = arr[0];

        // 2. Traverse the remaining elements starting from index 1
        for (int i = 1; i < arr.length; i++) {
            // 3. Compare and update if current element is smaller
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        // 4. Return the minimum value
        return min;
    }

    public static void main(String[] args) {
        int[] numbers = {24, 7, 42, -3, 19, 0};
        System.out.println("Minimum value: " + findMin(numbers)); // Outputs: -3
    }
}
