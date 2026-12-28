// Koltuk bekleyen musterinin istek bilgisi
public class SeatRequest {
    private int customerId;  // musteri no
    private String movieName;  // istedigi film
    private long requestTime;  // sira zamani

    public SeatRequest(int customerId, String movieName, long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
    }

    public int getCustomerId() { return customerId; }
    public String getMovieName() { return movieName; }
    public long getRequestTime() { return requestTime; }

    @Override
    public String toString() {
        return String.format("[Req Customer#%d | %s | t=%d]", customerId, movieName, requestTime);
    }
}
