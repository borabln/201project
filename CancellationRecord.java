// Iptal edilen biletin kaydini tutan sinif
public class CancellationRecord {
    private int ticketId;       // iptal edilen bilet no
    private String customerName; // musteri adi
    private long cancellationTime; // iptal zamani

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
