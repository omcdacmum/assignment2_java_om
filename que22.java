abstract class shape {
    abstract void calarea();
}

class circle extends shape {
    void calarea() {
        System.out.println("circle ");
    }

}

class rectangle extends shape {
    void calarea() {
        System.out.println("rectangle");
    }

}


public class que22 {
    public static void main(String[] args) {

        shape s1=new circle();
        s1.calarea();
        shape s2=new rectangle();
        s2.calarea();
    }

}
