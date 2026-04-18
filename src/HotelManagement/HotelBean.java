package HotelManagement;

public class HotelBean {
    private int hotelId;
    private String name;
    private String city;
    private int roomsAvailable;

    public HotelBean() {}

    public HotelBean(int hotelId, String name, String city, int roomsAvailable) {
        this.hotelId = hotelId;
        this.name = name;
        this.city = city;
        this.roomsAvailable = roomsAvailable;
    }

    // Getters & Setters
    public int getHotelId() { return hotelId; }
    public void setHotelId(int hotelId) { this.hotelId = hotelId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getRoomsAvailable() { return roomsAvailable; }
    public void setRoomsAvailable(int roomsAvailable) { this.roomsAvailable = roomsAvailable; }

    @Override
    public String toString() {
        return "Hotel [hotelId=" + hotelId + ", name=" + name +
               ", city=" + city + ", roomsAvailable=" + roomsAvailable + "]";
    }
}
