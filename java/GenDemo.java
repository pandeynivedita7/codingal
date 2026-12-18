// Generic class
class Gen<T> {

    T ob;   // Object of type T

    // Constructor
    Gen(T o) {
        ob = o;
    }

    // Return object
    T getob() {
        return ob;
    }

    // Display data type
    void showType() {
        System.out.println("Type of T is: " + ob.getClass().getName());
    }
}

// Driver class
public class GenDemo {

    public static void main(String[] args) {

        // Integer object
        Gen<Integer> iOb = new Gen<Integer>(88);

        iOb.showType();

        int value = iOb.getob();

        System.out.println("Value = " + value);

        System.out.println();

        // String object
        Gen<String> strOb = new Gen<String>("Generics Test");

        strOb.showType();

        String s = strOb.getob();

        System.out.println("Value = " + s);
    }
}
/* Why use generics? 
data type
Object ob="Generics Test"
String s=(String)ob;   explicit cast*/
/*
Gen<String> obj = new Gen<>("Hello");
String s = obj.getob();*/