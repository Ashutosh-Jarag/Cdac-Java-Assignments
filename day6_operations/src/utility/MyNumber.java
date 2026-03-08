package utility;

import operations.*;

public class MyNumber implements BasicintOperations, AdvintOperations {

	private int num;
	
	public MyNumber(int num) {
		this.num = num;
		
	}
	
	@Override
	public boolean isEven(int num) {
		return num % 2 == 0;
	}

	@Override
	public boolean isOdd(int num) {
		return num % 2 !=0;
	}

	@Override
	public boolean isPrime(int num) {
		if(num <= 1) return false;
		
		for (int i = 2; i <= num; i++) {
			if(num%i == 0)
				return false;
		}
		return true;
	}

	@Override
	public double calFactorial(int num) {
		double fact = 1;
		for ( int i = 1; i <= num; i++) {
			fact *= i;
		}
		
		return fact;
	}

}
