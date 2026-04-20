package paymentSystem.logger;

import paymentSystem.model.PaymentRequest;
import paymentSystem.model.PaymentResult;

public interface TransactionLogger {
    void log(PaymentRequest request, PaymentResult result);
}
