package Functions;

public class OrderList {

    // Node class: data + pointer to the next node (singly linked list)
    private static class Node {
        OrderItem data;
        Node next;

        Node(OrderItem data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;

    // INSERTION: add a node at the end of the list
    public void insert(OrderItem item) {
        OrderItem existing = search(item.getName());
        if (existing != null) {                       // same product: add quantity
            existing.setQty(existing.getQty() + item.getQty());
            return;
        }

        Node newNode = new Node(item);
        if (head == null) {                           // empty list
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {                   // move to the last node
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // SEARCH: start from the head and check each node
    public OrderItem search(String name) {
        Node current = head;
        while (current != null) {
            if (current.data.getName().equalsIgnoreCase(name)) {
                return current.data;                  // found
            }
            current = current.next;
        }
        return null;                                  // end of list, not found
    }

    // DELETION: find the node and adjust the next pointers
    public boolean delete(String name) {
        if (head == null) return false;

        if (head.data.getName().equalsIgnoreCase(name)) {   // delete the head
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.data.getName().equalsIgnoreCase(name)) {
                current.next = current.next.next;           // skip the deleted node
                return true;
            }
            current = current.next;
        }
        return false;
    }

    // TRAVERSAL: visit every node from the head to the end
    public OrderItem[] toArray() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        OrderItem[] items = new OrderItem[count];
        current = head;
        int i = 0;
        while (current != null) {
            items[i++] = current.data;
            current = current.next;
        }
        return items;
    }

    public double getGrandTotal() {
        double total = 0;
        Node current = head;
        while (current != null) {
            total += current.data.getLineTotal();
            current = current.next;
        }
        return total;
    }

    // SORT: rearrange the node values by product name (bubble sort)
    public void sortByName() {
        if (head == null) return;

        boolean swapped;
        do {
            swapped = false;
            Node current = head;
            while (current.next != null) {
                if (current.data.getName().compareToIgnoreCase(current.next.data.getName()) > 0) {
                    OrderItem temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }

    public void clear() {
        head = null;
    }
}
