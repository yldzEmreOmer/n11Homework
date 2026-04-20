package paymentSystem.payment;

import java.util.UUID;

import paymentSystem.logger.TransactionLogger;
import paymentSystem.model.PaymentRequest;
import paymentSystem.model.PaymentResult;
import paymentSystem.validator.PaymentValidator;

public class CreditCardPayment implements PaymentMethod {

    private final PaymentValidator validator;
    private final TransactionLogger logger;

    public CreditCardPayment(PaymentValidator validator, TransactionLogger logger) {
        this.validator = validator;
        this.logger = logger;
    }

    @Override
    public PaymentResult pay(PaymentRequest request) {

        if (!validator.validate(request)) {
            PaymentResult result = PaymentResult.failure(
                    "Kredi kartı bilgileri geçersiz!");
            logger.log(request, result);
            return result;
        }

        String cardNumber = request.getExtraData("cardNumber");
        String maskedCard = maskCardNumber(cardNumber);

        System.out.println("Kredi Kartı ile ödeme yapılıyor...");
        System.out.println("   Kart: " + maskedCard);
        System.out.println("   Tutar: " + request.getAmount() + " " + request.getCurrency());

        String transactionId = "CC-" + UUID.randomUUID().toString().substring(0, 8);
        PaymentResult result = PaymentResult.success(
                transactionId,
                "Kredi kartı ödemesi başarıyla tamamlandı.");

        logger.log(request, result);
        return result;
    }

    @Override
    public String getPaymentMethodType() {
        return "CREDIT_CARD";
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber == null || cardNumber.length() < 4) {
            return "****";
        }
        String lastFour = cardNumber.substring(cardNumber.length() - 4);
        return "**** **** **** " + lastFour;
    }

}
