package Functions;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private static final List<Product> products = new ArrayList<>();

    static {
        
        products.add(new Product("Pancit Canton", 15.50, 120));
        products.add(new Product("Bear Brand Milk 320g", 98.00, 40));
        products.add(new Product("Corned Beef 150g", 42.75, 65));
        products.add(new Product("Coke 1.5L", 75.00, 30));
    }

    public static void add(Product p) { products.add(p); }
    public static List<Product> getAll() { return products; }

    
    public static Product findByName(String keyword) {
        for (Product p : products)
            if (p.getName().equalsIgnoreCase(keyword)) return p;
        for (Product p : products)
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) return p;
        return null;
    }
}