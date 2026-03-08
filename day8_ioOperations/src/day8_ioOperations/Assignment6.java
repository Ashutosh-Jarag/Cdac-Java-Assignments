package day8_ioOperations;
import java.io.*;
public class Assignment6 {
	
	public static void main(String []args) throws Exception{
		BufferedReader br = new BufferedReader(new FileReader("filepath"));
		
		String line;
		int lineno= 0;
		int maxchars = 0;
		int maxlineno=0;
		String maxline="";
		
		while((line = br.readLine())!=null) {
			lineno++;
			if(line.length()>maxchars) {
				maxchars = line.length();
				maxlineno = lineno;
				maxline = line;
				
			}

			
		}
		br.close();
		System.out.println(maxline);
		
	}

}
