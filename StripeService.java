public class StripeService {

    public void makeTransaction(double amount) {

        System.out.println(
                "Paiement via Stripe : "
                        + amount + " DH"
        );
    }
}