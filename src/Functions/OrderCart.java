package Functions;

import javax.swing.table.DefaultTableModel;

public class OrderCart {
    public static final DefaultTableModel model = new DefaultTableModel(
            new Object[] {"Product Name", "Unit price", "Quantity", "Total price"}, 0);
}
