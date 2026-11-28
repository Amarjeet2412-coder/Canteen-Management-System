// Order.java
// Represents a single customer order, stores selected items & quantities,
// calculates the total bill, and generates the printed receipt.

public class Order {
    // Instance variables
    int orderId;
    FoodItem[] orderedItems; // Array to store selected FoodItem objects
    int[] quantities;        // Parallel array to store quantity of each item
    int itemCount;           // Tracks how many distinct items are in this order

    // Constructor to initialize an empty order with a unique ID
    public Order(int orderId) {
        this.orderId = orderId;
        this.orderedItems = new FoodItem[10]; // Maximum 10 distinct items per order
        this.quantities = new int[10];
        this.itemCount = 0;
    }

    // Method 1 (Ordering Module): Add an item and its quantity to the order
    public void addItem(FoodItem item, int quantity) {
        if (quantity <= 0) {
            System.out.println("Invalid quantity! Quantity must be at least 1.");
            return;
        }

        // Check if the item is already in the order; if so, just increase its quantity
        for (int i = 0; i < itemCount; i++) {
            if (orderedItems[i].id == item.id) {
                quantities[i] += quantity;
                System.out.println("Updated " + item.name + " quantity to " + quantities[i]);
                return;
            }
        }

        // Otherwise, add as a new entry if space is available
        if (itemCount < orderedItems.length) {
            orderedItems[itemCount] = item;
            quantities[itemCount] = quantity;
            itemCount++;
            System.out.println("Added: " + item.name + " x " + quantity);
        } else {
            System.out.println("Order limit reached! Cannot add more than 10 distinct items.");
        }
    }

    // Method 2 (Billing Module): Calculate total bill amount
    public double calculateTotal() {
        double total = 0.0;
        for (int i = 0; i < itemCount; i++) {
            total += orderedItems[i].price * quantities[i];
        }
        return total;
    }

    // Method 3 (Billing Module): Generate and print a neat receipt
    public void printReceipt() {
        System.out.println("\n==========================================");
        System.out.println("        COLLEGE CANTEEN RECEIPT           ");
        System.out.println("==========================================");
        System.out.println("Order ID : #" + orderId);
        System.out.println("------------------------------------------");
        System.out.printf("%-18s %-5s %-8s %-8s\n", "Item", "Qty", "Price", "Total");
        System.out.println("------------------------------------------");

        for (int i = 0; i < itemCount; i++) {
            double itemTotal = orderedItems[i].price * quantities[i];
            System.out.printf("%-18s %-5d %-8.2f %-8.2f\n",
                    orderedItems[i].name,
                    quantities[i],
                    orderedItems[i].price,
                    itemTotal);
        }

        System.out.println("------------------------------------------");
        System.out.printf("GRAND TOTAL : Rs. %.2f\n", calculateTotal());
        System.out.println("==========================================\n");
    }
}