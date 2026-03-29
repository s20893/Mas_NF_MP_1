import java.io.*;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class Equipment implements Serializable {
    private String name;
    private String serialNumber;
    private double purchasePrice;
    private int productionYear;
    private List<String> accessories; // repeating

    private static List<Equipment> extent = new ArrayList<>();
    private static double defaultDepositRate = 0.25; //kaucja 25% od poczatkowej wartosci sprzetu

    public Equipment(String name, String serialNumber, double purchasePrice, int productionYear) {
        this.name = name;
        this.serialNumber = serialNumber;
        this.purchasePrice = purchasePrice;
        this.productionYear = productionYear;
        this.accessories = new ArrayList<>();
        extent.add(this);
    }

    public Equipment(String name, String serialNumber, double purchasePrice, int productionYear, List<String> accessories) {
        this.name = name;
        this.serialNumber = serialNumber;
        this.purchasePrice = purchasePrice;
        this.productionYear = productionYear;
        this.accessories = new ArrayList<>(accessories);
        extent.add(this);
    }

    public String getName() {
        return name;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public List<String> getAccessories() {
        return new ArrayList<>(accessories);
    }

    public int getEquipmentAge() {
        return Year.now().getValue() - productionYear;
    }

    public double getDepositValue() {
        return purchasePrice * defaultDepositRate;
    }

    public static List<Equipment> getExtent() {
        return new ArrayList<>(extent);
    }

    public static void showAllEquipment() { //extent
        System.out.println("=== Equipment extent ===");
        for (Equipment equipment : extent) {
            System.out.println(equipment);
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
            extent = (List<Equipment>) ois.readObject();
        }
    }

    @Override
    public String toString() {
        return "Equipment{" +
                "name='" + name + '\'' +
                ", serialNumber='" + serialNumber + '\'' +
                ", purchasePrice=" + purchasePrice +
                ", productionYear=" + productionYear +
                ", accessories=" + accessories +
                ", equipmentAge=" + getEquipmentAge() +
                ", depositValue=" + getDepositValue() +
                '}';
    }
}