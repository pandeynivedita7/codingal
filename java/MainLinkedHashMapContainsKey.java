import java.util.LinkedHashMap;

public class MainLinkedHashMapContainsKey {

    public static void main(String[] args) {

        // Create LinkedHashMap
        LinkedHashMap<String, String> lHashMap =
                new LinkedHashMap<String, String>();

        // Add key-value pairs
        lHashMap.put("1", "One");
        lHashMap.put("2", "Two");
        lHashMap.put("3", "Three");

        // Search for key "3"
        boolean blnExists = lHashMap.containsKey("3");

        // Print result
        System.out.println(blnExists);
    }
}