abstract class Animal {

    String name;

    Animal(String name) {
        this.name = name;
    }

    abstract void sound();

    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}
class Dog extends Animal {

    Dog(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " says Woof!");
    }
}
class Cat extends Animal {

    Cat(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " says Meow!");
    }
}
public class MainabstractAnimalDemo {

    public static void main(String[] args) {

        Dog d = new Dog("Bruno");
        Cat c = new Cat("Kitty");

        d.sound();
        d.sleep();

        c.sound();
        c.sleep();
    }
}