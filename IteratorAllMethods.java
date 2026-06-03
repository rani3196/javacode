package basics.programs;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorAllMethods {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>();
		list.add("Java");
		list.add("Selenium");
		list.add("Testing");
		list.add("Framework");
		list.add("Automation");

		// iterator creation

		Iterator<String> itr = list.iterator();

		while (itr.hasNext()) {

			String value = itr.next();
			System.out.println(value);


			if (value.equals("Framework")) {

				itr.remove();
			}

		}
		System.out.println("After removal: " + list);

	}

}
