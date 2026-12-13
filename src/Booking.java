
public class Booking {

    // Attributes
    private String bookingId;
    private Passenger passenger;
    private Flight flight;
    private String status;

    // Constructor
    public Booking(String bookingId, Passenger passenger,
                   Flight flight, String status) {
        this.bookingId = bookingId;
        this.passenger = passenger;
        this.flight = flight;
        this.status = status;
    }

    // Getters and Setters
    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Method
    public void displayInfo() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Status: " + status);

        System.out.println("--- Passenger Information ---");
        passenger.displayInfo();

        System.out.println("--- Flight Information ---");
        flight.displayInfo();
    }
}

