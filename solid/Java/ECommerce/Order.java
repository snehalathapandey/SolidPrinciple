package Java.ECommerce;

// SRP: Order only holds data
class Order {
    private double amount;

    public Order(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}