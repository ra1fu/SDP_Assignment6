package payment;

/**
 * Concrete Strategy — Credit Card.
 *
 * Represents a payment through a bank credit card.
 * Each strategy encapsulates its own payment logic.
 */
public class CreditCard implements PaymentStrategy {

    @Override
    public void pay(int amount) {
        System.out.println("Payment by Credit Card: " + amount + "₸ deducted from account.");
    }
}
