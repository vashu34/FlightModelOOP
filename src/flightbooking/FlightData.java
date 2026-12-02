package flightbooking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDateTime;

public class FlightData {

	public static void main(String[] args) {

		ArrayList<Flight> flights = new ArrayList<>();
		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println();
			System.out.println("*** Flight Data Management ***");
			System.out.println("Please enter your choice");
			System.out.println("1. Add Flight Data");
			System.out.println("2. Search Flight");
			System.out.println("3. Show all Flights");
			System.out.println("4. Update Flight Data");
			System.out.println("5. Delete Flight Data");
			System.out.println("6. Exit the application");

			int choice = sc.nextInt();

			String flightNo, airlineName, source, destination, duration;
			LocalDateTime departure, arrival;
			double ticketPrice;

			switch (choice) {

			case 1: // Add Flight Data

				System.out.println("Enter the Flight number, Airline name, Source and destination");

				flightNo = sc.next();
				airlineName = sc.next();
				source = sc.next();
				destination = sc.next();

				System.out.println("Please enter the departure and arrival in the format: yyyy-mm-ddThh:mm");

				sc.nextLine();

				departure = LocalDateTime.parse(sc.nextLine());
				arrival = LocalDateTime.parse(sc.nextLine());

				System.out.println("Please enter the duration");
				duration = sc.nextLine();

				System.out.println("Enter the ticket price");
				ticketPrice = sc.nextDouble();

				Flight flight = new Flight(flightNo, airlineName, source, destination, duration, departure, arrival,
						ticketPrice);

				flights.add(flight);

				System.out.println(flight);
				System.out.println("Flight added successfully!!");

				break;

			case 2: // Search Flight

				System.out.println("Please enter the source and destination");

				source = sc.next();
				destination = sc.next();

				List<Flight> requiredFlights = flights.stream()
						.filter(f -> f.source.equals(source) && f.destination.equals(destination)).toList();

				if (requiredFlights.size() > 0)
					requiredFlights.forEach(f -> System.out.println(f));
				else
					System.err.println("Sorry, no such flight available");

				break;

			case 3: // Show all Flights

				if (flights.size() > 0) {

					System.out.println("*** All Flight Details ***");

					flights.forEach(flightObject -> System.out.println(flightObject));

				} else {

					System.err.println("Sorry, no flight data available.");
				}

				break;

			case 4: // Update Flight Data

				// display all flights first
				System.out.println("*** Flight Details ***");

				flights.forEach(flightObject -> System.out.println(flightObject));

				System.out.println("Please select the flight no, to update");

				flightNo = sc.next();

				int index = -1;

				for (int i = 0; i < flights.size(); i++) {

					if (flights.get(i).flightNo.equals(flightNo)) {
						index = i;
					}
				}

				if (index != -1) {

					System.out.println("Enter the Airline name, Source and destination");

					airlineName = sc.next();
					source = sc.next();
					destination = sc.next();

					System.out.println("Please enter the departure and arrival in the format: yyyy-mm-ddThh:mm");

					sc.nextLine();

					departure = LocalDateTime.parse(sc.nextLine());
					arrival = LocalDateTime.parse(sc.nextLine());

					System.out.println("Please enter the duration");

					duration = sc.nextLine();

					System.out.println("Enter the ticket price");

					ticketPrice = sc.nextDouble();

					Flight updatedFlight = new Flight(flightNo, airlineName, source, destination, duration, departure,
							arrival, ticketPrice);

					flights.set(index, updatedFlight);

					System.out.println("Flight data updated successfully!!");

				} else {

					System.err.println("could not get the required flight details");
				}

				break;

			case 5: // Delete Flight Data

				// display all flights first
				System.out.println("*** Flight Details ***");

				flights.forEach(flightObject -> System.out.println(flightObject));

				System.out.println("Please select the flight no, to delete");

				flightNo = sc.next();

				index = -1;

				for (int i = 0; i < flights.size(); i++) {

					if (flights.get(i).flightNo.equals(flightNo)) {
						index = i;
					}
				}

				if (index != -1) {

					// if the flight is found, delete it
					flights.remove(index);

					System.out.println("Flight deleted successfully!!");

				} else {

					System.err.println("could not delete the flight details");
				}

				break;

			case 6: // Exit the application

				System.out.println("Thank you for using SkyReserve application.");
				System.exit(0);
				break;

			default:
				System.out.println("Please enter the choice between 1 to 6");

			}
		}

	}
}