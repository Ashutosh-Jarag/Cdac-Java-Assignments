package shapes;

public class Circle implements Drawable {
	
	double radius;
	
	
	public Circle(double radius){
		this.radius = radius;
	}

	@Override
	public void draw() {
		System.out.println("Drawing Circle *********** ");
		
	}

	@Override
	public void area() {
		System.out.println("Area of the circle is :" +  pi*radius*radius);
		
	}
}
