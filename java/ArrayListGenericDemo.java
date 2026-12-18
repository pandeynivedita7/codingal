import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListGenericDemo {

    public static void main(String[] args) {

        // Create an ArrayList that stores only Strings
        ArrayList<String> data = new ArrayList<String>();

        // Add elements
        data.add("Hello");
        data.add("Goodbye");

        // This statement will cause a compile-time error
        // data.add(new Date());

        // Create an iterator
        Iterator<String> it = data.iterator();// loops of collection

        // Display all elements
        while (it.hasNext()) {// check if there is a next element true or false

            String s = it.next();

            System.out.println(s);
        }
    }
}