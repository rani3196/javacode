package basics.programs;

public class Datatypes {

	static int a = 25000;// declare the variable a as a int and initializes its value to 10
	byte b = 127;
	static short c = 31500;
	long d = 1238956l;
	static float e = 5.12f;
	static double f = 5655.5;
	char g = 'h';
	static boolean i = true;
	String name = "Rani";

	public static void main(String[] args) {

		System.out.println("Declaration and initialization of variable a as a int " + a);
		System.out.println("Declaration and initialization of variable a as a short " + c);
		System.out.println("Declaration and initialization of variable a as a float " + e);
		System.out.println("Declaration and initialization of variable a as a double " + f);
		System.out.println("Declaration and initialization of variable a as a boolean" + i);
		Datatypes ref = new Datatypes();
		System.out.println("Declaration and initialization of variable a as a byte " + ref.b);
		System.out.println("Declaration and initialization of variable a as a long " + ref.d);
		System.out.println("Declaration and initialization of variable a as a char " + ref.g);
		System.out.println("Declaration and initialization of variable a as a String " + ref.name);
		System.out.println("End of the program");

	}
}
