package basics.programs;

public class Reversestring_interview {

	public static void main(String[] args) {
		 String input ="Auto";// total length is 4 and total indexing value is 3)
		 String output = "";
		  for(int i=input.length()-1;i>=0;i--) 
		  {
			char c1 = input.charAt(i);
			 output = output + c1;
				
		  }
		  System.out.println("Input string is:"   + input);
		  System.out.println("Reverse output string is :"   + output);
		 }
	}
