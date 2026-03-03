import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ProductRepository repository = new ProductRepository();
        repository.add(new ElectronicProduct("E01", "Laptop", 20000000, 10, 24));
        repository.add(new ElectronicProduct("E02", "Smartphone", 15000000, 5, 12));
        repository.add(new FoodProduct("F01", "Milk", 30000, 0, "2025-12-31"));
        repository.add(new FoodProduct("F02", "Bread", 20000, 10, "2025-03-10"));

        System.out.println("===== DANH SÁCH SẢN PHẨM =====");
        for (Product p : repository.findAll()) {
            p.displayInfo();
            System.out.println("Thành tiền: " + p.calculateFinalPrice());
            System.out.println("---------------------------");
        }
        System.out.println("===== TÌM SẢN PHẨM E01 =====");
        Product found = repository.findById("E01");
        if (found != null) {
            found.displayInfo();
        } else {
            System.out.println("Không tìm thấy!");
        }
        repository.sortByPriceAsc();
        System.out.println("===== SAU KHI SẮP XẾP =====");
        for (Product p : repository.findAll()) {
            System.out.println(p.getId() + " - " + p.getPrice());
        }
        System.out.println("===== THỐNG KÊ =====");
        Map<String, Integer> statistics = repository.countByType();
        for (String key : statistics.keySet()) {
            System.out.println(key + ": " + statistics.get(key));
        }
    }
}