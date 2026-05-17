public class Main {

    public static void main(String[] args) {

        // ===== PayPal =====

        Payment paypal =
                new PayPalAdapter(
                        new PayPalService()
                );

        paypal.processPayment(1500);

        // ===== Stripe =====

        Payment stripe =
                new StripeAdapter(
                        new StripeService()
                );

        stripe.processPayment(2000);

        // ===== Mobile Payment =====

        Payment mobile =
                new MobilePaymentAdapter(
                        new MobilePaymentService()
                );

        mobile.processPayment(700);
    }
}