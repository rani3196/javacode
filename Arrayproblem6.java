package basics.programs;

public class Arrayproblem6 {

	public static void main(String[] args) {
		
		double a [] = new double[5];
	 a[0] = 25;
	 a[1]=45;
	 a[2]=35;
	 a[3]=40;
	 a[4]=60;
	 
	double sum = 0;
	double avg =0;
	
	for(int i=0;i<a.length;i++) {
		
		sum = sum + a[i];
		
		
	}
	 avg = sum /a.length;
	System.out.println("avg is " + avg);
		

	}

}
