public class SuperHeroTester {

    public static void main(String[] args) {

        // Create a Power object
        Power speed = new Power("Speed", 10);

        System.out.println("Creating the Flash!");

        // Create the Flash
        SuperHero theFlash = new SuperHero("The Flash", speed);

        System.out.println("Number of SuperHeroes Created:");
        System.out.println(SuperHero.getNumSuperHeroes());

        System.out.println();

        System.out.println("Creating Shazam!");

        // Create Shazam
        SuperHero shazam = new SuperHero("Shazam", speed);

        System.out.println("Number of SuperHeroes Created:");
        System.out.println(SuperHero.numSuperHeroes);
    }
}


// Power class
class Power {

    private String name;
    private int strength;

    // Constructor
    public Power(String theName, int theStrength) {
        name = theName;
        strength = theStrength;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for strength
    public int getStrength() {
        return strength;
    }

    // Setter for strength
    public void setStrength(int theStrength) {
        strength = theStrength;
    }

    // Setter for name
    public void setName(String theName) {
        name = theName;
    }

    // toString method
    public String toString() {
        return "Power: " + name + ", Strength: " + strength;
    }
}


// SuperHero class
class SuperHero {

    private String name;
    private Power superPower;

    // Static variable shared by all SuperHero objects
    public static int numSuperHeroes = 0;

    // Constructor
    public SuperHero(String heroName, Power power) {

        name = heroName;

        // Create a new Power object
        superPower = new Power(
            power.getName(),
            power.getStrength()
        );

        // Increase number of superheroes
        numSuperHeroes++;
    }

    // Static method
    public static int getNumSuperHeroes() {
        return SuperHero.numSuperHeroes;
    }
}