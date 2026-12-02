package flightbooking;

public class Passenger2 {
    private String name;
    private int age;
    private String passportNumber;
    
    public String getName() {

        return name;

    }

    public int getAge() {

        return age;

    }
    
    
    public void setName(String name) {

        if (name != null) {

            this.name = name;

        } else {

            System.out.println("Invalid Name!");

        }
    }

    public void setAge(int age) {

        if (age > 0 && age < 120) {

            this.age = age;

        } else {

            System.out.println("Invalid Age!");

        }
    }
    
    
    
    public String getPassportNumber() {

        if (passportNumber != null) {

            return "Hidden for security";

        }

        return "Not Available";
    }
    
    
    
    public void setPassportNumber(String passportNumber) {

        if (passportNumber != null && passportNumber.length() >= 6) {

            this.passportNumber = passportNumber;

        } else {

            System.out.println("Invalid Passport Number!");

        }
    }
    
    

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  Passenger2 p1 = new Passenger2();

	        // Setting Details
	        p1.setName("Pravin");
	        p1.setAge(28);
	        p1.setPassportNumber("A12345678");

	        // Getting Details
	        System.out.println("Passenger Name: " + p1.getName());
	        System.out.println("Passenger Age: " + p1.getAge());
	        System.out.println("Passport: " + p1.getPassportNumber());
		

	

	}

}
