package paymentSystem.payment;

import java.util.UUID;

import paymentSystem.logger.TransactionLogger;
import paymentSystem.model.PaymentRequest;
import paymentSystem.model.PaymentResult;
import paymentSystem.validator.PaymentValidator;

public class PayPalPayment implements PaymentMethod {

    private final PaymentValidator validator;
    private final TransactionLogger logger;

    public PayPalPayment(PaymentValidator validator, TransactionLogger logger) {
        this.validator = validator;
        this.logger = logger;
    }

    @Override
    public PaymentResult pay(PaymentRequest request) {

        if (!validator.validate(request)) {
            PaymentResult result = PaymentResult.failure(
                    "PayPal hesap bilgileri geçersiz!");
            logger.log(request, result);
            return result;
        }

        String email = request.getExtraData("email");

        System.out.println("PayPal ile ödeme yapılıyor...");
        System.out.println("   Hesap: " + email);
        System.out.println("   Tutar: " + request.getAmount() + " " + request.getCurrency());
        System.out.println("   PayPal sunucusuna yönlendiriliyor...");

        String transactionId = "PP-" + UUID.randomUUID().toString().substring(0, 8);
        PaymentResult result = PaymentResult.success(
                transactionId,
                "PayPal ödemesi başarıyla tamamlandı.");

        logger.log(request, result);
        return result;
    }

    @Override
    public String getPaymentMethodType() {
        return "PAYPAL";
    }

}
