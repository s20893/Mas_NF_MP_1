import java.io.Serializable;

public class Address implements Serializable {
    private String city;
    private String street;
    private String postalCode;
    private String buildingNumber;

    public Address(String city, String street, String postalCode, String buildingNumber) {
        this.city = city;
        this.street = street;
        this.postalCode = postalCode;
        this.buildingNumber = buildingNumber;
    }

    public String getCity() {
        return city;
    }

    public String getStreet() {
        return street;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getBuildingNumber() {
        return buildingNumber;
    }

    @Override
    public String toString() {
        return street + " " + buildingNumber + ", " + postalCode + " " + city;
    }
}