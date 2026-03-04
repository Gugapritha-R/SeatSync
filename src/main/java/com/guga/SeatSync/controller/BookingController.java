package com.guga.SeatSync.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.guga.SeatSync.dto.SeatResponse;
import com.guga.SeatSync.model.Seat;
import com.guga.SeatSync.service.BookingService;


@RestController
@RequestMapping("/api")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService){

        this.bookingService=bookingService;
    }

    @PostMapping("/book/{seatNumber}")
    public SeatResponse bookSeat(@PathVariable int seatNumber){

        return bookingService.bookSeat(seatNumber);
    }

    @GetMapping("/seats")
    public List<Seat> getAllSeats() {
        return bookingService.getAllSeats();
    }
    
}
