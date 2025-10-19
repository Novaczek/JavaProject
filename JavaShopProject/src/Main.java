import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> cart = new ArrayList<>();

        Book book = new Book("Zemsta", 29.99, 1);
        Electronics phone = new Electronics("iPhone 17", 4999.99, 2);
        Clothing shirt = new Clothing("Koszula", 99.99, 3);

        cart.add(book);
        cart.add(phone);
        cart.add(shirt);

        book.applyDiscount(10);
        phone.applyDiscount(50);
        shirt.applyDiscount(70);


        System.out.println("=== Twój koszyk ===");
        for (Product p : cart) {
            p.showInfo();
        }
    }
}
