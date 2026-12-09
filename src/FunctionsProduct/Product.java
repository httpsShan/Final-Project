package FunctionsProduct;

public class Product {

    private String name;
    private double price;
    private int stock;
    private int qty;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.stock = 1;
        this.qty = 1;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public int getQty() {
        return qty;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}
