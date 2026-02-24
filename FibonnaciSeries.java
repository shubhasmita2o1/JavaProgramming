package basicPrograms;

public class FibonnaciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int f0=0;
		int f1=1;
		int f2;
		int n=10;
		
		System.out.print(f0+" "+f1);
		for(int i=2;i<n;i++) {
			f2=f0+f1;
			System.err.print(" "+f2);
			f0=f1;
			f1=f2;
		}
	}

}
