package basics.programs;

import java.util.Scanner;

public class Assignment15 {

	public static void main(String[] args) {
		areaCircumeference();

	}

	static void areaCircumeference() {
		Scanner obj1 = new Scanner(System.in);
		System.out.println("Enter value of l: ");
		int l = obj1.nextInt();
		System.out.println("Enter value of w: ");
		int w = obj1.nextInt();
		System.out.println("Area of rectangle is:  " + (l * w));
		System.out.println("circumference of rectangle is:  " + 2 * (l + w));

	}

}
