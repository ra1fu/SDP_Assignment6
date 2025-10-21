import payment.*;
import store.*;

/**
 * Client class — demonstrates the use of the Strategy Pattern.
 *
 * The main method creates an order and dynamically switches between
 * multiple payment strategies without changing the core business logic.
 */
public class Main {
    public static void main(String[] args) {
        // Create a new order
        Order order = new Order("Wireless Headphones", 35000);
        order.showInfo();

        // Create the payment context
        PaymentContext context = new PaymentContext();

        // Pay with KaspiPay ---
        context.setStrategy(new KaspiPay());
        context.payOrder(order.getPrice());

        // Switch to PayPal (simulate USD conversion) ---
        context.setStrategy(new PayPal());
        context.payOrder(order.getPrice() / 470); // approximate USD conversion

        // Switch to Credit Card ---
        context.setStrategy(new CreditCard());
        context.payOrder(order.getPrice());
    }
}
