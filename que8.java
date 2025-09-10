class car {
    private String model;
    private int year;
    private double price;

    public String getmodel(){
        return model;
    }
    public int getyear(){
        return year;
    }
    public double getprice()
    {
        return price;
    }

    public void setmodel(String model){
        this.model =model;
    }
    public void setyear(int year){
         if (year >= 0) {
            this.year = year;
        } else {
            System.out.println("Year cannot be negative.");
        }
    }
    public void setprice(double price)
    {
        this.price=price;
    }
}


public class que8 {
    public static void main(String[] args) {
        car cr=new car();
        cr.setmodel("qwbiq");
        cr.setyear(2002);
        cr.setprice(10000);

        System.out.println(cr.getprice()+" "+cr.getmodel()+" "+cr.getyear());


        
    }
    
}
