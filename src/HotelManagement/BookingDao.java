package HotelManagement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDao {

    // Add booking
    public int addBooking(BookingBean b) {
        int status = 0;
        try (Connection con = HotelUtil.getConnection()) {
            String sql = "INSERT INTO booking(bookingId, hotelId, customerName, nights) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, b.getBookingId());
            ps.setInt(2, b.getHotelId());
            ps.setString(3, b.getCustomerName());
            ps.setInt(4, b.getNights());
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Get bookings by hotel
    public List<BookingBean> getBookingsByHotel(int hotelId) {
        List<BookingBean> list = new ArrayList<>();
        try (Connection con = HotelUtil.getConnection()) {
            String sql = "SELECT * FROM booking WHERE hotelId=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, hotelId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BookingBean b = new BookingBean(
                    rs.getInt("bookingId"),
                    rs.getInt("hotelId"),
                    rs.getString("customerName"),
                    rs.getInt("nights")
                );
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


// Cancel booking
public int cancelBooking(int bookingId) {
    int status = 0;
    try (Connection con = HotelUtil.getConnection()) {
        String sql = "DELETE FROM booking WHERE bookingId=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, bookingId);
        status = ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
    }
    return status;
}

// Get booking by ID (to restore rooms later)
public BookingBean getBookingById(int bookingId) {
    BookingBean booking = null;
    try (Connection con = HotelUtil.getConnection()) {
        String sql = "SELECT * FROM booking WHERE bookingId=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, bookingId);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            booking = new BookingBean(
                rs.getInt("bookingId"),
                rs.getInt("hotelId"),
                rs.getString("customerName"),
                rs.getInt("nights")
            );
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return booking;
}





}
