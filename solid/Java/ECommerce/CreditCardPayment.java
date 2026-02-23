package Java.ECommerce;

// Concrete implementations
class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using Credit Card");
    }
}
