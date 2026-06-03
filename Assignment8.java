package basics.programs;

public class Assignment8 {
 int a = 98 , b= 48;
 
 public void addition() {
	 
	 if ((a<=b)|| (b<=a)  )
	 {
		System.out.println("As one condition is true so if block will exceute for OR logical operator"); 
	 }
	 
	 else {
		 
		 System.out.println("As both condition are false so else block will exceute for OR logical operator");
	 }
 }
 
public void additionwithnot() {
	 
	 if (!(a>=b)|| !(b<a)  )
	 {
		System.out.println("As one condition is true so if block will exceute for OR logical operator"); 
	 }
	 
	 else {
		 
		 System.out.println("As both condition are true but as we use not operator output 1 will be 0 so else block will exceute for OR logical operator");
	 }
 }
 
public void multiplication() {
	 
	 if ((a<=b) && (b<=a)  )
	 {
		System.out.println("As one condition is true so if block will not exceute for AND logical operator"); 
	 }
	 
	 else {
		 
		 System.out.println("As one condition is true so else block will exceute for AND logical operator");
	 }
}

public void multiplicationwithnot() {
	 
	 if (!(a>=b)&& !(b>=105)  )
	 {
		System.out.println("As both conditions are true but we use not operator so if block will not exceute for AND logical operator"); 
	 }
	 
	 else {
		 
		 System.out.println("As both condition are false as we use not operator so else block will exceute for OR logical operator");
	 }
}

	public static void main(String[] args) {
		
		Assignment8 obj1 = new Assignment8();
		obj1.addition();
		obj1.additionwithnot();
		obj1.multiplication();
		obj1.multiplicationwithnot();
		
		 

	}

}
