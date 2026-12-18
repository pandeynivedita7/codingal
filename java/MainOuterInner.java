// Outer class
class Outer {// outer class
    private int outerVar = 100;// outer class variable private 

    // Inner class
    class Inner {// inner class
        void display() {// inner class method
            System.out.println("Outer variable: " + outerVar);//    
        }
    }
}

// Main class
public class MainOuterInner {// main class
    public static void main(String[] args) {    // main method
        // Create outer class object
        Outer outer = new Outer();// outer class object

        // Create inner class object using outer object
        Outer.Inner inner = outer.new Inner();

        // Call inner class method
        inner.display();
    }
}
