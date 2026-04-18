package HotelManagement;

public class BookingBean {
    private int bookingId;
    private int hotelId;
    private String customerName;
    private int nights;

    public BookingBean() {}

    public BookingBean(int bookingId, int hotelId, String customerName, int nights) {
        this.bookingId = bookingId;
        this.hotelId = hotelId;
        this.customerName = customerName;
        this.nights = nights;
    }

    // Getters & Setters
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getHotelId() { return hotelId; }
    public void setHotelId(int hotelId) { this.hotelId = hotelId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public int getNights() { return nights; }
    public void setNights(int nights) { this.nights = nights; }

    @Override
    public String toString() {
        return "Booking [bookingId=" + bookingId + ", hotelId=" + hotelId +
               ", customerName=" + customerName + ", nights=" + nights + "]";
    }
}
