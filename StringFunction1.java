package basics.programs;

import java.util.Arrays;

public class StringFunction1 {

	public static void main(String[] args) {
		
String input = "Rani Aniket Dhaybar-Kakade ";

String[] s1  = input.split(" ");
String[] s2  = input.split(" " , 3);

System.out.println(Arrays.toString(s2));
	}

}
