package basics.programs;

public class Assignment_Overloading {

	public static void add() {
		int a, b, c;
		a = 50;
		b = 10;
		c = 60;
		int SUM = a + b + c;
		System.out.println("Static method overloading , " + "Addition of three numbers is SUM = " + SUM);
	}

	public static void add(int d, int e, int f)

	{
		int SUM = f + d + e;

		System.out.println("Static method overloading, " + "Addition of three numbers is f = " + SUM);
	}

	public void sub(double d, float f) {
		double result = d - f;
		System.out.println("Nonstatic/para method overloading , " + "Subtraction of three numbers is  = " + result);
	}

	public void sub(double d, float f, int g) {
		double result = d - f - g;
		System.out.println("Nonstatic/para method overloading , " + "Subtraction of three numbers is  = " + result);
	}

	Assignment_Overloading() {
		int a;
		int b;
		a = 50;
		b = 20;
		int mul = a * b;

		System.out.println("nonparameterized Constructor overloading , " + " mul of two numbers is  = " + mul);
	}

	Assignment_Overloading(int a, int b) {

		int div = b / a;
		System.out.println("parameterized Constructor overloading , " + " division of two numbers is  = " + div);

	}

	public static void main(String[] args) {

		add();
		add(50, 50, 70);
		Assignment_Overloading obj1 = new Assignment_Overloading(10, 50);
		obj1.sub(12345.6890, 123.25f);
		obj1.sub(4567.250, 23.25f, 5);
		//Assignment_Overloading obj2 = new Assignment_Overloading(10, 50);

	}

}
