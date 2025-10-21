package payment;

/**
 * Concrete Strategy — KaspiPay.
 *
 * Represents a payment strategy for local Kaspi payments.
 * Implements the `PaymentStrategy` interface.
 */
public class KaspiPay implements PaymentStrategy {

    @Override
    public void pay(int amount) {
        System.out.println("Payment via KaspiPay: " + amount + "₸ successfully charged.");
    }
}
