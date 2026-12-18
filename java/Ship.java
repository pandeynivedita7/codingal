public class Ship {

    private boolean floating;
    private int capacity;
    private double length;
    private double width;
    private String name;
    private double height;
    private String origin;
    private String departureDate;
    private String arrivalDate;
    private String departingPort;
    private String arrivalPort;
    private String owner;

    // Default Constructor
    public Ship() {
        floating = true;
    }

    // Overloaded Constructor
    public Ship(boolean floating, int capacity, double length,
                double width, String name, double height,
                String origin, String departureDate,
                String arrivalDate, String departingPort,
                String arrivalPort, String owner) {

        this.floating = floating;
        this.capacity = capacity;
        this.length = length;
        this.width = width;
        this.name = name;
        this.height = height;
        this.origin = origin;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.departingPort = departingPort;
        this.arrivalPort = arrivalPort;
        this.owner = owner;
    }

    // Getters and Setters

    public boolean isFloating() {
        return floating;
    }

    public void setFloating(boolean floating) {
        this.floating = floating;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity >= 0)
            this.capacity = capacity;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length > 0)
            this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width > 0)
            this.width = width;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        if (height > 0)
            this.height = height;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate = departureDate;
    }

    public String getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(String arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public String getDepartingPort() {
        return departingPort;
    }

    public void setDepartingPort(String departingPort) {
        this.departingPort = departingPort;
    }

    public String getArrivalPort() {
        return arrivalPort;
    }

    public void setArrivalPort(String arrivalPort) {
        this.arrivalPort = arrivalPort;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public void displayPurpose() {
        System.out.println("This vessel provides general marine transportation.");
    }

    public void print() {

        System.out.println("\n------------ SHIP ------------");
        System.out.println("Name : " + name);
        System.out.println("Owner : " + owner);
        System.out.println("Origin : " + origin);
        System.out.println("Capacity : " + capacity);
        System.out.println("Length : " + length);
        System.out.println("Width : " + width);
        System.out.println("Height : " + height);
        System.out.println("Floating : " + floating);
        System.out.println("Departure Date : " + departureDate);
        System.out.println("Arrival Date : " + arrivalDate);
        System.out.println("Departing Port : " + departingPort);
        System.out.println("Arrival Port : " + arrivalPort);
    }
}