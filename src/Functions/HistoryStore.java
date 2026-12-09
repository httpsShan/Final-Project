package Functions;

import java.io.*;
import javax.swing.table.DefaultTableModel;

public class HistoryStore {

    private static class Node {
        HistoryRecord data;
        Node next;
        Node(HistoryRecord data) { this.data = data; }
    }

    private static final String FILE = "history.txt";
    private static Node head;

    public static final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Date", "GrandTotal", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) { return false; }
    };

    static {                       // runs once when the app starts
        load();
        showAll();
    }

    // INSERTION: add at the end, then save to the file
    public static void insert(HistoryRecord record) {
        addNode(record);
        save();
        showAll();
    }

    private static void addNode(HistoryRecord record) {
        Node newNode = new Node(record);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
    }

    // TRAVERSAL: show every record
    public static void showAll() {
        search("", "");
    }

    // SEARCH: show records from..to (format yyyy-MM-dd, blank = no limit)
    public static void search(String from, String to) {
        model.setRowCount(0);
        Node current = head;
        while (current != null) {
            String d = current.data.getDate();
            boolean afterFrom = from.isEmpty() || d.compareTo(from) >= 0;
            boolean beforeTo  = to.isEmpty()   || d.compareTo(to) <= 0;
            if (afterFrom && beforeTo) {
                model.addRow(new Object[]{d,
                        String.format("%.2f", current.data.getGrandTotal()),
                        current.data.getStatus()});
            }
            current = current.next;
        }
    }

    private static void save() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE))) {
            Node current = head;
            while (current != null) {
                out.println(current.data.getDate() + "\t"
                        + current.data.getGrandTotal() + "\t"
                        + current.data.getStatus());
                current = current.next;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void load() {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (BufferedReader in = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = in.readLine()) != null) {
                String[] p = line.split("\t");
                if (p.length == 3) {
                    addNode(new HistoryRecord(p[0], Double.parseDouble(p[1]), p[2]));
                }
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }
    }
}
