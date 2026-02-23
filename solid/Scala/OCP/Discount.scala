package Scala.OCP

trait Discount {
  def calculate(): Double
}

class RegularDiscount extends Discount {
  def calculate(): Double = 10
}

class VipDiscount extends Discount {
  def calculate(): Double = 20
}

