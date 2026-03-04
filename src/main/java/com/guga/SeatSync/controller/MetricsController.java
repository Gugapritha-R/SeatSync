package com.guga.SeatSync.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.guga.SeatSync.service.BookingService;


@RestController
public class MetricsController {


    private final BookingService bookingService;

    public MetricsController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    @GetMapping("/metrics")
    public Map<String, Object> getMetrics(){

        Map<String,Object> metrics = new HashMap<>();

        metrics.put("availableSeats", bookingService.getAvailableSeats());
        metrics.put("bookedSeats", bookingService.getBookedSeats());
        metrics.put("currentRequests", bookingService.getCurrentRequests());
        metrics.put("surgeMode", bookingService.isSurgeMode());

        return metrics;
    }

    
}
