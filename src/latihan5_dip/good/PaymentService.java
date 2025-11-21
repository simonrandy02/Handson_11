package latihan5_dip.good;

public class PaymentService {

    private final CardValidator cardValidator;
    private final FraudDetector fraudDetector;
    private final PaymentGateway paymentGateway;
    private final TransactionLogger transactionLogger;
    private final NotificationSender notificationSender;

    // Dependency Injection melalui constructor
    public PaymentService(
            CardValidator cardValidator,
            FraudDetector fraudDetector,
            PaymentGateway paymentGateway,
            TransactionLogger transactionLogger,
            NotificationSender notificationSender
    ) {
        this.cardValidator = cardValidator;
        this.fraudDetector = fraudDetector;
        this.paymentGateway = paymentGateway;
        this.transactionLogger = transactionLogger;
        this.notificationSender = notificationSender;
    }

    public void processPayment(String cardNumber, double amount, String recipient) {

        if (!cardValidator.validate(cardNumber)) {
            System.out.println("[PaymentService] Payment failed: Invalid card");
            return;
        }

        if (fraudDetector.checkFraud(cardNumber, amount)) {
            System.out.println("[PaymentService] Payment failed: Fraud detected");
            return;
        }

        String transactionId = paymentGateway.charge(cardNumber, amount);

        transactionLogger.log(transactionId, amount, "SUCCESS");

        notificationSender.sendNotification(
            recipient,
            "Payment Successful - Amount: Rp " + amount
        );
    }
}
