// FoodItem.java
// Represents a single dish/item available on the college canteen menu.

public class FoodItem {
    // Instance variables (attributes of each food item)
    int id;
    String name;
    double price;

    // Parameterized Constructor to initialize a FoodItem object
    public FoodItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Method to display the food item details in a neat formatted row
    public void displayItem() {
        System.out.printf("%-5d %-22s Rs. %.2f\n", id, name, price);
    }
}