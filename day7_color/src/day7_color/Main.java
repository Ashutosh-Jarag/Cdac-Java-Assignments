package day7_color;

class InvalidColorException extends Exception {
    public InvalidColorException(String message) {
        super(message);
    }
    public InvalidColorException() {
        super("Invalid RGB values! Each value must be between 0 and 255.");
    }
}

class Color{
	
	private int r;
	private int g;
	private int b;
	
	
	public Color() {
		this.r=0;
		this.g=0;
		this.b=0;
	}
	
	public Color(int r, int g, int b) {
		
		this.r=r;
		this.g=g;
		this.b=b;	
	}
	
	public String toString(){
		
		if(r==0 && g==0 && b==0) {
			return "Black";			
		}else if(r == 255 && g == 255 && b == 255){
			return "White";
		}else if(r == 255 && g == 0 && b == 0) {
			return "Red";
		}else if(r == 0 && g == 0 && b ==256) {
			return "Green";
		}else if(r == 0   && g == 0   && b == 255) {
			return "Blue";
		}
			throw new InvalidColorException("Not Valid");		
	}

}

public class Main {
	
	public static void main(String[] args) {
		Color c1 = new Color(255,0,0);
		try {
		    System.out.println(c1);
		} catch (IllegalArgumentException e) {
		    System.out.println("Error: " + e.getMessage());
		}
		
		
		
	}


	
}
