// Main.java
// Entry point of the Canteen Ordering, Billing and Queue Management System.
// Connects user console input with Canteen and Order methods.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Canteen canteen = new Canteen(); // Create the Canteen object
        int choice = 0;

        System.out.println("===================================================");
        System.out.println("  WELCOME TO COLLEGE CANTEEN MANAGEMENT SYSTEM     ");
        System.out.println("===================================================");

        // Main console loop runs until the user chooses Option 6 (Exit)
        while (choice != 6) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. View Food Menu");
            System.out.println("2. Place New Order");
            System.out.println("3. View Current Order Queue");
            System.out.println("4. Check My Order Queue Position");
            System.out.println("5. Complete Next Order (Operator)");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            // Basic input check so non-numeric input does not crash the program
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number between 1 and 6.");
                scanner.next(); // Clear invalid token
                continue;
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    // Module 1: Display Menu
                    canteen.displayMenu();
                    break;

                case 2:
                    // Module 2 & 3: Ordering & Billing
                    placeCustomerOrder(scanner, canteen);
                    break;

                case 3:
                    // Module 4: View Full FIFO Queue
                    canteen.displayQueue();
                    break;

                case 4:
                    // Module 4: Check Specific Order Position
                    System.out.print("Enter your Order ID: ");
                    if (scanner.hasNextInt()) {
                        int searchId = scanner.nextInt();
                        canteen.checkOrderPosition(searchId);
                    } else {
                        System.out.println("Invalid Order ID! Please enter a valid number.");
                        scanner.next();
                    }
                    break;

                case 5:
                    // Module 4: Operator Completes Next Order (FIFO)
                    canteen.completeNextOrder();
                    break;

                case 6:
                    System.out.println("Thank you for using the Canteen Management System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select an option between 1 and 6.");
            }
        }

        scanner.close();
    }

    // Helper method to keep main() clean while handling multi-item ordering
    public static void placeCustomerOrder(Scanner scanner, Canteen canteen) {
        canteen.displayMenu();

        int newId = canteen.generateOrderId();
        Order currentOrder = new Order(newId); // Create a new Order object
        char addMore = 'y';

        while (addMore == 'y' || addMore == 'Y') {
            System.out.print("Enter Food Item ID to order: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a numeric Item ID.");
                scanner.next();
                continue;
            }
            int itemId = scanner.nextInt();

            FoodItem selectedItem = canteen.getMenuItem(itemId);
            if (selectedItem == null) {
                System.out.println("Item ID not found! Please choose a valid ID from the menu.");
                continue;
            }

            System.out.print("Enter quantity for " + selectedItem.name + ": ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid quantity! Please enter a whole number.");
                scanner.next();
                continue;
            }
            int quantity = scanner.nextInt();

            // Add selected item to the order
            currentOrder.addItem(selectedItem, quantity);

            System.out.print("Do you want to add another item? (y/n): ");
            addMore = scanner.next().charAt(0);
        }

        // Confirm order only if at least 1 valid item was added
        if (currentOrder.itemCount > 0) {
            currentOrder.printReceipt();          // Module 3: Print Bill
            canteen.enqueueOrder(currentOrder);   // Module 4: Add to FIFO Queue
        } else {
            System.out.println("No items were added. Order cancelled.");
        }
    }
}