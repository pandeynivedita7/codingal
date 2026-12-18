import java.util.HashSet;

public class Main {
  public static void mainHashSet(String[] args) {

    // Create a HashSet object called numbers
    HashSet<Integer> numbers = new HashSet<Integer>();
    //var numbers = new HashSet<Integer>(); // Java 10 and later
    // Add values to the set
    numbers.add(4);
    numbers.add(7);
    numbers.add(8);

    // Show which numbers between 1 and 10 are in the set
    for (int i = 1; i <= 10; i++) {
      if (numbers.contains(i)) {
        System.out.println(i + " was found in the set.");//4, 7, 8
      } else {
        System.out.println(i + " was not found in the set.");//1, 2, 3, 5, 6, 9, 10
      }
    }
  }
}
/* Set and hashset 
Set<Integer>=new HashSet<Integer>();*/
