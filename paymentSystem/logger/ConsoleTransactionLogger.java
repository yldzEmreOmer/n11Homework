package paymentSystem.logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import paymentSystem.model.PaymentRequest;
import paymentSystem.model.PaymentResult;

public class ConsoleTransactionLogger implements TransactionLogger {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void log(PaymentRequest request, PaymentResult result) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String status = result.isSuccess() ? "BAŞARILI" : "BAŞARISIZ";

        System.out.println("──────────────── LOG ────────────────");
        System.out.println("Zaman       : " + timestamp);
        System.out.println("Tutar       : " + request.getAmount() + " " + request.getCurrency());
        System.out.println("Yöntem      : " + request.getPaymentMethodType());
        System.out.println("Durum       : " + status);
        System.out.println("Mesaj       : " + result.getMessage());
        if (result.getTransactionId() != null) {
            System.out.println("İşlem ID    : " + result.getTransactionId());
        }
        System.out.println("─────────────────────────────────────");
    }

}
