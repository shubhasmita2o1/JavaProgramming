package basicPrograms;

public class FactorialSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int i, fact = 1;  
	        int number = 30;
	        for (i = 1; i <= number; i++) {  
	            fact = fact * i;  
	        }  
	        System.out.println("Factorial of " + number + " is: " + fact);  
	}

}
