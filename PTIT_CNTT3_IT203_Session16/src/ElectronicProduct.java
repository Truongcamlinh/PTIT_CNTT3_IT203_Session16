public class ElectronicProduct extends Product {
    private int warrantyMonths;
    public ElectronicProduct(String id, String name, double price,
                             double discountPercent, int warrantyMonths) {
        super(id, name, price, discountPercent);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public void displayInfo() {
        System.out.println("Electronic Product:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Warranty: " + warrantyMonths + " months");
    }
}