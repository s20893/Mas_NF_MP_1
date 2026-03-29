import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Employee extends Person {
    private String position;
    private String phoneNumber; // optional

    private static List<Employee> extent = new ArrayList<>();
    private static String companyName = "EventRent Pro";

    public Employee(String firstName, String lastName, LocalDate birthDate, Address address, String position) {
        super(firstName, lastName, birthDate, address);
        this.position = position;
        this.phoneNumber = null;
        extent.add(this);
    }

    public Employee(String firstName, String lastName, LocalDate birthDate, Address address, String position, String phoneNumber) {
        super(firstName, lastName, birthDate, address);
        this.position = position;
        this.phoneNumber = phoneNumber;
        extent.add(this);
    }

    public String getPosition() {
        return position;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmployeeCode() {
        return (getFirstName().substring(0, 1) + getLastName().substring(0, 1)).toUpperCase()
                + "-" + getAge();
    }

    public static List<Employee> getExtent() {
        return new ArrayList<>(extent);
    }

    public static void showAllEmployees() { //extent
        System.out.println("=== Employee extent ===");
        for (Employee employee : extent) {
            System.out.println(employee);
        }
    }

    public static void saveExtent(String fileName) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(extent);
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadExtent(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            extent = (List<Employee>) ois.readObject();
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                super.toString() +
                ", position=" + position +
                ", phoneNumber=" + (phoneNumber == null ? "null" : phoneNumber) +
                ", employeeCode=" + getEmployeeCode() +
                ", companyName=" + companyName +
                '}';
    }
}