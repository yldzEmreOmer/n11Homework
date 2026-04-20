package paymentSystem.model;

public class PaymentResult {
    private final boolean success;
    private final String message;
    private final String transactionId;

    public PaymentResult(boolean success, String message, String transactionId) {
        this.success = success;
        this.message = message;
        this.transactionId = transactionId;
    }

    public static PaymentResult success(String transactionId, String message) {
        return new PaymentResult(true, message, transactionId);
    }

    public static PaymentResult failure(String message) {
        return new PaymentResult(false, message, null);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getTransactionId() {
        return transactionId;
    }

    @Override
    public String toString() {
        return String.format("PaymentResult{success=%s, message='%s', transactionId='%s'}",
                success, message, transactionId);
    }
}
