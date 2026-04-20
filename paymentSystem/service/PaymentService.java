package paymentSystem.service;

import java.util.HashMap;
import java.util.Map;

import paymentSystem.model.PaymentRequest;
import paymentSystem.model.PaymentResult;
import paymentSystem.payment.PaymentMethod;

public class PaymentService {
    private final Map<String, PaymentMethod> paymentMethods;

    public PaymentService() {
        this.paymentMethods = new HashMap<>();
    }

    public void registerPaymentMethod(PaymentMethod method) {
        paymentMethods.put(method.getPaymentMethodType(), method);
        System.out.println("Ödeme yöntemi kaydedildi: " + method.getPaymentMethodType());
    }

    public PaymentResult processPayment(PaymentRequest request) {
        System.out.println("\n════════════════════════════════════════");
        System.out.println("Yeni ödeme talebi alındı");
        System.out.println("════════════════════════════════════════");

        PaymentMethod method = paymentMethods.get(request.getPaymentMethodType());

        if (method == null) {
            String errorMsg = "Desteklenmeyen ödeme yöntemi: " + request.getPaymentMethodType();
            System.out.println(errorMsg);
            return PaymentResult.failure(errorMsg);
        }

        return method.pay(request);
    }
}
