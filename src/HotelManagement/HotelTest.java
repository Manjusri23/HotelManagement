package HotelManagement;

import java.util.List;

public class HotelTest {
    public static void main(String[] args) {
        HotelService service = new HotelService();

        // Add hotels
        HotelBean h1 = new HotelBean(1, "Taj Hotel", "Mumbai", 3);
        HotelBean h2 = new HotelBean(2, "Oberoi", "Delhi", 2);
        HotelBean h3 = new HotelBean(3, "Htc", "Delhi", 1);

        service.addHotel(h1);
        service.addHotel(h2);
        service.addHotel(h3);

        // Show hotels
        System.out.println("\n🏨 Hotels:");
        printHotels(service.getAllHotels());

        // Book rooms
        BookingBean b1 = new BookingBean(101, 1, "Alice", 2);
        BookingBean b2 = new BookingBean(102, 1, "Bob", 1);
        BookingBean b3 = new BookingBean(103, 2, "Charlie", 3);
       

        service.bookRoom(b1);
        service.bookRoom(b2);
        service.bookRoom(b3);

        // Show hotels after booking
        System.out.println("\n🏨 Hotels After Booking:");
        printHotels(service.getAllHotels());

        // Show bookings of hotel 1
        System.out.println("\n📑 Bookings for Hotel 1:");
        printBookings(service.getBookingsByHotel(1));



// Cancel a booking
System.out.println("\n❌ Cancelling Booking 102...");
service.cancelBooking(102);

// Show hotels after cancellation
System.out.println("\n🏨 Hotels After Cancellation:");
printHotels(service.getAllHotels());

// Show bookings of hotel 1 after cancellation
System.out.println("\n📑 Bookings for Hotel 1 After Cancellation:");
printBookings(service.getBookingsByHotel(1));


// Search hotels by city
System.out.println("\n🔍 Searching Hotels in Mumbai...");
List<HotelBean> mumbaiHotels = service.searchHotelsByCity("Mumbai");
printHotels(mumbaiHotels);

System.out.println("\n🔍 Searching Hotels in Delhi...");
List<HotelBean> delhiHotels = service.searchHotelsByCity("Delhi");
printHotels(delhiHotels);

System.out.println("\n🔍 Searching Hotels in Chennai (no results)...");
List<HotelBean> chennaiHotels = service.searchHotelsByCity("Chennai");
printHotels(chennaiHotels);




    }

    private static void printHotels(List<HotelBean> hotels) {
        for (HotelBean h : hotels) {
            System.out.println(h.getHotelId() + " | " + h.getName() +
                               " | " + h.getCity() +
                               " | Rooms: " + h.getRoomsAvailable());
        }
    }

    private static void printBookings(List<BookingBean> bookings) {
        for (BookingBean b : bookings) {
            System.out.println(b.getBookingId() + " | Customer: " + b.getCustomerName() +
                               " | Nights: " + b.getNights());
        }
    }





}
