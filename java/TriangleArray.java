public class TriangleArray {

    public static void main(String[] args) {

        // Declare and initialize a jagged (triangular) array
        int[][] triangleArray = {
                {1, 2, 3, 4, 5},
                {2, 3, 4, 5},
                {3, 4, 5},
                {4, 5},
                {5}
        };

        // Print each row and its length
        for (int row = 0; row < triangleArray.length; row++) {

            System.out.print("Row " + row + ": ");

            // Print all elements in the current row
            for (int col = 0; col < triangleArray[row].length; col++) {
                System.out.print("[" + triangleArray[row][col] + "]");
            }

            // Print the length of the current row
            System.out.println("    length = " + triangleArray[row].length);
        }
    }
}