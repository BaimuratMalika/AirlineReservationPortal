
public class Passenger {

    // Attributes
    private String firstName;
    private String lastName;
    private String email;
    private String passportNumber;

    // Constructor
    public Passenger(String firstName, String lastName,
                     String email, String passportNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.passportNumber = passportNumber;
    }

    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber;
    }

    // Method
    public void displayInfo() {
        System.out.println("Passenger: " + firstName + " " + lastName);
        System.out.println("Email: " + email);
        System.out.println("Passport: " + passportNumber);
    }
}

