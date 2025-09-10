class bank{
    void getintrestrate()
    {
        System.out.println("intrest rate of all bank is 12%");
    }
}
class sbi extends bank{
    void getintrestrate()
    {
        System.out.println("intrest rate of all bank is 8%");
    }
}
class hdfc extends bank{
    void getintrestrate()
    {
        System.out.println("intrest rate of all bank is 10%");
    }
}
class icici extends bank {
    void getintrestrate()
    {
        System.out.println("intrest rate of all bank is 9%");
    }
}

public class que18 {
    public static void main(String[] args) {

        bank bc=new hdfc();
        bank bc1=new icici();
        bank bc2=new sbi();

        bc.getintrestrate();
        bc1.getintrestrate();
        bc2.getintrestrate();
        

        
    }

}
