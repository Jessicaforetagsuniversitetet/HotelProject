package com.example.HotelProject.service;

import com.example.HotelProject.model.Booking;
import com.example.HotelProject.model.Room;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

//regler för bokningen
@Service
public class BookingService {

    //sparar bokningar i minnet
    private List<Booking> bookings = new ArrayList<>();

    //antal rum som finns på hotellet
    private int single = 10;
    private int doubleRoom = 7;
    private int suite = 3;

    private long idCounter = 1; //unika id

    //visar alla tillgängliga rummen
    public List<Room> getRooms() {

        List<Room> rooms = new ArrayList<>();

        rooms.add(new Room("Enkelrum", single));
        rooms.add(new Room("Dubbelrum", doubleRoom));
        rooms.add(new Room("Svit", suite));

        return rooms;
    }

    //visar alla bokningar som finns
    public List<Booking> getBookings() {

        return bookings;
    }

    //skapar en ny bokning
    public Booking createBooking(Booking b) {

        // kontrollerarr antal gäster per rumstyp

        if (b.getRoomType().equals("Enkelrum")
                && b.getNumberOfGuests() > 1)

            throw new RuntimeException("Max 1 gäst i enkelrum");


        if (b.getRoomType().equals("Dubbelrum")
                && b.getNumberOfGuests() > 2)

            throw new RuntimeException("Max 2 gäster i dubbelrum");


        if (b.getRoomType().equals("Svit")
                && b.getNumberOfGuests() > 3)

            throw new RuntimeException("Max 3 gäster i svit");


        //kontrollerar om rummen finns kvar

        if (b.getRoomType().equals("Enkelrum")
                && single <= 0)

            throw new RuntimeException("Inga enkelrum kvar");


        if (b.getRoomType().equals("Dubbelrum")
                && doubleRoom <= 0)

            throw new RuntimeException("Inga dubbelrum kvar");


        if (b.getRoomType().equals("Svit")
                && suite <= 0)

            throw new RuntimeException("Inga sviter kvar");


        //sätter id på bokningen
        b.setId(idCounter++);

        //beräknar pris beroende på rumstyp

        if (b.getRoomType().equals("Enkelrum"))
            b.setTotalPrice(500);

        if (b.getRoomType().equals("Dubbelrum"))
            b.setTotalPrice(1000);

        if (b.getRoomType().equals("Svit"))
            b.setTotalPrice(2000);

        //minskar antal lediga rum

        if (b.getRoomType().equals("Enkelrum"))
            single--;

        if (b.getRoomType().equals("Dubbelrum"))
            doubleRoom--;

        if (b.getRoomType().equals("Svit"))
            suite--;

        //sparar bokningen i listan
        bookings.add(b);

        return b;
    }

    //raderar bokning via id
    public void deleteBooking(Long id) {

        bookings.removeIf(b -> b.getId().equals(id));
    }
}