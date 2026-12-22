abstract class Device {

    final int deviceId;

    Device(int deviceId) {
        this.deviceId = deviceId;
    }

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device " + deviceId + " is switched OFF");
    }
}

class Light extends Device {

    Light(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Light is turned ON");
    }
}

class Fan extends Device {

    Fan(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Fan is rotating");
    }
}

class AirConditioner extends Device {

    AirConditioner(int id) {
        super(id);
    }

    @Override
    void switchOn() {
        System.out.println("Air Conditioner cooling started");
    }
}

public class SmartHomeAutomation {

    public static void main(String[] args) {

        Light light = new Light(101);

        Fan fan = new Fan(102);

        AirConditioner ac = new AirConditioner(103);

        System.out.println("Light Operations");
        light.switchOn();
        light.switchOff();

        System.out.println();

        System.out.println("Fan Operations");
        fan.switchOn();
        fan.switchOff();

        System.out.println();

        System.out.println("Air Conditioner Operations");
        ac.switchOn();
        ac.switchOff();
    }
}