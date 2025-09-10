class student{
    String name;
    int marks ;


    public String getname(){
        return name ;
    }
    public void setname(String n){
        name = n;
    }
    public int getmarks(){
        return marks;
    }
    public void setmarks(int m){
        marks = m;

    }


}

public class que7 {
    public static void main(String[] args) {

        student sc =new student();
        sc.setmarks(100);
        sc.setname("abs");

        System.out.println(sc.getmarks());
        System.out.println(sc.getname());
        
    }
    
}
