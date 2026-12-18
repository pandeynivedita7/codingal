public class ArrayInitializationExample {
    public static void main(String[] args) {

        // 1. Initialize with zeros
        int[] scores = new int[10];// default value 0 10 times
        for (int i = 0; i < scores.length; i++) {
            scores[i] = 0;// output 0 10 times
        }

        System.out.println("Scores Array (Initialized with Zeros):");
        for (int score : scores) {// display all values
            System.out.print(score + " ");
        }

        System.out.println("\n");

        // 2. Initialize with random values
        double[] data = new double[20];// 0.0 20 times
        for (int i = 0; i < data.length; i++) {// travesal
            data[i] = Math.random() * 100;// math.random 0.0 value 1.0     0.0 ≤ value < 100.0
        }

        System.out.println("Data Array (Random Values):");
        for (double value : data) {
            System.out.printf("%.2f ", value);// format print function
        }

        System.out.println("\n");

        // 3. Initialize with a pattern (Even Numbers)
        int[] evens = new int[10];
        for (int i = 0; i < evens.length; i++) {// travesal
            evens[i] = (i + 1) * 2;// each element is * by 2 even number
        }

        System.out.println("Even Numbers Array:");
        for (int even : evens) {
            System.out.print(even + " ");
        }
    }
}