package day8_ioOperations;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader; 	

public class Assignment2 {
	
	public static void main (String[]args) {
		BufferedReader br = null;
	
		try { 
			br = new BufferedReader(new InputStreamReader(System.in));
			String str="", chars="";
			int maxline = 0;
			
			System.out.println("Entere the String");
            while (!(str = br.readLine()).equals("quit")) {
            	chars+=str+"\n";
            	if(str.length()>maxline) {
            		maxline = str.length();

            		
            	}
            
            	
            }
            System.out.println(chars);
            System.out.println(maxline);

		}catch(IOException e) {
			e.printStackTrace();
			
		}
		
		
		
	}

}
