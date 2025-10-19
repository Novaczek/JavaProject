public class Book extends Product implements Discountable {

    public Book(String name, double price, int id) {
        super(name, price, id);
    }

    @Override
    public void applyDiscount(double percent) {
        price = price * (percent / 100);
    }
}