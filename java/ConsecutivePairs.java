public class ConsecutivePairs {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        
        printConsecutivePairs(numbers);
    }

    public static void printConsecutivePairs(int[] arr) {
        // Loop stops at arr.length - 1 so arr[i + 1] stays in bounds
        for (int i = 0; i < arr.length - 1; i++) {
            System.out.println("Pair at index " + i + " & " + (i + 1) + ": (" + arr[i] + ", " + arr[i + 1] + ")");
        }
    }
}
