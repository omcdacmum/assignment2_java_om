abstract class payment {
    abstract void payamount();

}

class CreditCardPayment extends payment{
    
    void payamount() {
        System.out.println("i got 100 rs");
    }
}

class upiPayment extends payment{
    void payamount() {
        System.out.println("i got 200 rs");
    }
}

public class que23 {
    public static void main(String[] args) {
        payment py = new CreditCardPayment();
        py.payamount();
        payment pye =new upiPayment();
        pye.payamount();
        
    }
}
