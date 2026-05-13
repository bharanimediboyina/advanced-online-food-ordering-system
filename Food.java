import java.util.ArrayList;

// Food Class
class FoodItem {

    private int itemId;
    private String itemName;
    private double price;

    // Constructor
    FoodItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
    }

    // Display Food Item
    public void displayItem() {
        System.out.println(itemId + " - " + itemName + " - Rs." + price);
    }

    public double getPrice() {
        return price;
    }

    public String getItemName() {
        return itemName;
    }
}

// Multithreading
class OrderThread extends Thread {

    String customerName;

    OrderThread(String customerName) {
        this.customerName = customerName;
    }

    public void run() {
        System.out.println("Order Processing for: " + customerName);
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("===== Advanced Online Food Ordering System =====");

        // Collection Framework - ArrayList
        ArrayList<FoodItem> menu = new ArrayList<>();

        menu.add(new FoodItem(1, "Burger", 120));
        menu.add(new FoodItem(2, "Pizza", 250));
        menu.add(new FoodItem(3, "Fried Rice", 180));

        System.out.println("\nAvailable Food Items:");
        System.out.println("--------------------------------");

        // Display Menu
        for (FoodItem item : menu) {
            item.displayItem();
        }

        try {

            // Customer Order
            String customerName = "Bharani";

            FoodItem orderedItem = menu.get(1);

            System.out.println("\nCustomer Name : " + customerName);
            System.out.println("Ordered Item  : " + orderedItem.getItemName());
            System.out.println("Total Amount  : Rs." + orderedItem.getPrice());

            // Multithreading
            OrderThread t1 = new OrderThread(customerName);
            t1.start();

        } catch (Exception e) {

            // Exception Handling
            System.out.println("Error: " + e.getMessage());
        }
    }
}
