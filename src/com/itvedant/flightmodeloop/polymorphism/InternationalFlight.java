package com.itvedant.flightmodeloop.polymorphism;

public class InternationalFlight extends Flight {

	double taxRate = 0.10;  // 10% tax
    double visaFee = 2000;  // fixed visa fee

    public InternationalFlight() {

        System.out.println("InternationalFlight object created using zero constructor");

    }
    
    
 // Method Overriding

    @Override
    public double calculateFare() {

        System.out.println("Tax rate for International Flight is: " + taxRate * 100 + "%");

        System.out.println("Visa fee for International Flight is: " + visaFee);

        return baseFare + (baseFare * taxRate) + visaFee;

    }
    public static void main(String[] args) {

        double totalFare;

        InternationalFlight internationalFlight = new InternationalFlight();

        internationalFlight.flightNumber = "I123";
        internationalFlight.source = "Mumbai";
        internationalFlight.destination = "Dubai";
        internationalFlight.baseFare = 10000.00;

        totalFare = internationalFlight.calculateFare();

        System.out.println(internationalFlight);

        System.out.println("Total fare is Rs." + totalFare);

    }
}
