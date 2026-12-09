package FunctionsProduct;

public class TestFrame extends javax.swing.JFrame {

    public TestFrame() {
        setTitle("Product Panel Test");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(new ProductPanel());
        setSize(1000, 650);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new TestFrame().setVisible(true));
    }
}