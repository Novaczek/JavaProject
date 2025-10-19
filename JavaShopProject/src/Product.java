public class Product {
    protected String name;
    protected double price;
    protected int id;

    public Product(String name, double price, int id) {
        this.name = name;
        this.price = price;
        this.id = id;
    }
    public void showInfo() {
        System.out.println(id + " | " + name + " | " + price + " zł");
    }
}
