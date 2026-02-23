package Scala.DIP

trait Switchable {
  def turnOn(): Unit
}

class Light extends Switchable {
  def turnOn(): Unit = {}
}

class Switch(device: Switchable)


