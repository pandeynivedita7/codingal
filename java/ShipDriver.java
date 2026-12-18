public class ShipDriver {

    public static void main(String[] args) {

        Ship[] fleet = new Ship[6];

        fleet[0] = new Ship(true,300,150,30,
                "Sea Queen",40,
                "India","10-Aug-2026",
                "20-Aug-2026",
                "Mumbai","Dubai",
                "ABC Shipping");

        fleet[1] = new Ship(true,500,180,35,
                "Ocean Star",45,
                "India","15-Aug-2026",
                "25-Aug-2026",
                "Chennai","Singapore",
                "XYZ Marine");

        fleet[2] = new CargoShip(true,1000,220,45,
                "Cargo King",50,
                "USA","01-Sep-2026",
                "10-Sep-2026",
                "New York","London",
                "Global Cargo",
                "Electronics",
                "Crane",
                5,
                false,
                5000000);

        fleet[3] = new CargoShip(true,1200,240,50,
                "Cargo Max",55,
                "Japan","05-Sep-2026",
                "18-Sep-2026",
                "Tokyo","Sydney",
                "Asia Cargo",
                "Cars",
                "Forklift",
                8,
                false,
                9000000);

        String[] services1 = {
                "Swimming Pool",
                "WiFi",
                "Gym",
                "Spa"
        };

        String[] services2 = {
                "Casino",
                "Cinema",
                "Restaurant",
                "Kids Zone"
        };

        fleet[4] = new CruiseShip(true,800,250,55,
                "Royal Cruise",60,
                "Italy","12-Oct-2026",
                "22-Oct-2026",
                "Rome","Barcelona",
                "Royal Travels",
                1200,
                300,
                "International Buffet",
                services1,
                "Luxury");

        fleet[5] = new CruiseShip(true,900,260,60,
                "Ocean Dream",62,
                "France","15-Oct-2026",
                "30-Oct-2026",
                "Paris","Greece",
                "Dream Cruises",
                1500,
                350,
                "Continental Buffet",
                services2,
                "Premium");

        for (Ship currentShip : fleet) {

            currentShip.print();
            currentShip.displayPurpose();

            System.out.println("--------------------------------------");
        }
    }
}