package basics.programs;

import java.util.ArrayList;
import java.util.Iterator;

public class Iteratorallmethods_2 {

	public static void main(String[] args) {// itr.hasNext(),Next(),remove() methods
		ArrayList<String>  list =new ArrayList();
		
		list.add("Java");
		list.add("Selenium");
		list.add("Automation");
		
		Iterator<String> itr = list.iterator();
		
		while(itr.hasNext()) {
			
			String value = itr.next();
			System.out.println(value);
			
			if(value.equals("Java")) {
				
				itr.remove();
				
				
			}
			
				}
		System.out.println("After removal list is" + list);
		
		
		

	}

}
