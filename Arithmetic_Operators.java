package basics.programs;

public class Arithmetic_Operators {
	int a = 80, b = 40, c = 40;// global variable

	public static int arithmeticoperations(int a, int b) {// local variables
		int result = a + b;
		return result;

	}

	public int sub() {

		int c = a - b;
		return c;
	}

	public int mul() {
		int c = a * b;
		return c;
	}

	public int div() {
		int c = a / b;
		return c;
	}

	public int remainder() {
		int c = a % b;
		return c;
	}

	public static void main(String[] args) {

		Arithmetic_Operators obj1 = new Arithmetic_Operators();
		System.out.println("Addition of numbers is " + " " + arithmeticoperations(10, 80));
		System.out.println("Subtraction of numbers is " + " " + obj1.sub());
		System.out.println("Multiplication of numbers is " + " " + obj1.mul());
		System.out.println("Division of numbers is " + " " + obj1.div());
		System.out.println("Remainder of numbers is " + " " + obj1.remainder());

	}

}
