package basics.programs;

public class Palindrome {

	public static void main(String[] args) {
		String input = "MOM";
		String output ="";
		
		
		for(int i =input.length()-1;i>=0;i--) {
			
			char c1 = input.charAt(i);
			
			output = output +c1;
		}
		
		
		
		System.out.println("input is" + input);
		System.out.println("output is" + output);
		
		if (input.equals(output)){
			
			System.out.println("String is Palindrome");
			
			
		}
		else {
			System.out.println("String is not Palindrome");
		}
		
		
		

	}

}
