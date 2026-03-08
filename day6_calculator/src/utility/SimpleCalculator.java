package utility;

public class SimpleCalculator implements Calculator{

	public SimpleCalculator() {
		super();
	}

	@Override
	public double add(int a, int b) {
		return a+b;
	}

	@Override
	public double sub(int a, int b) {
		return a-b;
	}

	@Override
	public double mul(int a, int b) {
		return a*b;
	}

	@Override
	public double div(int a, int b) {
		return a/b;
	}

}
