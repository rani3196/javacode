package basics.programs;

public class StringBuffer2 {

	public static void main(String[] args) {
		StringBuffer sb1 = new StringBuffer("Automation");
		
		sb1.append(" Testing");
		System.out.println(sb1);
		
		sb1.insert(10," java");
		System.out.println(sb1);
		
		sb1.delete(11, 15);
		System.out.println(sb1);
		
		sb1.replace(12, 19, "TESTNG1");
		System.out.println(sb1);
		
		sb1.reverse();
		System.out.println(sb1);
	}
	

}
