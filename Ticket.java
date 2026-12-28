// Sinema biletinin bilgilerini tutmak için  sınıf
public class Ticket {
    private int ticketId;       // bilete özel numara
    private String customerName; // bileti alan kişi
    private String movieName;    // film
    private String seatNumber;   // koltuk no
    private String showTime;     // seans saati HH:mm

    // Yeni bilet oluştururken bilgiler
    public Ticket(int ticketId, String customerName, String movieName, String seatNumber, String showTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
    }

    // Dışarıdan bilet bilgilerine ulaşmak için getter metotları
    public int getTicketId() { return ticketId; }
    public String getCustomerName() { return customerName; }
    public String getMovieName() { return movieName; }
    public String getSeatNumber() { return seatNumber; }
    public String getShowTime() { return showTime; }

    // Konsola yazdırırken düzgün görünsün diye toString'i düzenledim
    @Override
    public String toString() {
        return String.format("[#%d | %s | %s | Seat %s | %s]", ticketId, customerName, movieName, seatNumber, showTime);
    }
}
