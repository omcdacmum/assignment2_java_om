interface Appliance {
    void turnOn();
    void turnOff();
}

class Fan implements Appliance {
    public void turnOn() {
        System.out.println("Fan is turned ON");
    }

    public void turnOff() {
        System.out.println("Fan is turned OFF");
    }
}

class Light implements Appliance {
    public void turnOn() {
        System.out.println("Light is turned ON");
    }

    public void turnOff() {
        System.out.println("Light is turned OFF");
    }
}

public class que25 {
    public static void main(String[] args) {
        Appliance fan = new Fan();
        Appliance light = new Light();

        fan.turnOn();
        fan.turnOff();

        light.turnOn();
        light.turnOff();
    }
}
