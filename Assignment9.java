package basics.programs;

import java.util.Scanner;

public class Assignment9 {

	public void userinput() {

		System.out.println("Enter your age");
		Scanner obj1 = new Scanner(System.in);
		int age = obj1.nextInt();

		if (age >= 18) {

			System.out.println("You are eligible for voting");
		}

		else {
			System.out.println("You are not eligible for voting");
		}
		obj1.close();
	}

	public static void main(String[] args) {

		Assignment9 obj2 = new Assignment9();
		obj2.userinput();

	}

}
