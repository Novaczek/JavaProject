public class Clothing extends Product implements Discountable {

    public Clothing(String name, double price, int id) {
        super(name, price, id);
    }

    @Override
    public void applyDiscount(double percent) {
        price = price * (percent / 100);
    }
}