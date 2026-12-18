import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

public class MainLinkedHashMapIterator {

    public static void main(String[] args) {

        LinkedHashMap<String, String> lHashMap =
                new LinkedHashMap<String, String>();// Create a new LinkedHashMap to store key-value pairs

        // Add key-value pairs
        lHashMap.put("1", "One");// Add a key-value pair to the LinkedHashMap with key "1" and value "One"
        lHashMap.put("2", "Two");// Add a key-value pair to the LinkedHashMap with key "2" and value "Two"
        lHashMap.put("3", "Three");//   Add a key-value pair to the LinkedHashMap with key "3" and value "Three"

        // Get all keys
        Set st = lHashMap.keySet();// Get a set of all keys in the LinkedHashMap

        // Create iterator
        Iterator itr = st.iterator();// Create an iterator to iterate through the set of keys

        // Print all keys
        while (itr.hasNext()) {// While there are more elements in the iterator
            System.out.println(itr.next());// Print the next key in the iterator
        }

        // Remove key "2"
        st.remove("2");// Remove the key "2" from the set of keys, which also removes the corresponding key-value pair from the LinkedHashMap

        // Check whether key exists
        boolean blnExists = lHashMap.containsKey("2");// Check if the key "2" exists in the LinkedHashMap and store the result in the variable blnExists

        System.out.println(blnExists);// Print whether the key "2" exists in the LinkedHashMap (true or false)
    }
}