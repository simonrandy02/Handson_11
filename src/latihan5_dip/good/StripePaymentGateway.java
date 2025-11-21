package latihan5_dip.good;

import java.util.UUID;

public class StripePaymentGateway implements PaymentGateway {

    @Override
    public String charge(String cardNumber, double amount) {
        System.out.println("[StripePaymentGateway] Processing payment via Stripe");
        System.out.println("[StripePaymentGateway] Charging " + amount + " to card: " + cardNumber);

        String txnId = "STRIPE-TXN-" + UUID.randomUUID().toString().substring(0, 8);

        System.out.println("[StripePaymentGateway] Payment successful - Transaction ID: " + txnId);
        return txnId;
    }
}
