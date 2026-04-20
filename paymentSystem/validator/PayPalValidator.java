package paymentSystem.validator;

import paymentSystem.model.PaymentRequest;

public class PayPalValidator implements PaymentValidator {

    private static final String EMAIL_REGEX = "^[\\w.-]+@[\\w.-]+\\.\\w+$";

    @Override
    public boolean validate(PaymentRequest request) {
        if (request.getAmount() <= 0) {
            System.out.println("Doğrulama başarısız: Tutar sıfır veya negatif olamaz.");
            return false;
        }

        String email = request.getExtraData("email");
        if (email == null || !email.matches(EMAIL_REGEX)) {
            System.out.println("Doğrulama başarısız: Geçerli bir PayPal e-postası giriniz.");
            return false;
        }

        String password = request.getExtraData("password");
        if (password == null || password.length() < 6) {
            System.out.println("Doğrulama başarısız: Şifre en az 6 karakter olmalı.");
            return false;
        }

        return true;
    }

}
