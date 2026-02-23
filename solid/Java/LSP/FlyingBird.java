package Java.LSP;

class BirdResolved {}

interface FlyingBird {
    void fly();
}

class Sparrow extends BirdResolved implements FlyingBird {
    public void fly() {}
}

class PenguinCantFly extends BirdResolved {}
