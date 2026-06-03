package basics.programs;

import java.util.ArrayList;
import java.util.ListIterator;

public class Listiterator {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		list.add("Java");
		list.add("Automaton");
		list.add("Manual");
		list.add("Python");
		System.out.println("Forward reversal array");

		ListIterator<String> litr = list.listIterator();
		while (litr.hasNext()) {

			int index = litr.nextIndex();
			String value = litr.next();
			System.out.println(index + " : " + value);

			if (value.equals("Automaton")) {
				litr.add("Framework");
				litr.previous();
				System.out.println("After adding " + value);

			}

		}
		System.out.println("Backward reversal array");
		while (litr.hasPrevious()) {

			int index = litr.previousIndex();
			String value = litr.previous();

			if (value.equals("Manual")) {
				litr.set("ManualTesting");
				value = "ManualTesting";

			}
			System.out.println(index + " : " + value);
		}

	}

}
