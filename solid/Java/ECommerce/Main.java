package Java.ECommerce;

// Main
public class Main {
    public static void main(String[] args) {
        Order order = new Order(100);

        PaymentMethod payment = new CreditCardPayment();
        EmailService emailService = new EmailService();

        OrderService service = new OrderService(payment, emailService);
        service.checkout(order);
    }
}