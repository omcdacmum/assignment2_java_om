class animal{
    public void makesound()
    {
        System.out.println("animal sounds");
    }
}

class dog extends animal {
    public void makesound()
    {
        System.out.println("bark");
    }
}



public class que1 {
    public static void main(String[] args) {

        animal an = new dog();
        an.makesound();

    }
    
}
