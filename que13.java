class calculator{

    void multiply(int a)
    {
        System.out.println(a);
    }
    void multiply(double a)
    {
        System.out.println(a);
    }
    void multiply(int a,double b)
    {
        System.out.println(a  +" "+ b);
    }

}





public class que13 {
    public static void main(String[] args) {
        calculator c= new calculator();

        c.multiply(2000000.07);
        c.multiply(2);
        c.multiply(2, 10.5);

    }
    
}
