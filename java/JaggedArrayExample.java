public class JaggedArrayExample {

    public static void main(String[] args) {

        // Create an outer array with 5 rows
        int[][] matrix = new int[5][];

        // Create each row with increasing size
        for (int i = 0; i < matrix.length; i++) {
            matrix[i] = new int[i + 1];   // Row 0 = 1 element, Row 1 = 2 elements, etc.
        }

        // Fill the array with values
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                matrix[row][col] = col + 1;
            }
        }

        // Print the array
        System.out.println("Jagged Array:");

        for (int row = 0; row < matrix.length; row++) {

            System.out.print("Row " + row + ": ");

            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print("[" + matrix[row][col] + "]");
            }

            System.out.println("   Length = " + matrix[row].length);
        }
    }
}
/*Row 0 : [0]
Row 1 : [0][0]
Row 2 : [0][0][0]
Row 3 : [0][0][0][0]
Row 4 : [0][0][0][0][0]*/
/*THis is normal operation of jagged array. The length of each row is different. The length of each row is as follows:
| i | Row Length |
| - | ---------- |
| 0 | 0          |
| 1 | 1          |
| 2 | 2          |
| 3 | 3          |
| 4 | 4          |
*/
/*
| i | Row Length |
| - | ---------- |
| 0 | 1          |
| 1 | 2          |
| 2 | 3          |
| 3 | 4          |
| 4 | 5          |
*/
/*Memory allocation
matrix
│
├── Row 0 → [0]
├── Row 1 → [0][0]
├── Row 2 → [0][0][0]
├── Row 3 → [0][0][0][0]
└── Row 4 → [0][0][0][0][0] */