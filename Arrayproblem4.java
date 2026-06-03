package basics.programs;

import java.util.Arrays;
import java.util.Scanner;

public class Arrayproblem4 {

	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		System.out.println("Enter size of array");
		int arr1[] =new int[obj.nextInt()];
		int arr2[] =new int[ arr1.length];
		
		
		for(int i=0 ,j=arr1.length-1;i<=arr1.length-1;i++,j--) {
			
			System.out.println("Array value at indexing postion of i" + i);
			arr1[i] =obj.nextInt();
			
			arr2[j] = arr1[i];
		
			
		}
		
		System.out.println("Original array : " + Arrays.toString(arr1));
		
		System.out.println("Reverse array : " + Arrays.toString(arr2)); 
	}

}
