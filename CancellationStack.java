public class CancellationStack {
    private static class Node {
        CancellationRecord data;
        Node next;
        Node(CancellationRecord data) { this.data = data; }
    }

    private Node top;
    private int count;

    public void push(CancellationRecord record) {
        if (record == null) return;
        Node node = new Node(record);
        node.next = top;
        top = node;
        count++;
    }

    public CancellationRecord pop() {
        if (top == null) return null;
        CancellationRecord removed = top.data;
        top = top.next;
        count--;
        return removed;
    }

    public CancellationRecord peek() { return (top == null) ? null : top.data; }
    public boolean isEmpty() { return top == null; }
    public int size() { return count; }

    public void printStack() {
        if (top == null) { System.out.println("  (Cancellation stack is empty)"); return; }
        Node curr = top;
        while (curr != null) { System.out.println("  " + curr.data); curr = curr.next; }
    }
}
