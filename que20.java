
class browser{
    void openwebsite()
    {
        System.out.println("i am browsing");
    }
}
class crome extends browser{
    void openwebsite()
    {
        System.out.println("i am browsing with crome");
    }
}
class firefox extends browser{
    void openwebsite()
    {
        System.out.println("i am browsing with firefox");
    }
}

public class que20 {
    public static void main(String[] args) {
        browser bw = new firefox();
        bw.openwebsite();
        browser bw1 = new crome();
        bw1.openwebsite();

    }
}
