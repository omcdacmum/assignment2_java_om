class vehicle {
    public void run() {
        System.out.println("vehicle can run");
    }
}

class Bike extends vehicle {
    public void run() {
        System.out.println("Bike can run ");
    }
}

class Car extends vehicle{
    public void run() {
        System.out.println("car can run");
    }
}

public class que17 {
    public static void main(String[] args) {
        vehicle vc = new Bike();
        vc.run();
        vehicle bi = new Car();
        bi.run();
    }

}
