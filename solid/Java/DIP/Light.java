package Java.DIP;

class Light {
    void turnOn() {}
}

class Switch {
    Light light = new Light();
}

