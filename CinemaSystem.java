// Bagli liste, kuyruk ve yigini tek sistemde birlestiren sinif
public class CinemaSystem {
    private TicketList activeTickets = new TicketList();
    private SeatQueue waitingQueue = new SeatQueue();
    private CancellationStack cancellationStack = new CancellationStack();

    public void addTicket(Ticket ticket) { activeTickets.addTicket(ticket); }
    public void addSeatRequest(SeatRequest request) { waitingQueue.enqueue(request); }

    // Iptali yigina atip bileti aktif listeden dusuyorum
    public void addCancellationRecord(CancellationRecord record) {
        cancellationStack.push(record);
        activeTickets.removeTicket(record.getTicketId());
    }

    public SeatRequest processWaitingCustomer() { return waitingQueue.dequeue(); }

    public void printSystemState() {
        System.out.println("--- Active Tickets (Linked List) ---");
        activeTickets.printList();
        System.out.println("--- Waiting Requests (Queue, size=" + waitingQueue.size() + ") ---");
        waitingQueue.printQueue();
        System.out.println("--- Cancelled Records (Stack, LIFO) ---");
        cancellationStack.printStack();
    }

    public void printSortedTicketsByShowTime() {
        Ticket[] sorted = CinemaSorter.sortByShowTime(activeTickets.toArray());
        System.out.println("--- Tickets Sorted by Show Time ---");
        for (Ticket t : sorted) System.out.println("  " + t);
    }
}
