package flightbooking;

import java.util.InputMismatchException;
import java.util.Scanner;

class InvalidPassportNumber extends Exception {

	public InvalidPassportNumber(String message) {
		super(message);
	}
}

class PassengerThree {

	private String name;
	private int age;
	private String passportNumber;

	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setPassportNumber(String passportNumber) throws InvalidPassportNumber {
		if (passportNumber.length() == 7) {
			this.passportNumber = passportNumber;
		} else {
			throw new InvalidPassportNumber("Passport Number is not set, as it is invalid.");
		}
	}

	@Override
	public String toString() {
		return "Passenger [name=" + name + ", age=" + age + ", passportNumber=" + passportNumber + "]";
	}
}

public class PassengerData {

	public static void main(String[] args) {

		System.out.println("Please enter the passenger data as per the guidelines below");
		System.out.println("Please enter the name as- First name middle name surname");

		String name = " ";
		String passportNumber = " ";
		int age = 0;

		Scanner sc = new Scanner(System.in);

//         sc.nextLine();
		try {
			name = sc.nextLine();
			System.out.println("Please enter the valid passport number");
			passportNumber = sc.next();
			System.out.println("Please enter the age in number");
			age = sc.nextInt();
			sc.close();

			PassengerThree p = new PassengerThree();
			p.setName(name);
			p.setAge(age);
			p.setPassportNumber(passportNumber);

			System.out.println(p);
		} catch (InputMismatchException e) {
			// TODO: handle exception
			System.err.println("please enter the valid input age");
			System.err.println("Setting age as 0");
		} catch (InvalidPassportNumber e) {
			System.err.println(e.getMessage());
		}

	}
}
