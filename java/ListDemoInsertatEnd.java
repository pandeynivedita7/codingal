import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListDemoInsertatEnd {

    // Number of objects to add
    static final int SIZE = 1000000;

    // Method to measure execution time
    static long timeList(List list) {

        long start = System.currentTimeMillis();

        Object obj = new Object();

        for (int i = 0; i < SIZE; i++) {

            // Add object at the end of the list
            list.add(obj);
        }

        return System.currentTimeMillis() - start;// Return the time taken to add elements to the list
    }

    public static void main(String args[]) {

        // Measure LinkedList
        System.out.println("Time for LinkedList = "
                + timeList(new LinkedList()));// Create a new LinkedList and measure the time taken to add elements at the end of the list

        // Measure ArrayList
        System.out.println("Time for ArrayList = "
                + timeList(new ArrayList()));// Create a new ArrayList and measure the time taken to add elements at the end of the list
    }
}