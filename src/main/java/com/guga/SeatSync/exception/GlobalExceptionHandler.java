package com.guga.SeatSync.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.guga.SeatSync.dto.SeatResponse;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(SeatNotFoundException.class)
    public ResponseEntity<SeatResponse> handleSeatNotFound(SeatNotFoundException ex){

        SeatResponse response = new  SeatResponse(

            -1,"FAILED",ex.getMessage()
        );
        
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }
}
