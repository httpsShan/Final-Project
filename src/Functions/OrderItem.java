package Functions;

public class OrderItem {
    private final String name;
    private final double price;
    private int qty;

    public OrderItem(String name, double price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
    }

    public String getName()   { return name; }
    public double getPrice()  { return price; }
    public int getQty()       { return qty; }
    public void setQty(int q) { qty = q; }
    public double getLineTotal() { return price * qty; }
}

