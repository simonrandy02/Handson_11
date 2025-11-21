package latihan5_dip.bad;

public class FraudDetector {

    public boolean checkFraud(String cardNumber, double amount) {
        System.out.println("[FraudDetector] Checking fraud for amount: " + amount);

        // Dummy rule: fraud if amount > 2,000,000
        boolean isFraud = amount > 2_000_000;

        System.out.println(isFraud ?
                "[FraudDetector] FRAUD detected!" :
                "[FraudDetector] No fraud detected");

        return !isFraud; // return true if safe
    }
}
