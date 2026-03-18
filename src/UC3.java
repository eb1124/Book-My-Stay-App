import java.util.HashMap;
import java.util.Map;

public class UC3 {

    // Centralized storage for room availability
    private Map<String, Integer> inventory;

    // Constructor to initialize inventory
    public UC3() {
        inventory = new HashMap<>();
    }

    // Register a new room type with count
    public void addRoomType(String roomType, int count) {
        inventory.put(roomType, count);
    }

    // Get availability of a specific room type
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    // Update availability (increase or decrease)
    public boolean updateAvailability(String roomType, int change) {
        if (!inventory.containsKey(roomType)) {
            System.out.println("Room type not found: " + roomType);
            return false;
        }

        int current = inventory.get(roomType);
        int updated = current + change;

        if (updated < 0) {
            System.out.println("Not enough rooms available for: " + roomType);
            return false;
        }

        inventory.put(roomType, updated);
        return true;
    }

    // Display all room availability
    public void displayInventory() {
        System.out.println("Current Room Inventory:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}