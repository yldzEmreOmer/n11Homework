package paymentSystem.validator;

import paymentSystem.model.PaymentRequest;

public class ApplePayValidator implements PaymentValidator {

    @Override
    public boolean validate(PaymentRequest request) {
        if (request.getAmount() <= 0) {
            System.out.println("Doğrulama başarısız: Tutar sıfır veya negatif olamaz.");
            return false;
        }

        String deviceToken = request.getExtraData("deviceToken");
        if (deviceToken == null || deviceToken.length() < 10) {
            System.out.println("Doğrulama başarısız: Geçersiz cihaz token'ı.");
            return false;
        }

        return true;
    }

}
