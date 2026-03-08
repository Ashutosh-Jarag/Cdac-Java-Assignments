package day8_ioOperations;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Assignment1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new InputStreamReader(System.in));
            String str;
            System.out.print("Enter a number (or 'quit' to stop): ");
            while (!(str = br.readLine()).equals("quit")) {
                try {
                    int num = Integer.parseInt(str);
                    String factors = "";
                    for (int i = 1; i <= num; i++) {
                        if (num % i == 0) {
                            factors += i + " ";
                        }
                    }
                    System.out.println("Factors: " + factors);
                } catch (NumberFormatException e) {
                    System.out.println("Not a number, try again.");
                }
                System.out.print("Enter a number (or 'quit' to stop): ");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (br != null) br.close();
            } catch (Exception e) {
                System.out.println("Error closing reader.");
            }
        }
    }
}