package com.guga.SeatSync.service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.guga.SeatSync.dto.SeatResponse;
import com.guga.SeatSync.exception.SeatNotFoundException;
import com.guga.SeatSync.model.Seat;




@Service
public class BookingService {

    private final HashMap<Integer,Seat> seats = new HashMap<>();
    
    //Surge feature variables
    private AtomicInteger requestCount = new AtomicInteger(0);
    private volatile boolean surgeMode = false;

    public BookingService(){

        //Initializing with 10 seats

        for(int i=1;i<= 10;i++){

            seats.put(i,new Seat(i));
        }

    }


     @Scheduled(fixedRate = 1000)
        public void resetRequestCounter(){
            requestCount.set(0);
            surgeMode = false;
        }



    //only one thread can access at a given time

    public SeatResponse bookSeat(int seatNumber){


        int currentRequests = requestCount.incrementAndGet();

        if(currentRequests > 15){
            surgeMode = true;
            return new SeatResponse(seatNumber, "FAILED", "System under high load. Please retry.");
        }



       Seat seat = seats.get(seatNumber);

       if(seat == null){
            throw new SeatNotFoundException("Seat " + seatNumber + " does not exist");
        }
        
        synchronized(seat){



             if(!seat.isBooked()){

            seat.book();
            return new SeatResponse(seatNumber, "BOOKED", "Seat booked successfully");
        }

         
        return new SeatResponse(seatNumber, "FAILED", "Seat already booked");

    }

       
  
    }



    public List<Seat> getAllSeats(){

        return new ArrayList<>(seats.values());
    }




    public int getBookedSeats(){
    int count = 0;

    for(Seat seat : seats.values()){
        if(seat.isBooked()){
            count++;
        }
    }

        return count;
    }

    public int getAvailableSeats(){
        return seats.size() - getBookedSeats();
    }

    public int getCurrentRequests(){
        return requestCount.get();
    }

    public boolean isSurgeMode(){
        return surgeMode;
    }


    //Booking timeout 
    @Scheduled(fixedRate = 5000)
    public void releaseExpiredLocks(){

    long currentTime = System.currentTimeMillis();

    for(Seat seat : seats.values()){

        if(seat.isBooked()){

            long lockDuration = currentTime - seat.getLockTime();

            if(lockDuration > 50000){ // 50 seconds

                seat.unlock();
                
            }
        }
    }
}

    
}
