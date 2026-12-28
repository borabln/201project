public class CancellationRecord {
    private int ticketId;
    private String customerName;
    private long cancellationTime;

    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
    }

    public int getTicketId() { return ticketId; }
    public String getCustomerName() { return customerName; }
    public long getCancellationTime() { return cancellationTime; }

    @Override
    public String toString() {
        return String.format("[Cancel #%d | %s | t=%d]", ticketId, customerName, cancellationTime);
    }
}
