class person
{
    String name;
    int age;

    person(String name,int age){
        this.name=name;
        this.age=age;
    }

}

class student extends person{
    int marks;
    int roll_no;

    student(String name,int age,int marks,int roll_no){
        super(name,age);
        this.marks=marks;
        this.roll_no=roll_no;

    }

    public void displayinfo(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(roll_no);
        System.out.println(marks);


    }

}




public class que4 {
    public static void main(String[] args) {

        student sc =new student("om", 23, 99, 4);
        sc.displayinfo();

        
    }
}
