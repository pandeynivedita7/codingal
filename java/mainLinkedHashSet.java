import java.util.LinkedHashSet;

public class Main {
  public static void mainLinkedHashSet(String[] args) {
    LinkedHashSet<String> cars = new LinkedHashSet<>();
    //Set<String> cars = new LinkedHashSet<>();
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("Ford");
    cars.add("BMW");  // Duplicate
    cars.add("Mazda");
    cars.contains("Mazda");
    cars.remove("Volvo");
    cars.clear();
    cars.size();
    /*LinkedHashSet<String> cars = new LinkedHashSet<>();
// Add elements...

for (String car : cars) {
  System.out.println(car);
}
  HashSet unique elements only, no duplicates allowed
  LinkedHashSet insertion order preserved*/
    System.out.println(cars);
  }
}