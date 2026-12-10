package package1;

import java.util.HashMap;
import java.util.Map;

public class Cart2 {
    private Map<Product, Integer> products = new HashMap<>();

    public void addProduct(Product product, int quantity) {
        if (products.containsKey(product)) {
            int current = products.get(product);
            products.put(product, current + quantity);
        } else {
            products.put(product, quantity);
        }
    }

    public double getTotalPrice() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public int getProductCount() {
        int count = 0;
        for (int qty : products.values()) {
            count += qty;
        }
        return count;
    }
}
