import java.util.ArrayList;// Dynamic array implementation of the List interface
import java.util.LinkedList;//Doubly linked List implementation of the List and Deque interfaces
import java.util.List;//Interface List is implemented by both ArrayList and LinkedList

public class ListDemoHead {

    static final int SIZE = 100000;// Size of the list

    static long timeList(List list) {// Method to measure the time taken to add elements at the beginning of the list

        long start = System.currentTimeMillis();// Get the current time in milliseconds

        Object obj = new Object();// Create a new object to add to the list

        for (int i = 0; i < SIZE; i++) {// Loop to add elements to the list

            // Add object at the beginning of the list
            list.add(0, obj);// Add the object at index 0, which is the head of the list
        }

        return System.currentTimeMillis() - start;// Return the time taken to add elements to the list
    }

    public static void main(String args[]) {

        // Test LinkedList
        System.out.println("Time for LinkedList = "
                + timeList(new LinkedList()));// Create a new LinkedList and measure the time taken to add elements at the beginning of the list

        // Test ArrayList
        System.out.println("Time for ArrayList = "
                + timeList(new ArrayList()));// Create a new ArrayList and measure the time taken to add elements at the beginning of the list
    }
}