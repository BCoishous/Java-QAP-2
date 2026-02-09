/**
 * Person.java
 */
public class Person {
    private String lastName;
    private String firstName;
    private Address address;

    /**
     * Constructor for Person
     * @param lastName 
     * @param firstName 
     * @param address 
     */
    public Person(String lastName, String firstName, Address address) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.address = address;
    }

    /**
     * @return
     */
    @Override
    public String toString() {
        return firstName + " " + lastName + ", " + address.toString();
    }

    // Getters
    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public Address getAddress() {
        return address;
    }

    // Setters
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
