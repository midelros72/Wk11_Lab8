package Inventory;

import java.util.HashMap;
import java.util.Map;

public class InventoryMgmt {

    // Thread-safe shared inventory
    private Map<String, Integer> inventory = new HashMap<>();

    // Add stock safely using synchronized
    public synchronized void addStock(String productId, int quantity) {
        int currentQty = inventory.getOrDefault(productId, 0);
        inventory.put(productId, currentQty + quantity);

        System.out.println(Thread.currentThread().getName() 
                + " added " + quantity + " units of " + productId 
                + ". New Stock: " + inventory.get(productId));
    }

    // Remove stock safely with validation
    public synchronized boolean removeStock(String productId, int quantity) {
        int currentQty = inventory.getOrDefault(productId, 0);

        if (currentQty < quantity) {
            System.out.println(Thread.currentThread().getName()
                    + " FAILED to remove " + quantity + " units of " + productId
                    + ". Not enough stock. Current Stock: " + currentQty);
            return false;
        }

        inventory.put(productId, currentQty - quantity);

        System.out.println(Thread.currentThread().getName()
                + " removed " + quantity + " units of " + productId
                + ". New Stock: " + inventory.get(productId));

        return true;
    }

    // Display inventory status
    public synchronized void displayInventory() {
        System.out.println("\n=== FINAL INVENTORY STATUS ===");
        for (String key : inventory.keySet()) {
            System.out.println(key + " → " + inventory.get(key));
        }
        System.out.println("==============================\n");
    }
}

