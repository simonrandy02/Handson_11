package latihan5_dip.bad;

public class PaymentService {

    private CardValidator validator;
    private FraudDetector fraudDetector;
    private PaymentGateway paymentGateway;
    private TransactionLogger logger;
    private NotificationSender notificationSender;

    public PaymentService() {
        // TIGHT COUPLING ❌
        this.validator = new CardValidator();
        this.fraudDetector = new FraudDetector();
        this.paymentGateway = new PaymentGateway();
        this.logger = new TransactionLogger();
        this.notificationSender = new NotificationSender();
    }

    public void processPayment(String cardNumber, double amount, String email) {

        // Validate card
        if (!validator.validate(cardNumber)) {
            System.out.println("❌ Payment Failed: Invalid card");
            return;
        }

        // Fraud check
        if (!fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("❌ Payment Failed: Fraud detected");
            return;
        }

        // Charge
        String transactionId = paymentGateway.charge(cardNumber, amount);

        // Log
        logger.log(transactionId, amount, "SUCCESS");

        // Notify user
        notificationSender.sendNotification(email, "Payment Successful");
    }
}
