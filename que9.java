class laptop{
    String brand ;
    int price;

    public String getbrand(){
        return brand;
    }
    public int getprice(){
        return price;
    }


    public void setbrand(String brand){
        this.brand=brand;
    }
    public void setprice(int price){
        if (price>0){
        this.price=price;
        }
        else{
            System.out.println("please enter valid price");
        }
    }


}



public class que9 {
    public static void main(String[] args) {
        laptop lp =new laptop();
        lp.setprice(1000);
        lp.setbrand("wjnjoN");

        System.out.println("lp brand is "+lp.getprice()+" lp brand is "+lp.getbrand());
        
    }
}
