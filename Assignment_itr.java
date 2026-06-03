package basics.programs;

import java.util.ArrayList;
import java.util.Iterator;



public class Assignment_itr {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("Java");
		list.add("Selenium");
		list.add("Automation");
		
		
		Iterator<String> itr1 = list.iterator();
		
		while(itr1.hasNext()) {
			
			String value = itr1.next();
			System.out.println(value);
		}
		
		
		

	}

}
