public class PayPalAdapter implements Payment {

    private PayPalService paypalService;

    public PayPalAdapter(PayPalService paypalService) {
        this.paypalService = paypalService;
    }

    @Override
    public void processPayment(double amount) {

        paypalService.sendPayment(amount);
    }
}