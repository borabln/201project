// Aktif biletleri bagli listede tutan sinif (java.util kullanmadan)
public class TicketList {
    // Her bilet icin sonraki dugumu gosteren ic sinif
    private static class Node {
        Ticket data;
        Node next;
        Node(Ticket data) { this.data = data; }
    }

    private Node head; // listenin basi
    private Node tail; // sona O(1) ekleme icin son dugum
    private int size;

    // Yeni bileti listenin sonuna ekliyorum
    public void addTicket(Ticket t) {
        if (t == null) return;
        Node node = new Node(t);
        if (head == null) { head = tail = node; }
        else { tail.next = node; tail = node; }
        size++;
    }

    // ID'ye gore bileti bulup listeden siliyorum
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

    // ID ile bilet arama
    public Ticket findTicket(int id) {
        Node curr = head;
        while (curr != null) {
            if (curr.data.getTicketId() == id) return curr.data;
            curr = curr.next;
        }
        return null;
    }

    // Aktif biletleri ekrana basma
    public void printList() {
        if (head == null) { System.out.println("  (No active tickets)"); return; }
        Node curr = head;
        while (curr != null) { System.out.println("  " + curr.data); curr = curr.next; }
    }

    public int getSize() { return size; }

    // Siralama sinifina vermek icin listeyi diziye ceviriyorum
    public Ticket[] toArray() {
        Ticket[] arr = new Ticket[size];
        Node curr = head;
        int i = 0;
        while (curr != null) { arr[i++] = curr.data; curr = curr.next; }
        return arr;
    }
}
