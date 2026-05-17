public class MobilePaymentAdapter implements Payment {

    private MobilePaymentService mobileService;

    public MobilePaymentAdapter(
            MobilePaymentService mobileService
    ) {
        this.mobileService = mobileService;
    }

    @Override
    public void processPayment(double amount) {

        mobileService.pay(amount);
    }
}