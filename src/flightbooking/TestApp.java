package flightbooking;

import com.itvedant.flightmodeloop.polymorphism.DomesticFlight;
import com.itvedant.flightmodeloop.polymorphism.Flight;
import com.itvedant.flightmodeloop.polymorphism.InternationalFlight;

public class TestApp {

	public static void main(String[] args) {
		FlightDAO dao = new FlightDAOImpl();
		Flight f1 = new DomesticFlight();
		f1.flightNumber = "D101";
		f1.source = "Delhi";
		f1.destination = "mumbai";
		f1.baseFare = 5000;
		
		
		dao.addFlight(f1);
	
		dao.showAllFlights();

	}

}
