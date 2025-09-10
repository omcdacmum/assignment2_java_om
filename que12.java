class printer{
    void print(String name){
        System.out.println("my name is om" + name);
    }

    void print(int num){
        System.out.println("number is " + num);
    }

    void print(double num){
        System.out.println("double no " + num);
    }

}

public class que12 {
    public static void main(String[] args) {

        printer pr=new printer();
        pr.print(10);
        pr.print(100000);
        pr.print("om");

        
    }
    
}
