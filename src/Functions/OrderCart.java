package Functions;

import javax.swing.table.DefaultTableModel;

public class OrderCart {
    private static final OrderList items = new OrderList();

    public static final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Product Name", "Unit price", "Quantity", "Total price"}, 0);

    public static void addItem(String name, double price, int qty) {
        items.insert(new OrderItem(name, price, qty));
        refresh();
    }

    public static boolean updateQty(String name, int qty) {
        OrderItem item = items.search(name);
        if (item == null) return false;
        item.setQty(qty);
        refresh();
        return true;
    }

    public static boolean removeItem(String name) {
        boolean removed = items.delete(name);
        refresh();
        return removed;
    }

    public static void sortByName() {
        items.sortByName();
        refresh();
    }

    public static void clear() {
        items.clear();
        refresh();
    }

    public static double getGrandTotal() {
        return items.getGrandTotal();
    }

    // list -> table
    private static void refresh() {
        model.setRowCount(0);
        for (OrderItem it : items.toArray()) {
            model.addRow(new Object[]{it.getName(), it.getPrice(),
                    it.getQty(), it.getLineTotal()});
        }
    }
}
