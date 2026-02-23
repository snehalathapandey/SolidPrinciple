class Discount:
    def calculate(self):
        pass


class RegularDiscount(Discount):
    def calculate(self):
        return 10


class VipDiscount(Discount):
    def calculate(self):
        return 20
