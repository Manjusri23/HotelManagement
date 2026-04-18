package HotelManagement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HotelDao {

    // Add hotel
    public int addHotel(HotelBean h) {
        int status = 0;
        try (Connection con = HotelUtil.getConnection()) {
            String sql = "INSERT INTO hotel(hotelId, name, city, roomsAvailable) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, h.getHotelId());
            ps.setString(2, h.getName());
            ps.setString(3, h.getCity());
            ps.setInt(4, h.getRoomsAvailable());
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    // Get all hotels
    public List<HotelBean> getAllHotels() {
        List<HotelBean> list = new ArrayList<>();
        try (Connection con = HotelUtil.getConnection()) {
            String sql = "SELECT * FROM hotel";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                HotelBean h = new HotelBean(
                    rs.getInt("hotelId"),
                    rs.getString("name"),
                    rs.getString("city"),
                    rs.getInt("roomsAvailable")
                );
                list.add(h);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Update rooms
    public int updateRooms(int hotelId, int newRooms) {
        int status = 0;
        try (Connection con = HotelUtil.getConnection()) {
            String sql = "UPDATE hotel SET roomsAvailable=? WHERE hotelId=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, newRooms);
            ps.setInt(2, hotelId);
            status = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }


// Search hotels by city
public List<HotelBean> getHotelsByCity(String city) {
    List<HotelBean> list = new ArrayList<>();
    try (Connection con = HotelUtil.getConnection()) {
        String sql = "SELECT * FROM hotel WHERE city=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, city);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            HotelBean h = new HotelBean(
                rs.getInt("hotelId"),
                rs.getString("name"),
                rs.getString("city"),
                rs.getInt("roomsAvailable")
            );
            list.add(h);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}




}
