package basics.programs;

import java.util.Scanner;

public class Assignment17 {

	public static void main(String[] args) {

		System.out.println("Enter 1 for perform addition:" + " Enter 2 for perform Subtraction:"
				+ "Enter 3 for perform multiplication:" + "Enter 4 for perform division:");
		Calculator();

	}

	public static void Calculator() {
		System.out.println("What is your name? ");
		
		Scanner obj1 = new Scanner(System.in);
		String name = obj1.next();
		System.out.println("Enter your choice number from 1 to 4 ");
		int choice = obj1.nextInt();
		System.out.println("Enter 1st number: ");
		
		System.out.println("Enter 2nd number:");
		int val1 = obj1.nextInt();
		
		int val2 = obj1.nextInt();

		switch (choice) {
		case 1:
			System.out.println("addition of your numbers is : " + (val1 + val2));
			break;

		case 2:
			System.out.println("subtraction of your numbers is : " + (val1 - val2));
			break;

		case 3:
			System.out.println("multiplication of your numbers is : " + (val1 * val2));
			break;

		case 4:
			System.out.println("division of your numbers is : " + (val1 / val2));
			break;

		}

	}
}
