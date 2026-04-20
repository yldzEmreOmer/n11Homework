package paymentSystem.validator;

import paymentSystem.model.PaymentRequest;

public interface PaymentValidator {
    boolean validate(PaymentRequest request);
}
