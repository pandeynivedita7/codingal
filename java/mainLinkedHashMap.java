import java.util.LinkedHashMap;

public class mainLinkedHashMap {

    public static void (String[] args) {

        // Create LinkedHashMap
        LinkedHashMap<String, String> lHashMap =
                new LinkedHashMap<String, String>();// Create a new LinkedHashMap to store key-value pairs

        // Initially empty
        System.out.println(lHashMap.size());// Print the initial size of the LinkedHashMap, which is 0

        // Add elements
        lHashMap.put("1", "One");// Add a key-value pair to the LinkedHashMap with key "1" and value "One"
        lHashMap.put("2", "Two");// Add a key-value pair to the LinkedHashMap with key "2" and value "Two"
        lHashMap.put("3", "Three");//   Add a key-value pair to the LinkedHashMap with key "3" and value "Three"

        // Print size
        System.out.println(lHashMap.size());// Print the size of the LinkedHashMap after adding elements, which is 3

        // Remove key "2"
        Object obj = lHashMap.remove("2");// Remove the key-value pair with key "2" from the LinkedHashMap and store the removed value in the variable obj

        // Print size again
        System.out.println(lHashMap.size());//  Print the size of the LinkedHashMap after removing an element, which is 2
    }
}