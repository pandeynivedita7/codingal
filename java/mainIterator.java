/*Java Iterator loop collection 
utli 2 lib Arraylist iterator  loop
*/
import java.util.ArrayList;// arraylist lib
import java.util.Iterator;// iterator lib

public class MainIterator {
  public static void main(String[] args) {

    // Make a collection
    ArrayList<String> cars = new ArrayList<String>();
    //  var cars = new ArrayList<String>();
    // ArratList<Interger> numbers = new ArrayList<Integer>();
    //cars.add(1);
    cars.add("Volvo");
    cars.add("BMW");
    cars.add("Ford");
    cars.add("Mazda");

    // Get the iterator
    Iterator<String> it = cars.iterator(); // loop through the collection

    // Print the first item
    System.out.println(it.next());//Volvo
  }
}