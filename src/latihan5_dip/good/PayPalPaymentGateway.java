package latihan5_dip.good;

import java.util.UUID;

public class PayPalPaymentGateway implements PaymentGateway {

    @Override
    public String charge(String cardNumber, double amount) {
        System.out.println("[PayPalPaymentGateway] Processing payment via PayPal");
        System.out.println("[PayPalPaymentGateway] Charging " + amount + " to card: " + cardNumber);

        String txnId = "PAYPAL-TXN-" + UUID.randomUUID().toString().substring(0, 8);

        System.out.println("[PayPalPaymentGateway] Payment successful - Transaction ID: " + txnId);
        return txnId;
    }
}
