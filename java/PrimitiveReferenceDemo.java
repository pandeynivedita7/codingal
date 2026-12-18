public class Circle {

    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}
public class PrimitiveReferenceDemo {

    public static void main(String[] args) {

        // Primitive Variables
        int a = 50;
        int b = a;

        System.out.println("Primitive Variables");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        b = 100;

        System.out.println("\nAfter changing b:");
        System.out.println("a = " + a);// a remains unchanged
        System.out.println("b = " + b);// b is changed

        // Reference Variables
        Circle c1 = new Circle(10);// Create a Circle object with radius 10
        Circle c2 = c1;// c2 references the same Circle object as c1

        System.out.println("\nReference Variables");
        System.out.println("c1 radius = " + c1.getRadius());
        System.out.println("c2 radius = " + c2.getRadius());

        c2.setRadius(20);//When c2.setRadius(20) is executed, the object's radius changes.
    // setter and getter method are used to change and access the radius of the Circle object
        System.out.println("\nAfter changing c2 radius:");
        System.out.println("c1 radius = " + c1.getRadius());
        System.out.println("c2 radius = " + c2.getRadius());

        // Comparing References
        System.out.println("\nc1 == c2 : " + (c1 == c2));// == compares references (memory addresses) for objects.
    }
}
/* This program shows how primitive variables store actual values,
reference variables store the memory address of an object.
pointing to the same object.*/