package paymentSystem.model;

import java.util.HashMap;
import java.util.Map;

public class PaymentRequest {
    private final double amount;
    private final String currency;
    private final String paymentMethodType;
    private final Map<String, String> extraData;

    public PaymentRequest(double amount, String currency, String paymentMethodType) {
        this.amount = amount;
        this.currency = currency;
        this.paymentMethodType = paymentMethodType;
        this.extraData = new HashMap<>();
    }

    public PaymentRequest addExtraData(String key, String value) {
        this.extraData.put(key, value);
        return this;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getPaymentMethodType() {
        return paymentMethodType;
    }

    public String getExtraData(String key) {
        return extraData.get(key);
    }
}
