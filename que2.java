
class vehicle{
    String brand;
    int speed;
    vehicle(String brand ,int speed)
    {
        this.brand=brand;
        this.speed=speed;
    }

}

class car extends vehicle{
    
    String fuletype;

    car(String brand,int speed,String fuletype)
    {
        super(brand,speed);
        this.fuletype=fuletype;

    }

    public void displayditails()
    {
        System.out.println("brand is "+ brand +" speed is "+speed+" fuletype"+fuletype);

    }

}





public class que2 {
    public static void main(String[] args) {
        car cr=new car("aura",50,"petrol");
        cr.displayditails();
        
    }
}
