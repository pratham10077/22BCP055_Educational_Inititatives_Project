package behavioral.strategy;

public class StrategyDemo {
    public static void main(String[] args) {
        PaymentStrategy payment1 = new CreditCardPayment("9328640441");
        PaymentStrategy payment2 = new PayPalPayment("pratham10ad@gmail.com");

        System.out.println("---- Payment 1 ----");
        payment1.pay(250);

        System.out.println("---- Payment 2 ----");
        payment2.pay(400);
    }
}
