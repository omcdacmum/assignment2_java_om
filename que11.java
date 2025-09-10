class mathoperations{
    int add(int a,int b)
    {
        return a+b;
    }
    int add(int a,int b,int c)
    {
        return a+b+c;
    }
    double add(double b,double d)
    {
        return b+d;
    }
}

public class que11 {

    public static void main(String[] args) {
        
    mathoperations mc =new mathoperations();
    System.out.println(mc.add(2,3));
    System.out.println(mc.add(1000, 20000));
    System.out.println(mc.add(10,20,30));
        


    }
    
}
