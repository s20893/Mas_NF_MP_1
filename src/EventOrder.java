import java.io.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class EventOrder implements Serializable {
    private String orderNumber;
    private String eventName;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<String> additionalServices; // repeating
    private String notes; // optional
    private List<String> requiredZones; // repeating

    // associations
    private Customer customer;
    private Employee responsibleEmployee;
    private List<Equipment> equipmentList = new ArrayList<>();

    private static List<EventOrder> extent = new ArrayList<>();
    private static int standardPreparationHours = 24;

    public EventOrder(String orderNumber,
                      String eventName,
                      LocalDate startDate,
                      LocalDate endDate,
                      Customer customer) {
        validateDates(startDate, endDate);
        this.orderNumber = orderNumber;
        this.eventName = eventName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.customer = customer;
        this.additionalServices = new ArrayList<>();
        this.requiredZones = new ArrayList<>();
        this.notes = null;
        extent.add(this);
    }

    public EventOrder(String orderNumber,
                      String eventName,
                      LocalDate startDate,
                      LocalDate endDate,
                      String notes,
                      List<String> requiredZones,
                      List<String> additionalServices,
                      Customer customer,
                      Employee responsibleEmployee) {
        validateDates(startDate, endDate); //
        this.orderNumber = orderNumber;
        this.eventName = eventName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.notes = notes;
        this.requiredZones = new ArrayList<>(requiredZones);
        this.additionalServices = new ArrayList<>(additionalServices);
        this.customer = customer;
        this.responsibleEmployee = responsibleEmployee;
        extent.add(this);
    }

    private static void validateDates(LocalDate startDate, LocalDate endDate) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("endDate cannot be before startDate");
        }
    }

    public void assignEmployee(Employee employee) {
        this.responsibleEmployee = employee;
    }

    public void addEquipment(Equipment equipment) {
        if (equipment == null) {
            throw new IllegalArgumentException("equipment cannot be null");
        }

        for (EventOrder order : extent) {
            if (order == this) {
                continue;
            }

            if (order.equipmentList.contains(equipment) && datesOverlap(this.startDate, this.endDate, order.startDate, order.endDate)) {
                throw new IllegalArgumentException(
                        "This equipment is already assigned to another EventOrder in the same time interval."
                );
            }
        }

        equipmentList.add(equipment);
    }

    private boolean datesOverlap(LocalDate aStart, LocalDate aEnd, LocalDate bStart, LocalDate bEnd) {
        return !aEnd.isBefore(bStart) && !bEnd.isBefore(aStart);
    }

    public long getRentalDuration() {
        return ChronoUnit.DAYS.between(startDate, endDate) + 1;
    }

    public boolean getIsFutureEvent() {
        return startDate.isAfter(LocalDate.now());
    }

    public static List<EventOrder> getExtent() {
        return new ArrayList<>(extent);
    }

    public static void showExtent() {
        System.out.println("=== EventOrder extent ===");
        for (EventOrder eventOrder : extent) {
            System.out.println(eventOrder);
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
            extent = (List<EventOrder>) ois.readObject();
        }
    }

    @Override
    public String toString() {
        return "EventOrder{" +
                "orderNumber='" + orderNumber + '\'' +
                ", eventName='" + eventName + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", additionalServices=" + additionalServices +
                ", notes='" + notes + '\'' +
                ", requiredZones=" + requiredZones +
                ", rentalDuration=" + getRentalDuration() +
                ", isFutureEvent=" + getIsFutureEvent() +
                ", standardPreparationHours=" + standardPreparationHours +
                ", customer=" + (customer == null ? "null" : customer.getFirstName() + " " + customer.getLastName()) +
                ", responsibleEmployee=" + (responsibleEmployee == null ? "null" : responsibleEmployee.getFirstName() + " " + responsibleEmployee.getLastName()) +
                ", equipmentCount=" + equipmentList.size() +
                '}';
    }
}