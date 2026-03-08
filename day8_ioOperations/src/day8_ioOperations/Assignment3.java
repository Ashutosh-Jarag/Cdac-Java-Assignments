package day8_ioOperations;

import java.io.*;

public class Assignment3 {
    public static void main(String[] args) {
        BufferedReader br = null;
        BufferedWriter bw = null;
        FileWriter fw = null;

        
        //  /home/ashutosh/text.txt
        
        try {
        	br = new BufferedReader(new InputStreamReader(System.in));
        	
        	System.out.println("Enter the file Name : ");
        	String Filename = br.readLine();
        	
        	System.out.println("Enter the data : ");
        	String str;
        	StringBuilder data =  new StringBuilder();
            while (!(str = br.readLine()).equals("quit")) {
            	data.append(str).append("\n");
            }
        	
            bw = new BufferedWriter(new FileWriter(Filename));
            bw.write(data.toString());
        	bw.flush();
        	
        	
        	fileReader= new  BufferedReader(new FileReader)
        	
       }catch(Exception e) {
    	   
       }
        
    }

}
