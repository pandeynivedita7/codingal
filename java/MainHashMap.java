// Import the HashMap class
import java.util.HashMap;

public class MainHashMap {
  public static void main(String[] args) {
    // Create a HashMap object called capitalCities
    HashMap<String, String> capitalCities = new HashMap<String, String>();

    // Add keys and values (Country, City)
    capitalCities.put("England", "London");
    capitalCities.put("India", "New Dehli");
    capitalCities.put("Austria", "Wien");
    capitalCities.put("Norway", "Oslo");
    capitalCities.put("Norway", "Oslo"); // Duplicate
    capitalCities.put("USA", "Washington DC");

    System.out.println(capitalCities);
  }
}
//capitalCities.get("England");
//capitalCities.remove("England");
//capitalCities.clear();
//capitalCities.size();
//capitalCities.containsKey("England"); Boolean
//print keys and values
//for (String i : capitalCities.keySet()) {
//  System.out.println(i + ": " + capitalCities.get(i));//values
//System.out.println(i); // p
//for (String i : capitalCities.values())
//for (String i : capitalCities.keySet()) {
// System.out.println("key: " + i + " value: " + capitalCities.get(i));


//with var
var capitalCities = new HashMap<String, String>();
Map<String, String> capitalCities = new HashMap<>();