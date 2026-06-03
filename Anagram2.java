package basics.programs;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Anagram2 {

	public static void main(String[] args) {
		String S1 ="listen";
		String S2 ="silent";

	char a1 [] = 	S1.toCharArray();
	char a2 [] = 	S2.toCharArray();
	
		
		
		if(S1.length()!=S2.length()) {
			
			System.out.println("Given string is not anagram");
		}
		
		Arrays.sort(a1);
		Arrays.sort(a2);
		
		if(Arrays.equals(a1,a2)) {
			System.out.println("Given string is an anagram");
		}
		
		else {
			System.out.println("Given string is not an anagram");
		}
		
		System.out.println(Arrays.toString(a1));
		System.out.println(Arrays.toString(a2));	
		

	}

}
