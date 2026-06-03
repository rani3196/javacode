package basics.programs;

import java.util.Arrays;

public class Tochararray {

	public static void main(String[] args) {
		String s = "Rani";
		char [] a =s.toCharArray();
		

		/*
		for (int i = 0; i <= s.length() - 1; i++) {
			char[] a = s.toCharArray();
			System.out.println(a[i]);

		}*/
		
		System.out.println(Arrays.toString(a));
		

	}
}
