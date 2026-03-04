package com.guga.SeatSync.dto;

public class SeatResponse {

    private int seatNumber;
    private String status;
    private String message;


    public SeatResponse(int seatNumber, String status , String message){

        this.seatNumber=seatNumber;
        this.status=status;
        this.message=message;

    }


    public int getSeatNumber(){

        return seatNumber;
    }

    public String getStatus(){

        return status;
    }

    public String getMessage(){


        return message;
    }
    
}
