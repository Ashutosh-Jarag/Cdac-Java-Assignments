package day7_userPwd;

import java.util.Scanner;


class PassWordTooShortException extends Exception{

	public PassWordTooShortException() {
		System.out.println("Enter the password more than 8 characters");		

		
	}
}

class PassWordTooLongException extends Exception{
	
	public PassWordTooLongException() {
		System.out.println("Enter the password less than 8 characters");		
		
	}
	
}

class InvalidPasswordException extends Exception{
	public InvalidPasswordException(String  msg) {
		super(msg);
	}
}

class pwd {
	
}

public class Main {
	public static void main(String [] args) {
		
        Scanner sc = new Scanner(System.in);
      
        

        
        try {
        	System.out.print("Enter the passwword : ");
        	String pwd = sc.nextLine();
        	
        	if(pwd.length()>12) {
        		throw new PassWordTooLongException();
        	}else if(pwd.length()<8) {
        		throw new PassWordTooShortException();
        	}else 
        		System.out.println(pwd);
        	
        	
        	
        	
        }catch(PassWordTooLongException e) {
        	
        
        	
        }catch(PassWordTooShortException e) {
        	
        }
		
	}

}
