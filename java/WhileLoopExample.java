public class WhileLoopExample {
    public static void main(String[] args) {

        // Array of orange orders
        int[] orangeOrders = {10, 20, 15, 25, 30};

        // Initialize index
        int index = 0;

        // While loop to display array elements
        while (index < orangeOrders.length) {
            System.out.println(orangeOrders[index]);
            index++;
        }
    }
}