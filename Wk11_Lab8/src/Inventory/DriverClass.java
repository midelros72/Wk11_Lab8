package Inventory;

public class DriverClass {

    public static void main(String[] args) {

        InventoryMgmt inventory = new InventoryMgmt();

        // Initial stock
        inventory.addStock("P100", 50);

        // SALES thread (removes stock)
        Runnable salesTask = () -> {
            for (int i = 0; i < 5; i++) {
                inventory.removeStock("P100", 10);
                try { Thread.sleep(100); } catch (InterruptedException e) {}
            }
        };

        // RESTOCK thread (adds stock)
        Runnable restockTask = () -> {
            for (int i = 0; i < 3; i++) {
                inventory.addStock("P100", 20);
                try { Thread.sleep(150); } catch (InterruptedException e) {}
            }
        };

        // AUDIT thread (just displays stock intermittently)
        Runnable auditTask = () -> {
            for (int i = 0; i < 4; i++) {
                inventory.displayInventory();
                try { Thread.sleep(180); } catch (InterruptedException e) {}
            }
        };

        // Start 3 threads
        new Thread(salesTask, "Sales-Thread").start();
        new Thread(restockTask, "Restock-Thread").start();
        new Thread(auditTask, "Audit-Thread").start();
    }
}

