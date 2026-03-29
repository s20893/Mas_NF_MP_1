import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {
    private String companyName; // optional

    private static List<Customer> extent = new ArrayList<>();
    private static int loyaltyPointsLimit = 1000;

    public Customer(String firstName, String lastName, LocalDate birthDate, Address address) {
        super(firstName, lastName, birthDate, address);
        this.companyName = null;
        extent.add(this);
    }

    public Customer(String firstName, String lastName, LocalDate birthDate, Address address, String companyName) {
        super(firstName, lastName, birthDate, address);
        this.companyName = companyName;
        extent.add(this);
    }

    public String getCompanyName() {
        return companyName;
    }

    public static List<Customer> getExtent() {
        return new ArrayList<>(extent);
    }

    public static void showAllCustomers() { //extent
        System.out.println("=== Customer extent ===");
        for (Customer customer : extent) {
            System.out.println(customer);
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
            extent = (List<Customer>) ois.readObject();
        }
    }

    @Override
    public String toString() {
        return "Customer{" +
                super.toString() +
                ", companyName=" +
                (companyName == null ? "null" : companyName) +
                ", loyaltyPointsLimit=" +
                loyaltyPointsLimit +
                '}';
    }
}