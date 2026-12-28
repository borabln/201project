// Task 1-4 senaryolarini sirayla test eden giris sinifi
public class Main {
    public static void main(String[] args) {
        runTask1();
        runTask2();
        runTask3();
        runTask4();
    }

    // Bagli liste ekleme, silme ve arama testi
    private static void runTask1() {
        System.out.println("=== TASK 1: TICKET RESERVATION LIST ===");
        TicketList list = new TicketList();
        list.addTicket(new Ticket(101, "Ali Yilmaz", "Dune 2", "A1", "18:00"));
        list.addTicket(new Ticket(102, "Ayse Demir", "Dune 2", "A2", "18:00"));
        list.addTicket(new Ticket(103, "Mehmet Kaya", "Inception", "B5", "20:30"));
        list.addTicket(new Ticket(104, "Zeynep Celik", "Matrix", "C3", "15:00"));
        list.addTicket(new Ticket(105, "Can Ozturk", "Interstellar", "D7", "21:45"));
        System.out.println("Removed 103: " + list.removeTicket(103));
        System.out.println("Found 104: " + list.findTicket(104));
        list.printList();
        System.out.println();
    }

    // Bekleme kuyrugu FIFO testi
    private static void runTask2() {
        System.out.println("=== TASK 2: SEAT WAITING QUEUE ===");
        SeatQueue queue = new SeatQueue();
        for (int i = 1; i <= 8; i++) queue.enqueue(new SeatRequest(200 + i, "Dune 2", 1000L + i));
        System.out.println("Dequeued 1: " + queue.dequeue());
        System.out.println("Dequeued 2: " + queue.dequeue());
        System.out.println("Dequeued 3: " + queue.dequeue());
        System.out.println("Remaining size: " + queue.size());
        queue.printQueue();
        System.out.println();
    }

    // Iptal yigini LIFO testi
    private static void runTask3() {
        System.out.println("=== TASK 3: CANCELLED TICKET STACK ===");
        CancellationStack stack = new CancellationStack();
        stack.push(new CancellationRecord(101, "Ali Yilmaz", 2001L));
        stack.push(new CancellationRecord(102, "Ayse Demir", 2002L));
        stack.push(new CancellationRecord(103, "Mehmet Kaya", 2003L));
        stack.push(new CancellationRecord(104, "Zeynep Celik", 2004L));
        stack.push(new CancellationRecord(105, "Can Ozturk", 2005L));
        System.out.println("Peek top: " + stack.peek());
        System.out.println("Pop 1: " + stack.pop());
        System.out.println("Pop 2: " + stack.pop());
        stack.printStack();
        System.out.println();
    }

    // Tum sistemin entegrasyon ve siralama testi
    private static void runTask4() {
        System.out.println("=== TASK 4: INTEGRATED CINEMA SYSTEM ===");
        CinemaSystem system = new CinemaSystem();
        String[] times = {"21:30", "14:00", "18:15", "12:30", "20:00", "16:45", "19:10", "11:00", "22:15", "15:20"};
        for (int i = 0; i < 10; i++) {
            system.addTicket(new Ticket(300 + i, "Customer " + i, "Movie " + (i % 3), "A" + (i + 1), times[i]));
        }
        for (int i = 1; i <= 5; i++) system.addSeatRequest(new SeatRequest(400 + i, "Movie 1", 3000L + i));
        system.addCancellationRecord(new CancellationRecord(302, "Customer 2", 4001L));
        system.addCancellationRecord(new CancellationRecord(307, "Customer 7", 4002L));
        for (int i = 0; i < 4; i++) System.out.println("Processed waiting customer: " + system.processWaitingCustomer());
        system.printSystemState();
        system.printSortedTicketsByShowTime();
    }
}
