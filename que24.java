interface employee {
    void calsalary();
}

class FullTimeEmployee implements employee {
    public void calsalary() {
        System.out.println("salary of FullTimeEmployee ");
    }
}

class PartTimeEmployee implements employee {
    public void calsalary() {
        System.out.println("salary of PartTimeEmployee ");
    }
}

public class que24 {
    public static void main(String[] args) {
        employee e1 = new FullTimeEmployee();
        e1.calsalary();
        employee e2 = new PartTimeEmployee();
        e2.calsalary();

    }
}
