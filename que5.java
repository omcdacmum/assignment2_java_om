class shape{
    public void area()
    {
        System.out.println("area of shape is");
    }
}

class circle extends shape{
    
    int r;

    circle(int r){
        this.r=r;
    }

    public void area()
    {
        System.out.println("area of circle is");
        System.out.println(3.14*r*r);
    }
}

class rectangle extends shape   {

    int l;int b;
    rectangle(int l,int b){
        this.l=l;
        this.b=b;
    }

    public void area()
    {
        System.out.println("area of rectangle is");
        System.out.println(l*b);

    }
}

public class que5 {
    public static void main(String[] args) {

        shape s = new circle(4);
        s.area();

        shape sh =new rectangle(10, 20);
        sh.area();

    }
    
}
