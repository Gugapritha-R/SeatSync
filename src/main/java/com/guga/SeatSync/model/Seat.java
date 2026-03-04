package com.guga.SeatSync.model;

public class Seat {

    private final int seatNumber;
    private boolean booked;
    private long lockTime;

    public Seat(int seatNumber){

        this.seatNumber=seatNumber;
        this.booked=false;
        this.lockTime=0;

    }

    public int getSeatNumber(){

        return seatNumber;
    }

    public boolean isBooked(){

        return booked;
    }

    public void book(){

        this.booked=true;
        this.lockTime=System.currentTimeMillis();
    }

    public long getLockTime(){

        return lockTime;
    }

    public void unlock(){

        this.booked=false;
        this.lockTime=0;
    }



    
}
