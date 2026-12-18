public class JaggedArray {

    public static void main(String[] args) {

        // Create the outer array with 5 rows
        int[][] matrix = new int[5][];

        // Create each row with a different length
        matrix[0] = new int[5];
        matrix[1] = new int[4];
        matrix[2] = new int[3];
        matrix[3] = new int[2];
        matrix[4] = new int[1];

        // Fill the jagged array with values
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                matrix[row][col] = row + col + 1;
            }
        }

        // Print the array
        for (int row = 0; row < matrix.length; row++) {

            System.out.print("Row " + row + ": ");

            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print("[" + matrix[row][col] + "]");
            }

            System.out.println("    length = " + matrix[row].length);
        }
    }
}

/*         matrix[row][col] = row + col + 1;
| row | col | Calculation | Value Stored |
| --- | --- | ----------- | ------------ |
| 0   | 0   | 0 + 0 + 1   | 1            |
| 0   | 1   | 0 + 1 + 1   | 2            |
| 0   | 2   | 0 + 2 + 1   | 3            |
| 0   | 3   | 0 + 3 + 1   | 4            |
| 0   | 4   | 0 + 4 + 1   | 5            |
*/