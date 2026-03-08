package codes;

public class IsPrime {

	public static void main(String[] args) {
		int n = 1;
		boolean isPrime = true;
		
		if (n <=1) {
			isPrime =  false;
		}
		for(int i = 2;i<n;i++) {
			if (n%i==0) {
				isPrime = false;
				break;
			}
		}
		
		if(isPrime) {
			System.out.println("Prime number");
		}else {
			System.out.println("Not a prime number");
		}
		

	}

}
