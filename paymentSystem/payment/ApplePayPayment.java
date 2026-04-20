package paymentSystem.payment;

import java.util.UUID;

import paymentSystem.logger.TransactionLogger;
import paymentSystem.model.PaymentRequest;
import paymentSystem.model.PaymentResult;
import paymentSystem.validator.PaymentValidator;

public class ApplePayPayment implements PaymentMethod {

    private final PaymentValidator validator;
    private final TransactionLogger logger;

    public ApplePayPayment(PaymentValidator validator, TransactionLogger logger) {
        this.validator = validator;
        this.logger = logger;
    }

    @Override
    public PaymentResult pay(PaymentRequest request) {
        if (!validator.validate(request)) {
            PaymentResult result = PaymentResult.failure(
                    "Apple Pay token bilgisi geçersiz!");
            logger.log(request, result);
            return result;
        }

        String deviceToken = request.getExtraData("deviceToken");

        System.out.println("Apple Pay ile ödeme yapılıyor...");
        System.out.println("   Cihaz Token: " + maskToken(deviceToken));
        System.out.println("   Tutar: " + request.getAmount() + " " + request.getCurrency());
        System.out.println("   Touch ID / Face ID doğrulaması bekleniyor...");

        String transactionId = "AP-" + UUID.randomUUID().toString().substring(0, 8);
        PaymentResult result = PaymentResult.success(
                transactionId,
                "Apple Pay ödemesi başarıyla tamamlandı.");

        logger.log(request, result);
        return result;
    }

    @Override
    public String getPaymentMethodType() {
        return "APPLE_PAY";
    }

    private String maskToken(String token) {
        if (token == null || token.length() < 6) {
            return "******";
        }
        return token.substring(0, 3) + "****" + token.substring(token.length() - 3);
    }
}
