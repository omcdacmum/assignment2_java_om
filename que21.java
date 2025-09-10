abstract class vehicle {
    abstract void start();
}

class car extends vehicle {
    void start() {
        System.out.println("this is car class");
    }

}

class bike extends vehicle {
    void start() {
        System.out.println("this is bike class");
    }

}

public class que21 {
    public static void main(String[] args) {

        vehicle v1 = new car();
        v1.start();
        vehicle v2 = new bike();
        v2.start();
    }

}
