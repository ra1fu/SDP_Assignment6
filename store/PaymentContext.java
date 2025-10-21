package store;

import payment.PaymentStrategy;

/**
 * Context class — holds a reference to a PaymentStrategy.
 *
 * The context delegates the payment operation to the selected strategy.
 * It doesn't know which specific strategy is used — ensuring loose coupling.
 */
public class PaymentContext {
    // The current strategy used to process payments
    private PaymentStrategy strategy;

    /**
     * Sets or changes the current payment strategy at runtime.
     * @param strategy chosen payment method (KaspiPay, PayPal, etc.)
     */
    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Executes the payment process through the current strategy.
     * Verifies if the strategy has been set before attempting payment.
     */
    public void payOrder(int amount) {
        if (strategy == null) {
            System.out.println("Payment strategy not selected!");
            return;
        }
        strategy.pay(amount);
    }
}
