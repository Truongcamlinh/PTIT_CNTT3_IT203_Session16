public class FoodProduct extends Product {
    private String expiryDate;
    public FoodProduct(String id, String name, double price,
                       double discountPercent, String expiryDate) {
        super(id, name, price, discountPercent);
        this.expiryDate = expiryDate;
    }

    @Override
    public void displayInfo() {
        System.out.println("Food Product:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Expiry Date: " + expiryDate);
    }
}