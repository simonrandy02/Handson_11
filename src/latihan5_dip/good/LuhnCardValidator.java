package latihan5_dip.good;

public class LuhnCardValidator implements CardValidator {

    @Override
    public boolean validate(String cardNumber) {
        System.out.println("[LuhnCardValidator] Validating card using Luhn algorithm: " + cardNumber);

        String cleanNumber = cardNumber.replace("-", "");
        int sum = 0;
        boolean alternate = false;

        for (int i = cleanNumber.length() - 1; i >= 0; i--) {
            int n = Integer.parseInt(cleanNumber.substring(i, i + 1));
            if (alternate) {
                n *= 2;
                if (n > 9) n -= 9;
            }
            sum += n;
            alternate = !alternate;
        }

        boolean valid = (sum % 10 == 0);

        if (valid)
            System.out.println("[LuhnCardValidator] Card is valid ✓");
        else
            System.out.println("[LuhnCardValidator] Card is INVALID ✗");

        return valid;
    }
}
