package strategy;

public class KaspiPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Kaspi Payment is about " + amount + "tg.");
    }
}
