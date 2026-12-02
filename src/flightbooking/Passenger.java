package flightbooking;

public class Passenger {
    private String name;
    private int age;
    private String passportNumber;
    
    
    
    private String formatName(String input) {
        input = input.trim().toLowerCase();

        String[] parts = input.split("\\s+");
        StringBuilder formattedName = new StringBuilder();

        for (String part : parts) {
            formattedName.append(Character.toUpperCase(part.charAt(0)))
                         .append(part.substring(1))
                         .append(" ");
        }

        return formattedName.toString().trim();
    }
    
    
    public String getName() {

        return name;

    }

    public int getAge() {

        return age;

    }
    
    
    public void setName(String name) {

        if (name != null) {

            this.name = formatName(name);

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
    
    
    
    public String getMaskedPassportNumber() {

        if (passportNumber == null)
            return "Not Available";

        String lastTwo = passportNumber.substring(passportNumber.length() - 2);

        return "****" + lastTwo;
    }
    
    
    
    public void setPassportNumber(String passportNumber) {

        if (passportNumber != null) {

            String cleaned = passportNumber.trim().toUpperCase();

            if (cleaned.length() >= 6) {

                this.passportNumber = cleaned;

            } else {

                System.out.println("Invalid Passport Number!");
            }

        } else {

            System.out.println("Invalid Passport Number!");
        }
    }
    
    

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  Passenger p1 = new Passenger();

	        // Setting Details
	        p1.setName("VasHU DEV");
	        p1.setAge(28);
	        p1.setPassportNumber("A12345678");

	        // Getting Details
	        System.out.println("Passenger Name: " + p1.getName());
	        System.out.println("Passenger Age: " + p1.getAge());
	        System.out.println("Passport: " + p1.getMaskedPassportNumber());
		

	

	}

}
