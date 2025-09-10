class animal {

    public void speak() {
        System.out.println("sounds of animal");
    }
}

class cat extends animal {
    public void speak() {
        System.out.println("cat sound is meowww");
    }
}

class Dog extends animal {
    public void speak() {
        System.out.println("dog sound is bhoww");
    }
}

public class que16 {
    public static void main(String[] args) {

        animal an = new cat();
        an.speak();
        animal ml = new Dog();
        ml.speak();

    }
}

