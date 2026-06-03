package basics.programs;

public class Reverstring_Palindrome {

	public static void main(String[] args) {
		
		String input = "Rani";
		String output = "";
		
		for(int i =input.length()-1;i>=0;i--) {
			
			char c1 = input.charAt(i);
			output = output+c1;
			
			
		}
		
		System.out.println(input);
		System.out.println(output);
		
		if(input.equals(output))
		{
			System.out.println(input + " is palindrome");
		}
		else {
			System.out.println(input + " is not palindrome");
			
		}

	}
}


