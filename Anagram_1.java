package basics.programs;

import java.util.Arrays;

public class Anagram_1 {

	public static void main(String[] args) {

		String input = "tea";

		String output = "Eat";

		char a1[] = input.toCharArray();
		char a2[] = output.toCharArray();

		if (input.length() != output.length()) {

			System.out.println("Not anagram");
		}

		Arrays.sort(a1);
		Arrays.sort(a2);

		if (Arrays.equals(a1, a2)) {
			System.out.println(" anagram");

		} else {
			System.out.println(" not anagram");
		}

	}
}