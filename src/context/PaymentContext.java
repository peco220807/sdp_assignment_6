package context;
import strategy.PaymentStrategy;
public class PaymentContext {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void executePayment(double amount) {
        if (paymentStrategy == null) {
            System.out.println("Error: No payment method selected!");
        } else {
            paymentStrategy.pay(amount);
        }
    }
}