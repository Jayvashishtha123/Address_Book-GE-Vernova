
public class Contact {

    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String phoneNumber;
    private String email;
    private int pin;

    public Contact(String firstName, String lastName, String address,
                   String city, String state, String phoneNumber,
                   String email, int pin) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.pin = pin;
    }

    @Override
    public String toString() {
        return firstName + "," +
                lastName + "," +
                address + "," +
                city + "," +
                state + "," +
                phoneNumber + "," +
                email + "," +
                pin;
    }
}
