public class TicketList {
    private static class Node {
        Ticket data;
        Node next;
        Node(Ticket data) { this.data = data; }
    }

    private Node head;
    private Node tail;
    private int size;

    public void addTicket(Ticket t) {
        if (t == null) return;
        Node node = new Node(t);
        if (head == null) { head = tail = node; }
        else { tail.next = node; tail = node; }
        size++;
    }

    public boolean removeTicket(int id) {
        Node curr = head, prev = null;
        while (curr != null) {
            if (curr.data.getTicketId() == id) {
                if (prev == null) head = curr.next;
                else prev.next = curr.next;
                if (curr == tail) tail = prev;
                size--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        }
        return false;
    }

    public Ticket findTicket(int id) {
        Node curr = head;
        while (curr != null) {
            if (curr.data.getTicketId() == id) return curr.data;
            curr = curr.next;
        }
        return null;
    }

    public void printList() {
        if (head == null) { System.out.println("  (No active tickets)"); return; }
        Node curr = head;
        while (curr != null) { System.out.println("  " + curr.data); curr = curr.next; }
    }

    public int getSize() { return size; }

    public Ticket[] toArray() {
        Ticket[] arr = new Ticket[size];
        Node curr = head;
        int i = 0;
        while (curr != null) { arr[i++] = curr.data; curr = curr.next; }
        return arr;
    }
}
