package store;

/**
 * Represents a customer's order in the system.
 *
 * Each order has a product name and price.
 * This class follows the Single Responsibility Principle (SRP) —
 * it only manages order-related information.
 */
public class Order {
    private String productName;
    private int price;

    public Order(String productName, int price) {
        this.productName = productName;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    /**
     * Displays information about the order.
     */
    public void showInfo() {
        System.out.println("Product: " + productName + " | Price: " + price + "₸");
    }
}
