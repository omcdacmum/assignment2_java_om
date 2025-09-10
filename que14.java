class shape {
    void draw(int l, int b) {
        System.out.println("len of rectangle is " + l + " " + b);
    }

    void draw(int r) {
        System.out.println("radius of circle is" + r);
    }

}

public class que14 {
    public static void main(String[] args) {

        shape sc = new shape();
        sc.draw(10);
        sc.draw(12, 20);

    }
}
