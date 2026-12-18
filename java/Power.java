class Power {
    private String name;
    private int strength;

    public Power(String theName, int theStrength) {
        name = theName;
        strength = theStrength;
    }

    public String getName() {
        return name;
    }

    public int getStrength() {
        return strength;
    }

    public void setStrength(int theStrength) {
        strength = theStrength;
    }
}


class SecretIdentity {
    private String realName;
    private String occupation;
    private String homePlanet;

    public SecretIdentity(String name, String occupat, String planet) {
        realName = name;
        occupation = occupat;
        homePlanet = planet;
    }

    public String getRealName() {
        return realName;
    }

    public String getOccupation() {
        return occupation;
    }

    public String getHomePlanet() {
        return homePlanet;
    }

    public String toString() {
        return "Real Name: " + realName +
               " is from planet " + homePlanet +
               " and works as a " + occupation + ".";
    }
}


class SuperHero {
    private String name;
    private Power superPower;
    private SecretIdentity identity;

    public SuperHero(String heroName, Power power,
                     SecretIdentity theIdentity) {

        name = heroName;

        superPower = new Power(
            power.getName(),
            power.getStrength()
        );

        identity = new SecretIdentity(
            theIdentity.getRealName(),
            theIdentity.getOccupation(),
            theIdentity.getHomePlanet()
        );
    }

    public int getStrength() {
        return superPower.getStrength();
    }

    public SecretIdentity getIdentity() {
        return identity;
    }

    public String toString() {
        return name + "'s secret identity: " + identity;
    }
}


public class SuperHeroTester {

    public static void main(String[] args) {

        // Create a Power object
        Power superStrength =
            new Power("Super Strength", 100);

        // Create a SecretIdentity object
        SecretIdentity clarkKent =
            new SecretIdentity(
                "Clark Kent",
                "Journalist",
                "Krypton"
            );

        // Create a SuperHero object
        SuperHero superMan =
            new SuperHero(
                "Superman",
                superStrength,
                clarkKent
            );

        // Print SecretIdentity
        System.out.println(superMan.getIdentity());

        // Print SuperHero
        System.out.println(superMan);

        // Print SuperHero strength
        System.out.println("Power Strength: "
                           + superMan.getStrength());
    }
}