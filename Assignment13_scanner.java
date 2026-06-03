package basics.programs;

import java.util.Scanner;

public class Assignment13_scanner {

	public static void main(String[] args) {

		Scanner obj1 = new Scanner(System.in);
		System.out.println("Enter the value of radius of circle");
		int r = obj1.nextInt();
		
		System.out.println("Area of circle is " + (Math.PI * r * r));
		
		
		
		
		System.out.println("Circumference of circle is " + (2 *Math.PI * r));
		
		obj1.close();
		

	}

}
