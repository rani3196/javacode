package basics.programs;

public class Staticmethod {
	static int a, b, sum,diff;

	public static void addition() {

		a = 25;
		b = 45;
		sum = a + b;

	}
	public static void sub() {

		a = 75;
		b = 45;
		diff = a - b;

}

	public static void main(String[] args) {

		addition();
		sub();
		System.out.println("Inside a static method. addtion of two variables is " + sum);
		System.out.println("Inside a static method. sub of two variables is " + diff);
	}
	
}

