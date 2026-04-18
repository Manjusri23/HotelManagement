package HotelManagement;

import java.util.List;

public class HotelService {
    private HotelDao hotelDao = new HotelDao();
    private BookingDao bookingDao = new BookingDao();

    public boolean addHotel(HotelBean h) {
        if (h.getRoomsAvailable() < 0) {
            System.out.println("❌ Rooms cannot be negative!");
            return false;
        }
        return hotelDao.addHotel(h) > 0;
    }

    public List<HotelBean> getAllHotels() {
        return hotelDao.getAllHotels();
    }

    public boolean bookRoom(BookingBean b) {
        // Get hotel info
        List<HotelBean> hotels = hotelDao.getAllHotels();
        for (HotelBean h : hotels) {
            if (h.getHotelId() == b.getHotelId()) {
                if (h.getRoomsAvailable() > 0) {
                    bookingDao.addBooking(b);
                    hotelDao.updateRooms(h.getHotelId(), h.getRoomsAvailable() - 1);
                    return true;
                } else {
                    System.out.println("❌ No rooms available in hotel " + h.getName());
                    return false;
                }
            }
        }
        System.out.println("❌ Hotel not found!");
        return false;
    }



public boolean cancelBooking(int bookingId) {
    // Step 1: Get booking info
    BookingBean booking = bookingDao.getBookingById(bookingId);
    if (booking == null) {
        System.out.println("❌ Booking not found!");
        return false;
    }

    // Step 2: Delete booking
    int result = bookingDao.cancelBooking(bookingId);
    if (result > 0) {
        // Step 3: Restore room
        List<HotelBean> hotels = hotelDao.getAllHotels();
        for (HotelBean h : hotels) {
            if (h.getHotelId() == booking.getHotelId()) {
                hotelDao.updateRooms(h.getHotelId(), h.getRoomsAvailable() + 1);
                System.out.println("✅ Booking cancelled & room restored in hotel: " + h.getName());
                return true;
            }
        }
    }
    return false;
}




    public List<BookingBean> getBookingsByHotel(int hotelId) {
        return bookingDao.getBookingsByHotel(hotelId);
    }

public List<HotelBean> searchHotelsByCity(String city) {
    return hotelDao.getHotelsByCity(city);
}



}
