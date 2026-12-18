// Parent Class
class Animal {
    void sound() {
        System.out.println("Animal makes a sound.");
    }
}

// Child Class
class Dog extends Animal {

    @Override
    void sound() {
        // Call parent class method
        super.sound();

        // Child class method
        System.out.println("Dog barks.");
    }
}

// Main Class
public class MainOverridingSound {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
    }
}