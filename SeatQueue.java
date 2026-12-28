// Bekleme sirasi icin FIFO mantigiyla calisan kuyruk
public class SeatQueue {
    private static class Node {
        SeatRequest data;
        Node next;
        Node(SeatRequest data) { this.data = data; }
    }

    private Node front; // ilk cikacak kisi
    private Node rear;  // son eklenen kisi
    private int count;

    // Kuyrugun sonuna yeni istek ekleme
    public void enqueue(SeatRequest request) {
        if (request == null) return;
        Node node = new Node(request);
        if (rear == null) { front = rear = node; }
        else { rear.next = node; rear = node; }
        count++;
    }

    // Siradaki ilk musteriyi cikarip isleme alma
    public SeatRequest dequeue() {
        if (front == null) return null;
        SeatRequest removed = front.data;
        front = front.next;
        if (front == null) rear = null;
        count--;
        return removed;
    }

    public int size() { return count; }
    public boolean isEmpty() { return count == 0; }

    public void printQueue() {
        if (front == null) { System.out.println("  (Waiting queue is empty)"); return; }
        Node curr = front;
        while (curr != null) { System.out.println("  " + curr.data); curr = curr.next; }
    }
}
