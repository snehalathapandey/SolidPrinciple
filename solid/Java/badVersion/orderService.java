package Java.badVersion;

class orderService {

    public void checkout(String paymentType, double amount) {

        // 1. Process Payment
        if (paymentType.equals("credit")) {
            System.out.println("Processing credit card payment...");
        } else if (paymentType.equals("paypal")) {
            System.out.println("Processing PayPal payment...");
        }

        // 2. Generate invoice
        System.out.println("Generating invoice...");

        // 3. Save to database
        System.out.println("Saving order to database...");

        // 4. Send email
        System.out.println("Sending email confirmation...");
    }
}
