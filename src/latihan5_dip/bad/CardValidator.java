package latihan5_dip.bad;

public class CardValidator {

    public boolean validate(String cardNumber) {
        System.out.println("[CardValidator] Validating card: " + cardNumber);

        // Dummy validation
        boolean isValid = cardNumber.startsWith("4");

        System.out.println(isValid ?
                "[CardValidator] Card is valid" :
                "[CardValidator] Card is INVALID");

        return isValid;
    }
}
