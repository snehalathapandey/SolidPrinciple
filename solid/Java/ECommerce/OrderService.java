package Java.ECommerce;

// DIP: depends on abstraction
class OrderService {
    private PaymentMethod paymentMethod;
    private EmailService emailService;

    public OrderService(PaymentMethod paymentMethod, EmailService emailService) {
        this.paymentMethod = paymentMethod;
        this.emailService = emailService;
    }

    public void checkout(Order order) {
        paymentMethod.pay(order.getAmount());
        emailService.sendConfirmation();
    }
}