package com.itvedant.flightmodeloop.polymorphism;

public class DomesticFlight extends Flight {
	
	double taxRate = 0.05; // 5% tax
	

    public DomesticFlight() {

        System.out.println("DomesticFlight object created using zero constructor");

    }
    
 // Method Overriding

    @Override
    public double calculateFare() {

        System.out.println("Tax rate for Domestic Flight is: " + taxRate * 100 + "%");

        return baseFare + (baseFare * taxRate);

    }

	public static void main(String[] args) {
		double totalFare;
		
      DomesticFlight ds = new DomesticFlight();

      ds.flightNumber = "D123";
      ds.source = "Mumbai";
      ds.destination = "Delhi";
      ds.baseFare = 4000.00;

       totalFare = ds.calculateFare();

      System.out.println(ds);

      System.out.println("Total fare is Rs." + totalFare);

	}

}
