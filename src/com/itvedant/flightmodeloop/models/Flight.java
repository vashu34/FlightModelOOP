package com.itvedant.flightmodeloop.models;

import java.util.Scanner;

public class Flight {
    String airlineName, source, destination, duration;

    double ticketPrice;

    
    public Flight() {

        System.out.println("Flight object created using zero constructor");

    }
      
    Flight(String airlineName, String source, String destination, String duration, double ticketPrice) {

        this.airlineName = airlineName;
        this.source = source;
        this.destination = destination;
        this.duration = duration;
        this.ticketPrice = ticketPrice;

        System.out.println("Flight object created and initialized using parameterized constructor");
    }
    
    
    void setFlightDetails() {

        // Define the scanner object to accept input from the user
        // and set the instance variable

        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter flight details: airlineName, source, destination, duration and ticket price");

        this.airlineName = sc.next();
        this.source = sc.next();
        this.destination = sc.next();
        this.duration = sc.next();
        this.ticketPrice = sc.nextDouble();

        sc.close();
    }
    
    void displayFlightDetails() {

        System.out.println("***Flight Details***");

        System.out.println("Airline Name: " + airlineName);

        System.out.println("Source: " + source);

        System.out.println("Destination: " + destination);

        System.out.println("Duration: " + duration);

        System.out.println("Ticket Price: " + ticketPrice);

    }
    
    public String toString() {

        return "Flight [airlineName=" + airlineName
                + ", source=" + source
                + ", destination=" + destination
                + ", duration=" + duration
                + ", ticketPrice=" + ticketPrice + "]";

    }
    
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Flight flight = new Flight();
       
//		flight.setFlightDetails();
//		 flight.displayFlightDetails();
		
		Flight f2 = new Flight("Indigo", "Mumbai", "Dubai", "2:30hrs", 10000);

		System.out.println(f2);
		
		
		
	}

}
