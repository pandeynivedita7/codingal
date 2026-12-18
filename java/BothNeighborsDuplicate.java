public class BothNeighborsDuplicate {

    public static int countElementsWithDuplicateNeighbor(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            boolean matchesLeft = (i > 0) && (arr[i] == arr[i - 1]);// Check if the current element matches the left neighbor
            boolean matchesRight = (i < arr.length - 1) && (arr[i] == arr[i + 1]);// Check if the current element matches the right neighbor

            if (matchesLeft || matchesRight) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 1, 5, 3, 5, 5};
        int result = countElementsWithDuplicateNeighbor(numbers);// Call the method to count elements with a matching neighbor

        System.out.println("Elements with a matching neighbor: " + result); // Output: 4
    }
}
