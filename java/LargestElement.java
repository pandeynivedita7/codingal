public class LargestElement {
    public static void main(String[] args) {

        // Declare and initialize an array of double values
        double[] myList = {5.6, 4.5, 13.2, 13.2, 4.0};

        // Assume the first element is the largest initially
        double max = myList[0];

        // Store the index of the largest element
        // Initially, the first element is at index 0
        int maxIndex = 0;

        // Start checking from the second element (index 1)
        // because the first element is already considered as the largest
        for (int i = 1; i < myList.length; i++) {

            // Compare the current array element with the current maximum value
            if (myList[i] > max) {

                // If a larger value is found,
                // update the maximum value
                max = myList[i];

                // Store the index where the new maximum was found
                maxIndex = i;
            }
        }

        // Display the largest value in the array
        System.out.println("Largest value: " + max);

        // Display the index where the largest value was first found
        System.out.println("First found at index: " + maxIndex);
    }
}