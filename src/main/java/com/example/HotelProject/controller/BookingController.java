package com.example.HotelProject.controller;

import com.example.HotelProject.model.Booking;
import com.example.HotelProject.model.Room;
import com.example.HotelProject.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//api (tar emot requests från postman eller webben)
@RestController
@RequestMapping("/api")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    //hämtar alla rummen som finns
    @GetMapping("/rooms")
    public List<Room> getRooms() {
        return service.getRooms();
    }

    //hämtar alla bokningar som finns
    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return service.getBookings();
    }

    //skapar en ny bokning
    //Valid aktiverar bean validation
    @PostMapping("/bookings")
    public Booking create(@Valid @RequestBody Booking b) {

        return service.createBooking(b);
    }

    //raderar en bokning via id
    @DeleteMapping("/bookings/{id}")
    public void deleteBooking(@PathVariable Long id) {

        service.deleteBooking(id);
    }
}