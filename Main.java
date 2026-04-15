import java.util.*;

// Vehicle Class
class Vehicle {
    private String vehicleId;
    private String vehicleType;
    private long entryTime;

    public Vehicle(String vehicleId, String vehicleType) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.entryTime = System.currentTimeMillis();
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public long getEntryTime() {
        return entryTime;
    }
}

// Parking Slot Class
class ParkingSlot {
    private String slotType;
    private Vehicle vehicle;

    public ParkingSlot(String slotType) {
        this.slotType = slotType;
        this.vehicle = null;
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public String getSlotType() {
        return slotType;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void parkVehicle(Vehicle v) {
        this.vehicle = v;
    }

    public void removeVehicle() {
        this.vehicle = null;
    }
}

// Parking Lot Class
class ParkingLot {
    private ParkingSlot[] slots;

    public ParkingLot(int totalSlots) {
        slots = new ParkingSlot[totalSlots];

        // Assign slot types (example distribution)
        for (int i = 0; i < totalSlots; i++) {
            if (i < totalSlots / 3)
                slots[i] = new ParkingSlot("Bike");
            else if (i < 2 * totalSlots / 3)
                slots[i] = new ParkingSlot("Car");
            else
                slots[i] = new ParkingSlot("Truck");
        }
    }

    // Park Vehicle
    public void parkVehicle(String id, String type) {
        for (int i = 0; i < slots.length; i++) {
            if (slots[i].isAvailable() && slots[i].getSlotType().equalsIgnoreCase(type)) {
                Vehicle v = new Vehicle(id, type);
                slots[i].parkVehicle(v);
                System.out.println("Vehicle " + id + " parked in Slot " + (i + 1));
                return;
            }
        }
        System.out.println("No available slot for " + type);
    }

    // Remove Vehicle
    public void removeVehicle(String id) {
        for (int i = 0; i < slots.length; i++) {
            if (!slots[i].isAvailable() &&
                slots[i].getVehicle().getVehicleId().equals(id)) {

                Vehicle v = slots[i].getVehicle();
                long exitTime = System.currentTimeMillis();
                long duration = (exitTime - v.getEntryTime()) / (1000 * 60 * 60); // hours
                duration = Math.max(duration, 1); // minimum 1 hour

                int rate = 20; // ₹20 per hour
                long fee = duration * rate;

                slots[i].removeVehicle();

                System.out.println("Vehicle " + id + " removed");
                System.out.println("Parking Fee: ₹" + fee);
                return;
            }
        }
        System.out.println("Vehicle not found!");
    }

    // Display Slots
    public void displayStatus() {
        int occupied = 0;

        for (ParkingSlot slot : slots) {
            if (!slot.isAvailable()) {
                occupied++;
            }
        }

        System.out.println("Total Slots: " + slots.length);
        System.out.println("Occupied Slots: " + occupied);
        System.out.println("Available Slots: " + (slots.length - occupied));
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParkingLot lot = new ParkingLot(9);

        while (true) {
            System.out.println("\n--- Parking System ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. View Status");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Vehicle ID: ");
                    String id = sc.next();
                    System.out.print("Enter Vehicle Type (Bike/Car/Truck): ");
                    String type = sc.next();
                    lot.parkVehicle(id, type);
                    break;

                case 2:
                    System.out.print("Enter Vehicle ID: ");
                    String removeId = sc.next();
                    lot.removeVehicle(removeId);
                    break;

                case 3:
                    lot.displayStatus();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}