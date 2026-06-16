public class StrategyPatternTest {

    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();

        // Using Credit Card
        context.setPaymentStrategy(new CreditCardPayment("1234-5678-9876"));
        context.payAmount(1000);

        System.out.println();

        // Switching to PayPal
        context.setPaymentStrategy(new PayPalPayment("user@gmail.com"));
        context.payAmount(2000);
    }
}