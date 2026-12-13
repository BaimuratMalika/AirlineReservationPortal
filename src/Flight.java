public class Flight {

        // Attributes
        private String flightNumber;
        private String destination;
        private String departureTime;
        private double price;

        // Constructor
        public Flight(String flightNumber, String destination,
                      String departureTime, double price) {
            this.flightNumber = flightNumber;
            this.destination = destination;
            this.departureTime = departureTime;
            this.price = price;
        }

        // Getters and Setters
        public String getFlightNumber() {
            return flightNumber;
        }

        public void setFlightNumber(String flightNumber) {
            this.flightNumber = flightNumber;
        }

        public String getDestination() {
            return destination;
        }

        public void setDestination(String destination) {
            this.destination = destination;
        }

        public String getDepartureTime() {
            return departureTime;
        }

        public void setDepartureTime(String departureTime) {
            this.departureTime = departureTime;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        // Method
        public void displayInfo() {
            System.out.println("Flight: " + flightNumber);
            System.out.println("Destination: " + destination);
            System.out.println("Departure: " + departureTime);
            System.out.println("Price: " + price);
        }
    }


