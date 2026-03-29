import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;

public abstract class Person implements Serializable {
    private String firstName;
    private String lastName;
    private Address address;
    private LocalDate birthDate;

    public Person(String firstName, String lastName, LocalDate birthDate, Address address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.address = address;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Address getAddress() {
        return address;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return firstName + " " + lastName +
                ", birthDate=" + birthDate +
                ", age=" + getAge() +
                ", address=" + address;
    }
}