package day7_registration;


class InvalidCOuntryException extends Exception{
	
	public InvalidCOuntryException() {
		System.out.println("Invalid Coutry");
	}
	
}

public class UserRegistration {
	
	private String userName;
	private String userCountry;
	
	public UserRegistration() {
		this.userName = userName;
		this.userCountry = userCountry;
	}
	
	void registerUser(String userName, String userCountry) throws InvalidCOuntryException {
		if(!userCountry	.equals("India")) {
			throw new InvalidCOuntryException(); 
		}else {
			System.out.println("Done");
		}
	}
	
	public static void main(String[] args) {
		UserRegistration u1 = new UserRegistration();
		
		try {
			u1.registerUser("Dalla","US");
		}
		catch(InvalidCOuntryException e){
			System.out.println(e);
			
		}
	}


}
