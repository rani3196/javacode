package basics.programs;

import java.util.Arrays;
import java.util.Scanner;

public class Arrayproblem2 {

	public static void main(String[] args) {

		Scanner obj1 = new Scanner(System.in);

		System.out.println("Please enter the size of your array");
		int[] rollno = new int[obj1.nextInt()];

		for (int i = 0; i < rollno.length; i++) {

			System.out.println("Enter your array value at indexing value at position : " + i);
			rollno[i] = obj1.nextInt();

		}
		System.out.println("Your Final Array is");
		System.out.println(Arrays.toString(rollno));
		System.out.println("End of array");
		obj1.close();

	}
}
