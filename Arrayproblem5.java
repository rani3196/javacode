package basics.programs;

import java.util.Arrays;

public class Arrayproblem5 {

	public static void main(String[] args) {
		int [] arr1 = new int [5];
		arr1[0] =20;
		arr1[1] =21;
		arr1[2] =22;
		arr1[3] =23;
		arr1[4] =24;
		
		int [] arr2 = new int [arr1.length];
		
		arr2[0] =20;
		arr2[1] =21;
		arr2[2] =22;
		arr2[3] =23;
		arr2[4] =24;
		
		if (Arrays.equals(arr1, arr2)) {
			
			System.out.println("Both are equal");
			
		}
		
		else {
			System.out.println("Both are not equal");
			
		}

	}

}
