import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        try {
            Address address1 = new Address("Warsaw", "Marszalkowska", "00-001", "10A");
            Address address2 = new Address("Krakow", "Dluga", "31-001", "22");
            Address address3 = new Address("Gdansk", "Morska", "80-001", "5B");

            Customer customer1 = new Customer("Jan", "Kowalski", LocalDate.of(1995, 5, 10), address1);
            Customer customer2 = new Customer("Anna", "Nowak", LocalDate.of(1988, 3, 15), address2, "Event Masters");

            Employee employee1 = new Employee("Piotr", "Zielinski", LocalDate.of(1990, 8, 20), address3, "Coordinator");
            Employee employee2 = new Employee("Maria", "Wisniewska", LocalDate.of(1992, 12, 1), address1, "Technician", "123456789");

            Equipment equipment1 = new Equipment("Speaker Set", "SPK-001", 5000.0, 2021,
                    Arrays.asList("Cables", "Transport Case"));
            Equipment equipment2 = new Equipment("LED Screen", "LED-010", 12000.0, 2022,
                    Arrays.asList("Mount", "Power Adapter"));
            Equipment equipment3 = new Equipment("Wireless Microphone", "MIC-111", 800.0, 2023);

            EventOrder order1 = new EventOrder(
                    "ORD-001",
                    "Tech Conference",
                    LocalDate.now().plusDays(10),
                    LocalDate.now().plusDays(12),
                    "Main stage setup",
                    Arrays.asList("Stage A", "VIP Zone"),
                    Arrays.asList("Transport", "Installation"),
                    customer2,
                    employee1
            );

            order1.addEquipment(equipment1);
            order1.addEquipment(equipment2);

            EventOrder order2 = new EventOrder(
                    "ORD-002",
                    "Small Workshop",
                    LocalDate.now().plusDays(20),
                    LocalDate.now().plusDays(20),
                    customer1
            );
            order2.assignEmployee(employee2);
            order2.addEquipment(equipment3);

            System.out.println("Age of customer1: " + customer1.getAge());
            System.out.println("Employee code of employee1: " + employee1.getEmployeeCode());
            System.out.println("Equipment age of equipment1: " + equipment1.getEquipmentAge());
            System.out.println("Deposit value of equipment2: " + equipment2.getDepositValue());
            System.out.println("Order1 duration: " + order1.getRentalDuration());
            System.out.println("Order1 future: " + order1.getIsFutureEvent());

            System.out.println();
            Customer.showExtent();
            System.out.println();
            Employee.showExtent();
            System.out.println();
            Equipment.showExtent();
            System.out.println();
            EventOrder.showExtent();

            Customer.saveExtent("customers.ser");
            Employee.saveExtent("employees.ser");
            Equipment.saveExtent("equipment.ser");
            EventOrder.saveExtent("orders.ser");

            Customer.loadExtent("customers.ser");
            Employee.loadExtent("employees.ser");
            Equipment.loadExtent("equipment.ser");
            EventOrder.loadExtent("orders.ser");

            System.out.println();
            System.out.println("=== Extents after loading ===");
            Customer.showExtent();
            Employee.showExtent();
            Equipment.showExtent();
            EventOrder.showExtent();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}