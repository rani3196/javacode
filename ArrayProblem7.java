package basics.programs;

public class ArrayProblem7 {

	public static void main(String[] args) {
		
		int array1 [] = new int [5];
		array1 [0] = 25;
		array1 [1] = 50;
		array1 [2] = 75;
		array1 [3] = 50;
		array1 [4] = 100;
		int numberTocheck = 100;
		
		for(int i=0;i<array1.length;i++) {
			
			if (numberTocheck==array1[i]) {
				System.out.println("100 is a part of array");
				System.out.println("index value for 100 is " + i);
				}
			
			}
			
		}
		
		
		
		
		

	}


