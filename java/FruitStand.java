public class FruitStand
{
    // Declare the array (no memory allocated yet)
    private String[] fruitNames;

    public FruitStand()
    {
        // Allocate memory in the constructor
        fruitNames = new String[3];

        // Assign values using indexes
        fruitNames[0] = "apple";
        fruitNames[1] = "pear";
        fruitNames[2] = "peach";
    }
}