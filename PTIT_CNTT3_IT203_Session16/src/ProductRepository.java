import java.util.*;

public class ProductRepository implements IRepository<Product> {
    private List<Product> productList = new ArrayList<>();
    private Map<String, Product> productMap = new HashMap<>();
    @Override
    public void add(Product item) {
        if (item == null) return;
        productList.add(item);
        productMap.put(item.getId(), item);
    }

    @Override
    public void update(String id, Product item) {
        if (id == null || item == null) return;

        Product oldProduct = productMap.get(id);
        if (oldProduct != null) {
            productList.remove(oldProduct);
            productList.add(item);
            productMap.put(id, item);
        }
    }

    @Override
    public void delete(String id) {
        if (id == null) return;

        Product product = productMap.remove(id);
        if (product != null) {
            productList.remove(product);
        }
    }

    @Override
    public Product findById(String id) {
        if (id == null) return null;
        return productMap.get(id);
    }

    @Override
    public List<Product> findAll() {
        return productList;
    }

    public void sortByPriceAsc() {
        Collections.sort(productList, new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Double.compare(p1.getPrice(), p2.getPrice());
            }
        });
    }
    public Map<String, Integer> countByType() {
        Map<String, Integer> result = new HashMap<>();
        for (Product p : productList) {
            if (p instanceof ElectronicProduct) {
                result.put("Electronic",
                        result.getOrDefault("Electronic", 0) + 1);
            } else if (p instanceof FoodProduct) {
                result.put("Food",
                        result.getOrDefault("Food", 0) + 1);
            }
        }
        return result;
    }
}