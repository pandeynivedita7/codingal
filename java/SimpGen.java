// Generic class with two type parameters
class TwoGen<T, V> {

    T ob1;
    V ob2;

    // Constructor
    TwoGen(T o1, V o2) {
        ob1 = o1;
        ob2 = o2;
    }

    // Display data types
    void showTypes() {
        System.out.println("Type of T is: " + ob1.getClass().getName());
        System.out.println("Type of V is: " + ob2.getClass().getName());
    }

    // Return first object
    T getob1() {
        return ob1;
    }

    // Return second object
    V getob2() {
        return ob2;
    }
}

// Driver class
public class SimpGen {

    public static void main(String[] args) {

        // Integer and String
        TwoGen<Integer, String> tgObj =
                new TwoGen<Integer, String>(88, "Generics");

        // Display types
        tgObj.showTypes();

        // Get values
        int value = tgObj.getob1();
        String text = tgObj.getob2();

        System.out.println("Value 1 = " + value);
        System.out.println("Value 2 = " + text);
    }
}