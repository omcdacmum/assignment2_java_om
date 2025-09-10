class phone{
    void call()
    {
        System.out.println("i am calling");
    }
}
class smartphone extends phone{
    void call()
    {
        System.out.println("i am calling by smartphone");
    }
}
class landline extends phone{
    void call()
    {
        System.out.println("i am calling by landline");
    }
}

public class que19 {
    public static void main(String[] args) {
        phone ph = new smartphone();
        ph.call();
        phone ph1 = new landline();
        ph1.call();

    }
}
