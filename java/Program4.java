// Abstract Class
abstract class Shape {

    // Instance variables
    protected int height;
    protected int width;

    // Abstract method
    abstract double area();
}

// Rectangle Class
class Rectangle extends Shape {

    // Constructor
    Rectangle(int height, int width) {
        this.height = height;
        this.width = width;
    }

    // Implement abstract method
    @Override
    double area() {
        return height * width;
    }
}

// Triangle Class
class Triangle extends Shape {

    // Constructor
    Triangle(int height, int width) {
        this.height = height;
        this.width = width;
    }

    // Implement abstract method
    @Override
    double area() {
        return 0.5 * height * width;
    }
}

// Main Class
public class Program4 {

    public static void main(String[] args) {

        // Shape reference (Abstract class reference)
        Shape shape;

        // Creating Rectangle object
        Rectangle rectangle = new Rectangle(2, 4);

        // Creating Triangle object
        Triangle triangle = new Triangle(2, 4);

        // Rectangle object assigned to Shape reference
        shape = rectangle;
        System.out.println("Area of Rectangle: " + shape.area());

        // Triangle object assigned to Shape reference
        shape = triangle;
        System.out.println("Area of Triangle: " + shape.area());
    }
}