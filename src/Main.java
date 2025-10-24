import context.PaymentContext;
import strategy.*;
public class Main {
    public static void main(String[] args) {
        PaymentContext context = new PaymentContext();

        context.setPaymentStrategy(new KaspiPayment());
        context.executePayment(12000);

        context.setPaymentStrategy(new HalykPayment());
        context.executePayment(8500);

        context.setPaymentStrategy(new ApplePayPayment());
        context.executePayment(20000);
    }
}