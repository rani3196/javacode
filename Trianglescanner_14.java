package basics.programs;
import java.util.Scanner;
public class Trianglescanner_14 {

	public static void main(String[] args) {
		area();
		circumference();

	}

	static void area() {
		Scanner obj1 = new Scanner(System.in);
		System.out.println("Enter value of b: ");
		int b = obj1.nextInt();
		System.out.println("Enter value of h: ");
		int h = obj1.nextInt();
		System.out.println("Area of traingle is:  " + 0.5 * b * h);
	}

	static void circumference() {
		Scanner obj1 = new Scanner(System.in);

		System.out.println("Enter value of a: ");
		int a = obj1.nextInt();
		System.out.println("Enter value of b: ");
		int b = obj1.nextInt();
		System.out.println("Enter value of c: ");
		int c = obj1.nextInt();
		System.out.println("Circumference of traingle is:  " + (a + b + c));
}
}
