package basics.programs;

import java.util.ArrayList;
import java.util.ListIterator;

public class Listiterator2 {

	public static void main(String[] args) {
	ArrayList <String> list = new ArrayList<>();
	list.add("Selenium");
	list.add("Automation");
	list.add("Framework");
	
	ListIterator<String> litr = list.listIterator();
	System.out.println("Forward traversal array");
	while(litr.hasNext()) {
		int index = litr.nextIndex();
		String value =litr.next();
		
		
		
		if (value.equals("Framework")) {
			
			litr.add("Testing");
			litr.previous();
			
			
		}
		System.out.println(index + " " + value);	
		
		
	}
	
	System.out.println("Backward traversal array");
	while(litr.hasPrevious()) {
		int index = litr.previousIndex();
		String value =litr.previous();
		
		
		
		if (value.equals("Selenium")) {
			
			litr.set("Manual");
			value= "Manual";
			
			
			
			
		}
		System.out.println(index + " " + value);
		
		
	}



	}

}
