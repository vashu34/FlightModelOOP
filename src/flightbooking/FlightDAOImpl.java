package flightbooking;
 
import com.itvedant.flightmodeloop.polymorphism.Flight;
public class FlightDAOImpl implements FlightDAO {
	
	   Flight [] flights = new Flight[10];
	      int index = 0;
	
    @Override
    public void addFlight(Flight flight) {
        flights[index] =  flight;
        index++;
        System.out.println("flight added");

    }

    @Override
    public void showAllFlights() {
       for(int i = 0; i < index; i++) {
    	   System.out.println(flights[i]+ " Fare" + flights[i].calculateFare());
       }

    }

    @Override
    public Flight searchFlight(String flightNumber) {
    	  for (int i = 0; i < index; i++) {

    	        if (flights[i].flightNumber.equals(flightNumber)) {
    	            return flights[i];
    	        }
    	    }

    	    return null;
    }
    
    

    @Override
    public void deleteFlight(String flightNumber) {
    	 for (int i = 0; i < index; i++) {

    	        if (flights[i].flightNumber.equals(flightNumber)) {

    	            for (int j = i; j < index - 1; j++) {
    	                flights[j] = flights[j + 1];
    	            }

    	            index--;
    	            System.out.println("Flight deleted!");
    	            return;
    	        }
    	    }

    	    System.out.println("Flight not found!");
    }


	public static void main(String[] args) {
		// TODO Auto-generated method stub
   
      
		
	}
	


}
