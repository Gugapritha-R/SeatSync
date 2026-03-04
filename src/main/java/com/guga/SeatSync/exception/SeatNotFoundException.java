package com.guga.SeatSync.exception;

public class SeatNotFoundException extends RuntimeException {

    public SeatNotFoundException(String message){

        super(message); // this one calls the constructor in RuntimeException class and passes the given value;
    }


    
}
