package defaultPackage;

import shapes.*;

public class Main {
	public static void main(String[] args) {
		
		Drawable[] d1  = new Drawable[2];
		
		d1[0] =  new Circle(10);
		d1[1] =  new Rectangle(12,12);
		
		for(Drawable d : d1) {
			System.out.println("*************************");
			d.draw();
			d.area();
			
		}
		
		
	}

}
