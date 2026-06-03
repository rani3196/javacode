package basics.programs;

import java.util.Arrays;

public class ReverseArray {

	public static void main(String[] args) {
	int arr1[] = new int[3];
	int arr2[] = new int[arr1.length];
	arr1[0] =20;
	arr1[1] =21;
	arr1[2] =22;
	 for(int i=0,j=0; i>=arr1.length;  i++ ,j++) {
		 
		 arr2[j] = arr1[i];
		 
		 
	 }
System.out.println("input arrray " + Arrays.toString(arr1));
System.out.println("output arrray " + Arrays.toString(arr2));
	}

}
