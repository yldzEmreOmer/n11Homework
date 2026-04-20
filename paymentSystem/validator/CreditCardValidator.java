package paymentSystem.validator;

import paymentSystem.model.PaymentRequest;

public class CreditCardValidator implements PaymentValidator {

    @Override
    public boolean validate(PaymentRequest request) {
        // Miktar kontrolü
        if (request.getAmount() <= 0) {
            System.out.println("Doğrulama başarısız: Tutar sıfır veya negatif olamaz.");
            return false;
        }

        // Kart numarası kontrolü
        String cardNumber = request.getExtraData("cardNumber");
        if (cardNumber == null || cardNumber.replaceAll("[-\\s]", "").length() != 16) {
            System.out.println("Doğrulama başarısız: Kart numarası 16 haneli olmalı.");
            return false;
        }

        // CVV kontrolü
        String cvv = request.getExtraData("cvv");
        if (cvv == null || cvv.length() != 3) {
            System.out.println("Doğrulama başarısız: CVV 3 haneli olmalı.");
            return false;
        }

        // Son kullanma tarihi kontrolü
        String expiry = request.getExtraData("expiryDate");
        if (expiry == null || !expiry.matches("\\d{2}/\\d{2}")) {
            System.out.println("Doğrulama başarısız: Son kullanma tarihi MM/YY formatında olmalı.");
            return false;
        }

        return true;
    }
}
