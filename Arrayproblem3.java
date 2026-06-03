package basics.programs;

import java.util.Arrays;
import java.util.Scanner;

public class Arrayproblem3 {

	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);
		System.out.println("please enter size of array");
		int [] arr1 = new int[obj.nextInt()];
		int [] arr2 = new int [arr1.length];
		
		
		for(int i=0;i<arr1.length;i++) {
			
			System.out.println("Please enter the value of arrat at position : "+ i);
			arr1[i] = obj.nextInt();
			arr2[i] = arr1[i];
		}
		
		System.out.print("Input array is:=>");
		System.out.println(Arrays.toString(arr1));
		System.out.print("Output array is:=>");
		System.out.println(Arrays.toString(arr2));
		obj.close();

	}

}
