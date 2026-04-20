package paymentSystem;

import paymentSystem.logger.ConsoleTransactionLogger;
import paymentSystem.logger.TransactionLogger;
import paymentSystem.model.PaymentRequest;
import paymentSystem.model.PaymentResult;
import paymentSystem.payment.ApplePayPayment;
import paymentSystem.payment.CreditCardPayment;
import paymentSystem.payment.PayPalPayment;
import paymentSystem.service.PaymentService;
import paymentSystem.validator.ApplePayValidator;
import paymentSystem.validator.CreditCardValidator;
import paymentSystem.validator.PayPalValidator;

public class Main {
    public static void main(String[] args) {

        TransactionLogger logger = new ConsoleTransactionLogger();

        CreditCardPayment creditCard = new CreditCardPayment(
                new CreditCardValidator(), logger);

        PayPalPayment paypal = new PayPalPayment(
                new PayPalValidator(), logger);

        ApplePayPayment applePay = new ApplePayPayment(
                new ApplePayValidator(), logger);

        PaymentService processor = new PaymentService();
        System.out.println("📋 Ödeme yöntemleri sisteme kaydediliyor...\n");
        processor.registerPaymentMethod(creditCard);
        processor.registerPaymentMethod(paypal);
        processor.registerPaymentMethod(applePay);

        testCreditCardPayment(processor);
        testPayPalPayment(processor);
        testApplePayPayment(processor);
        testInvalidPayment(processor);
        testUnsupportedMethod(processor);

    }

    private static void testCreditCardPayment(PaymentService processor) {
        PaymentRequest request = new PaymentRequest(250.50, "TRY", "CREDIT_CARD")
                .addExtraData("cardNumber", "1234567812345678")
                .addExtraData("cvv", "123")
                .addExtraData("expiryDate", "12/27")
                .addExtraData("cardHolder", "Ahmet Yılmaz");

        PaymentResult result = processor.processPayment(request);
        System.out.println("Dönen sonuç: " + result);
    }

    private static void testPayPalPayment(PaymentService processor) {
        PaymentRequest request = new PaymentRequest(99.99, "USD", "PAYPAL")
                .addExtraData("email", "kullanici@example.com")
                .addExtraData("password", "gizliSifre123");

        PaymentResult result = processor.processPayment(request);
        System.out.println("Dönen sonuç: " + result);
    }

    private static void testApplePayPayment(PaymentService processor) {
        PaymentRequest request = new PaymentRequest(149.00, "EUR", "APPLE_PAY")
                .addExtraData("deviceToken", "AP-TOKEN-XYZ-123456789");

        PaymentResult result = processor.processPayment(request);
        System.out.println("Dönen sonuç: " + result);
    }

    private static void testInvalidPayment(PaymentService processor) {
        // Geçersiz kart numarası ile test
        PaymentRequest request = new PaymentRequest(100.00, "TRY", "CREDIT_CARD")
                .addExtraData("cardNumber", "123") // Geçersiz!
                .addExtraData("cvv", "123")
                .addExtraData("expiryDate", "12/27");

        PaymentResult result = processor.processPayment(request);
        System.out.println("📤 Dönen sonuç: " + result);
    }

    private static void testUnsupportedMethod(PaymentService processor) {
        // Sistemde olmayan bir ödeme yöntemi
        PaymentRequest request = new PaymentRequest(50.00, "TRY", "BITCOIN");
        PaymentResult result = processor.processPayment(request);
        System.out.println("Dönen sonuç: " + result);
    }
}
