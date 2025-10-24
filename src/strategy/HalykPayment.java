package strategy;

public class HalykPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Halyk Payment is about " + amount + "tg.");
    }
}
