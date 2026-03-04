package com.guga.SeatSync;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@EnableScheduling
@SpringBootApplication
public class SeatSyncApplication {

	public static void main(String[] args) 
	{
		SpringApplication.run(SeatSyncApplication.class, args);
	}

}
