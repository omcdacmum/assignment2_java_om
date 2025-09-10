class bankaccount {
    
    private int accountno;
    private double balance;

    public int getaccountno() {
        return accountno;
    }

    public void setaccountno(int a) {
        accountno = a;
    }

    public double getbalance() {
        return balance;
    }

    public void setbalance(double b) {
        balance = b;
    }

}

public class que6 {
    public static void main(String[] args) {
        bankaccount b = new bankaccount();
        b.setaccountno(12345);
        b.setbalance(50000.75);
        System.out.println(b.getaccountno());
        System.out.println(b.getbalance());

    }
}
