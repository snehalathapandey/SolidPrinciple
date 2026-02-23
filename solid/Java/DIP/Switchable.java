package Java.DIP;

public interface Switchable {
    void turnOn();

}
class LightI implements Switchable {
    public void turnOn() {}
}

class SwitchI {
    private Switchable device;

    SwitchI(Switchable device) {
        this.device = device;
    }
}
