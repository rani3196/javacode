package basics.programs;

import java.util.Scanner;

public class Assignment21 {

	public static void main(String[] args) {
		Student();
	}
	
	public static void Student() {
		for(double student =1;student<=10;student++) 
		{
			System.out.println("Enter your name? ");
		Scanner obj1 =new Scanner(System.in);
		String name =obj1.next();
		System.out.println("Enter 1st number for addition");
		double choice = obj1.nextDouble();
		System.out.println("Enter 2nd number for addition");
		double choice2 = obj1.nextInt();
		System.out.println("addition of your two numbers is- :" + ( choice+choice2));
		
	
	
	
		}
	}

}
