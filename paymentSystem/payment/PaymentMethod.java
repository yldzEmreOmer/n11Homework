package paymentSystem.payment;

import paymentSystem.model.PaymentRequest;
import paymentSystem.model.PaymentResult;

public interface PaymentMethod {
    PaymentResult pay(PaymentRequest request);

    String getPaymentMethodType();
}
