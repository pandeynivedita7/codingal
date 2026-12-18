import java.util.HashMap;

public class HashDemoGeneric {

    public static void main(String[] args) {

        // Create a HashMap
        HashMap<Integer, String> map = new HashMap<Integer, String>();

        // Add key-value pairs
        map.put(1, "Ian");
        map.put(42, "Scott");
        map.put(123, "Somebody else");

        // Retrieve value using key
        String name = map.get(42);

        System.out.println(name);
    }
}