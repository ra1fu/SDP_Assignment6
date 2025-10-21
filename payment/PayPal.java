package payment;

/**
 * Concrete Strategy — PayPal.
 *
 * Represents an international payment method via PayPal.
 * Demonstrates flexibility of adding new strategies easily.
 */
public class PayPal implements PaymentStrategy {

    @Override
    public void pay(int amount) {
        System.out.println("Payment via PayPal: $" + amount + " successfully processed.");
    }
}
