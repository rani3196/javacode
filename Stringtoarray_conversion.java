package basics.programs;

import java.util.Arrays;

public class Stringtoarray_conversion {

	public static void main(String[] args) {
		String input ="Rani";
		char a1 [] = input.toCharArray();
		
		for (int i =0;i>=input.length();i--) {
			
			
					System.out.println(i);
		}
		
		System.out.println(input);
		System.out.println(Arrays.toString(a1));
	}

}
