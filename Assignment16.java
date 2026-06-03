package basics.programs;

import java.util.Scanner;

public class Assignment16 {

	public static void main(String[] args) {
		areaCircumeference();

	}

	static void areaCircumeference() {
		Scanner obj1 = new Scanner(System.in);
		System.out.println("Enter value of s: ");
		int s = obj1.nextInt();
		
		System.out.println("Area of square is:  " + (s*s));
		System.out.println("circumference of square is:  " + (4*s));

	}

}
