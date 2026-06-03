package basics.programs;

public class Overloading_code {

	public static void main(String[] args) {
		Overloading_code obj1 = new Overloading_code();

		obj1.addition();
		obj1.sub(25, 400);
	

	}

public void addition() {
	
	int a=20;
	int b =40;
	
	int c = a+b;
	System.out.println(c);
	
}
public  void sub(int d,int e) {
	
	int f = d -e;
	System.out.println(f);
	


}

}