package basics.programs;

import java.util.Arrays;

public class Reverse_array {

	public static void main(String[] args) {
		int [] a1 = new int [3];
		int [] a2 = new int[a1.length];
		
		a1[0] = 10;
		a1[1] = 20;
		a1 [2] = 30;
		
		for(int i= 0, j=a1.length-1;i<a1.length;i++ ,j--) {
			
			a2[j] =a1[i];
		}
		
		System.out.println(Arrays.toString(a1));
		System.out.println(Arrays.toString(a2));
		
		
		
		
		
		
		

	}

}
