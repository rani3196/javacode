package basics.programs;

import java.util.Arrays;

public class ArrayProblem8 {

	public static void main(String[] args) {
	String a = "saw"; 
	String b="was";

	if(a.length()!=b.length()) {
		
		System.out.println("Not anagram");
		
		
}
	else {
		System.out.println("Given string is anagram");
		char c1 [] =a.toCharArray();
		char c2 [] =b.toCharArray();
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		System.out.println(Arrays.toString(c1));
		System.out.println(Arrays.toString(c2));
	}
	} 

}
