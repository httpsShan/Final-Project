package FunctionsProduct;


public class ProductList {

    private class Node {
        Product data;
        Node next;

        Node(Product data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void add(Product p) {
        Node node = new Node(p);
        if (head == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    public Product get(int index) {
        Node cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur.data;
    }

 
    public Product find(String name) {
        for (Node cur = head; cur != null; cur = cur.next) {
            if (cur.data.getName().equalsIgnoreCase(name)) {
                return cur.data;
            }
        }
        return null;
    }

    public void remove(Product p) {
        Node prev = null;
        for (Node cur = head; cur != null; cur = cur.next) {
            if (cur.data == p) {
                if (prev == null) {
                    head = cur.next;
                } else {
                    prev.next = cur.next;
                }
                if (cur == tail) {
                    tail = prev;
                }
                size--;
                return;
            }
            prev = cur;
        }
    }
            public void clear() {
        head = null;
        tail = null;
        size = 0;
    
    }

    public int size() {
        return size;
    }
}
