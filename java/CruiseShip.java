public class CruiseShip extends Ship {

    private double ticketPrice;
    private int numberOfRooms;
    private String buffetMenu;
    private String[] services;
    private String cruiseType;

    public CruiseShip() {
        super();
    }

    public CruiseShip(boolean floating,
            int capacity,
            double length,
            double width,
            String name,
            double height,
            String origin,
            String departureDate,
            String arrivalDate,
            String departingPort,
            String arrivalPort,
            String owner,
            double ticketPrice,
            int numberOfRooms,
            String buffetMenu,
            String[] services,
            String cruiseType) {

        super(floating, capacity, length, width,
                name, height, origin,
                departureDate, arrivalDate,
                departingPort, arrivalPort,
                owner);

        this.ticketPrice = ticketPrice;
        this.numberOfRooms = numberOfRooms;
        this.buffetMenu = buffetMenu;
        this.services = services;
        this.cruiseType = cruiseType;
    }

    public void boardPassengers() {
        System.out.println("Passengers Boarding...");
    }

    @Override
    public void displayPurpose() {
        System.out.println("This vessel transports and entertains passengers.");
    }

    @Override
    public void print() {

        super.print();

        System.out.println("Ticket Price : $" + ticketPrice);
        System.out.println("Rooms : " + numberOfRooms);
        System.out.println("Buffet : " + buffetMenu);
        System.out.println("Cruise Type : " + cruiseType);

        System.out.println("Services :");

        for (String service : services)
            System.out.println("- " + service);
    }
}