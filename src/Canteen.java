// Canteen.java
// Manages the canteen's food menu and the FIFO (First In, First Out) order queue.

public class Canteen {
    // Instance variables and arrays
    FoodItem[] menu;      // Stores available canteen menu items
    Order[] orderQueue;   // Fixed-size array acting as a FIFO queue
    int queueCount;       // Number of pending orders currently in the queue
    int nextOrderId;      // Auto-incrementing ID for new orders

    // Constructor: Initializes the menu items and empty FIFO queue
    public Canteen() {
        // Initialize menu with 6 standard college canteen items
        menu = new FoodItem[6];
        menu[0] = new FoodItem(1, "Masala Dosa", 50.00);
        menu[1] = new FoodItem(2, "Idli Vada (2 pcs)", 35.00);
        menu[2] = new FoodItem(3, "Veg Fried Rice", 65.00);
        menu[3] = new FoodItem(4, "Samosa (2 pcs)", 25.00);
        menu[4] = new FoodItem(5, "Filter Coffee", 20.00);
        menu[5] = new FoodItem(6, "Fresh Lime Juice", 30.00);

        // Initialize queue capacity for up to 20 pending orders
        orderQueue = new Order[20];
        queueCount = 0;
        nextOrderId = 101;
    }

    // Generate a unique order ID and increment for the next customer
    public int generateOrderId() {
        int currentId = nextOrderId;
        nextOrderId++;
        return currentId;
    }

    // Display the complete food menu
    public void displayMenu() {
        System.out.println("\n============= CANTEEN MENU =============");
        System.out.printf("%-5s %-22s %s\n", "ID", "Item Name", "Price");
        System.out.println("----------------------------------------");
        for (int i = 0; i < menu.length; i++) {
            menu[i].displayItem();
        }
        System.out.println("========================================\n");
    }

    // Find and return a FoodItem by its menu ID (returns null if invalid ID)
    public FoodItem getMenuItem(int itemId) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].id == itemId) {
                return menu[i];
            }
        }
        return null;
    }

    // Add a confirmed order to the rear of the FIFO queue (Enqueue)
    public void enqueueOrder(Order newOrder) {
        if (queueCount < orderQueue.length) {
            orderQueue[queueCount] = newOrder;
            queueCount++;
            System.out.println("Order #" + newOrder.orderId + " added to queue!");
            System.out.println("Your Queue Number / Position: " + queueCount);
        } else {
            System.out.println("Queue is full! Please wait for pending orders to complete.");
        }
    }

    // Complete the first pending order in FIFO order (Dequeue + Left Shift)
    public void completeNextOrder() {
        if (queueCount == 0) {
            System.out.println("\nNo pending orders in the queue right now.");
            return;
        }

        // The order at index 0 is always the oldest (First In)
        Order completedOrder = orderQueue[0];
        System.out.println("\n[COMPLETED] Order #" + completedOrder.orderId
                + " (Amount: Rs. " + String.format("%.2f", completedOrder.calculateTotal()) + ") is ready!");

        // Shift all remaining orders one position forward (to the left)
        for (int i = 0; i < queueCount - 1; i++) {
            orderQueue[i] = orderQueue[i + 1];
        }

        // Clear the last duplicate reference and reduce queueCount
        orderQueue[queueCount - 1] = null;
        queueCount--;
    }

    // Display all pending orders in the queue
    public void displayQueue() {
        System.out.println("\n========= CURRENT ORDER QUEUE =========");
        if (queueCount == 0) {
            System.out.println("No pending orders. The queue is empty!");
        } else {
            System.out.printf("%-10s %-12s %-10s %s\n", "Position", "Order ID", "Items", "Total Bill");
            System.out.println("---------------------------------------");
            for (int i = 0; i < queueCount; i++) {
                System.out.printf("%-10d #%-11d %-10d Rs. %.2f\n",
                        (i + 1),
                        orderQueue[i].orderId,
                        orderQueue[i].itemCount,
                        orderQueue[i].calculateTotal());
            }
        }
        System.out.println("=======================================\n");
    }

    // Allow a customer to check their exact position using their Order ID
    public void checkOrderPosition(int searchOrderId) {
        for (int i = 0; i < queueCount; i++) {
            if (orderQueue[i].orderId == searchOrderId) {
                System.out.println("\nOrder #" + searchOrderId + " is currently at Queue Position: " + (i + 1));
                if (i == 0) {
                    System.out.println("Status: Being prepared next!");
                } else {
                    System.out.println("Orders ahead of you: " + i);
                }
                return;
            }
        }
        System.out.println("\nOrder #" + searchOrderId + " was not found in the active queue (either completed or invalid ID).");
    }
}