package flightbooking;
import com.itvedant.flightmodeloop.polymorphism.Flight;

public interface FlightDAO {

	 void addFlight(Flight flight);

	    void showAllFlights();

	    Flight searchFlight(String flightNumber);

	    void deleteFlight(String flightNumber);

}
