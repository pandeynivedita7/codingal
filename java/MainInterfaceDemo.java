// Interface defining the behavior contract
interface Transporter {// diamond problem: interface is a contract that classes can implement, but it cannot be instantiated directly
    void transport(); // Public and abstract by default
}

// Another interface to show multiple inheritance
interface GPS {
    void trackLocation();
}

// Class implementing multiple interfaces
class Drone implements Transporter, GPS {// Concrete class providing implementations for both interfaces
    @Override//
    public void transport() {
        System.out.println("Drone is flying goods to the destination.");
    }

    @Override
    public void trackLocation() {
        System.out.println("GPS: Lat 40.7128, Lon -74.0060");
    }
}

public class MainInterfaceDemo {
    public static void main(String[] args) {
        Drone myDrone = new Drone();
        myDrone.transport();
        myDrone.trackLocation();
    }
}
