package basics.programs;

public class StringBuffer_1 {

	public static void main(String[] args) {
		StringBuffer sb1 = new StringBuffer("Automation");
		System.out.println(sb1);
		
		//append
		sb1.append("Testing");
		System.out.println(sb1);
		
		//insert
		
		sb1.insert( 10, " Project ");
		System.out.println(sb1);
		
		sb1.delete(10 , 18);
		System.out.println(sb1);
		
		sb1.replace(11,18,"Framework");
		System.out.println(sb1);
		
		sb1.reverse();
		System.out.println(sb1);
		
		
	}

}
