from abc import ABC, abstractmethod


# Abstraction
class PaymentMethod(ABC):
    @abstractmethod
    def pay(self, amount):
        pass


# Concrete implementations
class CreditCardPayment(PaymentMethod):
    def pay(self, amount):
        print(f"Paid ${amount} using Credit Card")


class PayPalPayment(PaymentMethod):
    def pay(self, amount):
        print(f"Paid ${amount} using PayPal")


# SRP: Order holds data
class Order:
    def __init__(self, amount):
        self.amount = amount


# SRP: Email service
class EmailService:
    def send_confirmation(self):
        print("Email confirmation sent.")


# DIP: depends on abstraction
class OrderService:
    def __init__(self, payment_method: PaymentMethod, email_service: EmailService):
        self.payment_method = payment_method
        self.email_service = email_service

    def checkout(self, order: Order):
        self.payment_method.pay(order.amount)
        self.email_service.send_confirmation()


# Usage
order = Order(100)
payment = CreditCardPayment()
email_service = EmailService()

service = OrderService(payment, email_service)
service.checkout(order)
