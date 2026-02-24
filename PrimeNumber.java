package basicPrograms;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=3;
		boolean prime = true;
		
		if(n<=1) {
			prime=false;
		}
		
		for(int i=2; i<= Math.sqrt(n);i++) {
			if(n%i==0) {
				prime = false;
				break;
			}
		}
		
		if(prime) {
			System.out.print(n+" is a Prime Number");
		}
		else {
			System.out.print(n+" not a prime number");
		}
	}

}
