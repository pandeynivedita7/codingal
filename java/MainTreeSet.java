import java.util.TreeSet;

public class MainTreeSet {// contains unique elements only, no duplicates allowed
  public static void main(String[] args) {
    TreeSet<String> cars = new TreeSet<>();
    //var cars = new TreeSet<String>();
    //Set<String> cars = new TreeSet<>();
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("Ford");
    cars.add("BMW");  // Duplicate
    cars.add("Mazda");

    for (String i : cars) {
      System.out.println(i);
    }
    System.out.println(cars);
  }
}

/*Hashset no order not allowed faster
TreeSet natural order not allowed solwer than hashset

*/