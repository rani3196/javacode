package basics.programs;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIterator_2 {

	public static void main(String[] args) {

		ArrayList<String> list = new ArrayList<>();
		list.add("Java");
		list.add("Selenium");
		list.add("Automation");

		ListIterator<String> liitr = list.listIterator();

		while (liitr.hasNext()) {

			int index = liitr.nextIndex();
			String value = liitr.next();
			System.out.println("list is " + index + ":" + value);

			if (value.equals("Selenium")) {
				liitr.set("Manual");

			}

		}

		System.out.println("new list " + list);
		
		while (liitr.hasPrevious()) {

			int index = liitr.previousIndex();
			String value = liitr.previous();
			System.out.println("list is " + index + ":" + value);

			if (value.equals("Manual")) {
				liitr.add("batch");

			}

		}

		System.out.println("new list " + list);

	}



	}

	

