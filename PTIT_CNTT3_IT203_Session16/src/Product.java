public abstract class Product {
    protected String id;
    protected String name;
    protected double price;
    protected double discountPercent;

    public Product(String id, String name, double price, double discountPercent) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discountPercent = discountPercent;
    }

    public String getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public double calculateFinalPrice() {
        return price - (price * discountPercent / 100);
    }

    public abstract void displayInfo();
}