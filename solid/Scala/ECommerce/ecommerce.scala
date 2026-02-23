package Scala.ECommerce

// Abstraction
trait PaymentMethod {
  def pay(amount: Double): Unit
}

// Concrete implementations
class CreditCardPayment extends PaymentMethod {
  def pay(amount: Double): Unit =
    println(s"Paid $$${amount} using Credit Card")
}

class PayPalPayment extends PaymentMethod {
  def pay(amount: Double): Unit =
    println(s"Paid $$${amount} using PayPal")
}

// SRP: Order
case class Order(amount: Double)

// SRP: Email service
class EmailService {
  def sendConfirmation(): Unit =
    println("Email confirmation sent.")
}

// DIP
class OrderService(paymentMethod: PaymentMethod, emailService: EmailService) {
  def checkout(order: Order): Unit = {
    paymentMethod.pay(order.amount)
    emailService.sendConfirmation()
  }
}

// Usage
object Main extends App {
  val order = Order(100)
  val payment = new CreditCardPayment()
  val emailService = new EmailService()

  val service = new OrderService(payment, emailService)
  service.checkout(order)
}
