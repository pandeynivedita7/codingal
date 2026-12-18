public class CargoShip extends Ship {

    private String cargoType;
    private String loadingMethod;
    private int numberOfCranes;
    private boolean contraband;
    private double cargoValue;

    public CargoShip() {
        super();
    }

    public CargoShip(boolean floating, int capacity,
            double length, double width,
            String name, double height,
            String origin, String departureDate,
            String arrivalDate,
            String departingPort,
            String arrivalPort,
            String owner,
            String cargoType,
            String loadingMethod,
            int numberOfCranes,
            boolean contraband,
            double cargoValue) {

        super(floating, capacity, length, width, name,
                height, origin, departureDate,
                arrivalDate, departingPort,
                arrivalPort, owner);

        this.cargoType = cargoType;
        this.loadingMethod = loadingMethod;
        this.numberOfCranes = numberOfCranes;
        this.contraband = contraband;
        this.cargoValue = cargoValue;
    }

    public void loadCargo() {
        System.out.println("Loading Cargo...");
    }

    @Override
    public void displayPurpose() {
        System.out.println("This vessel transports commercial cargo.");
    }

    @Override
    public void print() {

        super.print();

        System.out.println("Cargo Type : " + cargoType);
        System.out.println("Loading Method : " + loadingMethod);
        System.out.println("Number Of Cranes : " + numberOfCranes);
        System.out.println("Contraband : " + contraband);
        System.out.println("Cargo Value : $" + cargoValue);
    }
}