public class Main {
    public static void main(String[] args) {

        // Initialize inventory
        UC3 inventory = new UC3();

        // Register room types
        inventory.addRoomType("Single", 10);
        inventory.addRoomType("Double", 5);
        inventory.addRoomType("Suite", 2);

        // Display initial inventory
        inventory.displayInventory();

        // Check availability
        System.out.println("\nAvailable Single Rooms: " + inventory.getAvailability("Single"));

        // Book a room (decrease count)
        inventory.updateAvailability("Single", -2);

        // Cancel booking (increase count)
        inventory.updateAvailability("Double", 1);

        // Attempt invalid update
        inventory.updateAvailability("Suite", -5);

        // Display updated inventory
        System.out.println("\nUpdated Inventory:");
        inventory.displayInventory();
    }
}