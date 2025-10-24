package strategy;

public class ApplePayPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("ApplePay Payment is about " + amount + "tg.");
    }
}
