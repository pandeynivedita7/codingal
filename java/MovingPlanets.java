import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class MovingPlanets {

    public static void main(String args[]) {

        String names[] = {// List of planet names
            "Mercury", "Venus", "Earth",
            "Mars", "Jupiter",
            "Saturn", "Uranus",
            "Neptune", "Pluto"
        };

        List planets = new ArrayList();// Create a new ArrayList to store the planet names

        for (int i = 0; i < names.length; i++) {// Loop through the names array and add each planet name to the planets list
            planets.add(names[i]);// Add the planet name to the planets list
        }

        ListIterator lit = planets.listIterator();// Create a ListIterator to traverse the list of planets 

        String s;// Declare a string variable to hold the planet name

        lit.next();// Move the iterator to the next element in the list
        lit.next();// Move the iterator to the next element in the list

        s = (String) lit.next();

        lit.remove();// Remove the current element from the list

        lit.next();// forward the iterator to the next element in the list
        lit.next();
        lit.next();

        lit.add(s);// Add the removed planet name back to the list

        lit.next();

        lit.previous();// Move the iterator to the previous element in the list

        lit.previous();//   

        s = (String) lit.previous();// 

        lit.remove();

        lit.next();

        lit.next();

        lit.add(s);

        Iterator it = planets.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}