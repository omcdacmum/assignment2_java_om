class employee{
    String name;
    int salary;

    employee(String name,int salary){
        this.name=name;
        this.salary=salary;
    }

}

class manager extends employee{
    int bonus;
    int TotalSalary;
    manager(String name,int salary,int bonus){
        super(name,salary);
        this.bonus=bonus;
    }

    public int calsal(){
        TotalSalary=salary+bonus;
        return TotalSalary;

    }
}



public class que3 {
    public static void main(String[] args) {
        manager mg =new manager("om", 25000, 5000);
        System.out.println("salary of "+mg.name+ " is " +mg.calsal());
    }
    
}
