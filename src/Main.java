
public class Main {

    public static void main(String[] args) {

        // Create Flight objects
        Flight flight1 = new Flight(
                "KC101", "Astana", "10:00", 25000
        );

        Flight flight2 = new Flight(
                "KC202", "Almaty", "14:30", 35000
        );

        // Create Passenger objects
        Passenger passenger1 = new Passenger(
                "Malika", "Baimurat",
                "malika@gmail.com", "N123456"
        );

        Passenger passenger2 = new Passenger(
                "Adam", "Smith",
                "adam@gmail.com", "N654321"
        );

        // Create Booking objects
        Booking booking1 = new Booking(
                "B001", passenger1, flight1, "Confirmed"
        );

        Booking booking2 = new Booking(
                "B002", passenger2, flight2, "Pending"
        );

        // Display booking information
        System.out.println("===== AIRLINE RESERVATION PORTAL =====");

        System.out.println("\n--- BOOKING 1 ---");
        booking1.displayInfo();

        System.out.println("\n--- BOOKING 2 ---");
        booking2.displayInfo();

        // Compare flight prices
        System.out.println("\n===== PRICE COMPARISON =====");

        if (flight1.getPrice() < flight2.getPrice()) {
            System.out.println("Flight " + flight1.getFlightNumber()
                    + " is cheaper.");
        } else if (flight1.getPrice() > flight2.getPrice()) {
            System.out.println("Flight " + flight2.getFlightNumber()
                    + " is cheaper.");
        } else {
            System.out.println("Both flights have the same price.");
        }
    }
}
