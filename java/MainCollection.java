import java.util.Collection;// Import the Collection interface from the java.util package Store values of the LinkedHashMap in a collection
import java.util.Iterator;// Import the Iterator interface from the java.util package Create an iterator to traverse through the collection of values
import java.util.LinkedHashMap;// Import the LinkedHashMap class from the java.util package Create a LinkedHashMap to store key-value pairs

public class MainCollection {

    public static void main(String[] args) {

        // Create LinkedHashMap
        LinkedHashMap<String, String> lHashMap =
                new LinkedHashMap<String, String>();// Create a new LinkedHashMap to store key-value pairs

        // Add key-value pairs
        lHashMap.put("1", "One");// Add a key-value pair to the LinkedHashMap with key "1" and value "One"
        lHashMap.put("2", "Two");// Add a key-value pair to the LinkedHashMap with key "2" and value "Two"
        lHashMap.put("3", "Three");// Add a key-value pair to the LinkedHashMap with key "3" and value "Three"

        // Get all values
        Collection c = lHashMap.values();// Get a collection of all values in the LinkedHashMap

        // Create Iterator
        Iterator itr = c.iterator();// Create an iterator to traverse through the collection of values

        // Print all values
        while (itr.hasNext()) {// While there are more elements in the collection, continue iterating
            System.out.println(itr.next());// Print the next value in the collection
        }
    }
}