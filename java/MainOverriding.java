// Parent Class
class Animal {// parent class
    void sound() {  // method of parent class
        System.out.println("Animal makes a sound.");// SOP
    }
}

// Child Class
class Dog extends Animal {// child class extends parent class
    @Override// annotation to indicate method overriding
    void sound() {// method of child class
        System.out.println("Dog barks.");// SOP
    }
}

// Main Class
public class MainOverriding {
    public static void main(String[] args) {

        // Creating object of child class
        Dog d = new Dog();// object of child class

        // Calling overridden method
        d.sound();// object name.method name
    }
}