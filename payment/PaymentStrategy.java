package payment;

/**
 * Strategy Interface.
 *
 * Defines a common contract for all payment methods.
 * Each payment strategy must implement the `pay()` method.
 * This allows runtime substitution and flexible system extension.
 */
public interface PaymentStrategy {
    void pay(int amount);
}
