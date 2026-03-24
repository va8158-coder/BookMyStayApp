import java.util.HashMap;
import java.util.Map;

class RoomInventory {

    private Map<String, Integer> inventory = new HashMap<>();

    public void addRoomType(String roomType, int count) {
        inventory.put(roomType, count);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public boolean updateAvailability(String roomType, int change) {
        if (!inventory.containsKey(roomType)) {
            System.out.println("Room type not found");
            return false;
        }

        int updated = inventory.get(roomType) + change;

        if (updated < 0) {
            System.out.println("Not enough rooms available");
            return false;
        }

        inventory.put(roomType, updated);
        return true;
    }

    public void displayInventory() {
        System.out.println("\nRoom Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}

public class BookMyStayApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();

        // Initialize room types
        inventory.addRoomType("Single", 10);
        inventory.addRoomType("Double", 5);
        inventory.addRoomType("Suite", 2);

        inventory.displayInventory();

        // Availability check
        System.out.println("\nSingle Rooms Available: "
                + inventory.getAvailability("Single"));

        // Booking operation
        System.out.println("\nBooking 2 Single rooms...");
        if (inventory.updateAvailability("Single", -2)) {
            System.out.println("Booking successful.");
        }

        // Cancellation operation
        System.out.println("\nCancelling 1 Double room...");
        if (inventory.updateAvailability("Double", 1)) {
            System.out.println("Cancellation successful.");
        }

        // Edge case: overbooking
        System.out.println("\nTrying to book 20 Suite rooms...");
        inventory.updateAvailability("Suite", -20);

        inventory.displayInventory();
    }
}