package Java.refactored;


/*
STEP 1 — Fix SRP (Separate Responsibilities)
* */
class PaymentService {
    public void pay(String paymentType, double amount) {
        if (paymentType.equals("credit")) {
            System.out.println("Processing credit card payment...");
        } else if (paymentType.equals("paypal")) {
            System.out.println("Processing PayPal payment...");
        }
    }
}

class InvoiceService {
    public void generate() {
        System.out.println("Generating invoice...");
    }
}

class EmailService {
    public void send() {
        System.out.println("Sending email confirmation...");
    }
}

class OrderRepository {
    public void save() {
        System.out.println("Saving order to database...");
    }
}
class OrderService {

    private PaymentService paymentService = new PaymentService();
    private InvoiceService invoiceService = new InvoiceService();
    private EmailService emailService = new EmailService();
    private OrderRepository repository = new OrderRepository();

    public void checkout(String paymentType, double amount) {
        paymentService.pay(paymentType, amount);
        invoiceService.generate();
        repository.save();
        emailService.send();
    }
}
/*
Fix OCP (Remove if-else using Polymorphism)
* */
interface PaymentMethod {
    void pay(double amount);
}
class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Processing credit card payment...");
    }
}

class PayPalPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Processing PayPal payment...");
    }
}
   /* Fix DIP (Depend on Abstraction)
   **/
class OrderService1 {

    private PaymentMethod paymentMethod;
    private InvoiceService invoiceService;
    private EmailService emailService;
    private OrderRepository repository;

    public OrderService1(
            PaymentMethod paymentMethod,
            InvoiceService invoiceService,
            EmailService emailService,
            OrderRepository repository
    ) {
        this.paymentMethod = paymentMethod;
        this.invoiceService = invoiceService;
        this.emailService = emailService;
        this.repository = repository;
    }

    public void checkout(double amount) {
        paymentMethod.pay(amount);
        invoiceService.generate();
        repository.save();
        emailService.send();
    }
}
class CryptoPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Processing crypto payment...");
    }
}
/*
LSP (Ensure Substitutability)
* */
/* All payment classes:

PaymentMethod method = new CreditCardPayment();


can be replaced by:

PaymentMethod method = new PayPalPayment();

 */
/*
* ISP (Segregate Interfaces)*/
interface PaymentMethod1 {
    void pay(double amount);
}

interface Refundable {
    void refund(double amount);
}
class CreditCardPayment1 implements PaymentMethod, Refundable {
    public void pay(double amount) {}
    public void refund(double amount) {}
}

class CryptoPayment1 implements PaymentMethod {
    public void pay(double amount) {}
}
/*
OrderService
   ↓ depends on
PaymentMethod (interface)
   ↑ implemented by
CreditCardPayment
PayPalPayment
CryptoPayment

* */