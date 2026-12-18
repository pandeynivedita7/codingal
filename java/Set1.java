import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Set1 {

    // Add elements to the Set
    static void fill(Set s) {// Fill the Set with elements
        s.addAll(Arrays.asList(// Add elements to the Set
                "one two three four five six seven".split(" ")));// Split the string into an array of words and add them to the Set
    }

    // Test different Set implementations
    public static void test(Set s) {// Test the Set implementation

        // Display Set class name
        System.out.println(
                s.getClass().getName().replaceAll("\\w+\\.", ""));// Get the class name of the Set implementation and print it

        // Add elements three times
        fill(s);// Fill the Set with elements
        fill(s);// Fill the Set with elements
        fill(s);// Fill the Set with elements

        // Print Set
        System.out.println(s);

        // Add duplicate elements
        s.addAll(s);//  Add all elements of the Set to itself
        s.add("one");// Add a duplicate element to the Set
        s.add("one");// 
        s.add("one");// Add a duplicate element to the Set

        // Print again
        System.out.println(s);// Print the Set again to show that duplicates are not added

        // Search an element
        System.out.println(
                "s.contains(\"one\") : "
                        + s.contains("one"));// Check if the Set contains the element "one" and print the result
    }

    public static void main(String[] args) {

        test(new HashSet());// Test the HashSet implementation

        test(new TreeSet());//  Test the TreeSet implementation

        test(new LinkedHashSet());//    Test the LinkedHashSet implementation
    }
}