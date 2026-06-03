package basics.programs;


import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class Mapmethods {
//put,get,containsKey,containsValue,size,keySet,values,entrySet,isEmpty,remove,clear
	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "Java");
		map.put(2, "Selenium");
		map.put(3, "AUtomation");
		
		Collection <String> values = map.values();
		Set <Integer> keys = map.keySet();
		
		Iterator <String>itr1 = values.iterator();
		Iterator <Integer>itr2 = keys.iterator();
		
		while(itr1.hasNext()) {
			
			String value = itr1.next();
			
			System.out.println(value);
		}
		
while(itr2.hasNext()) {
			
			Integer Keys = itr2.next();
			
			System.out.println(Keys);
		}
	}
	}
	/*	Map<Integer, String> map = new HashMap();
		map.put(1, "Java");
		map.put(2, "Selenium");
		map.put(3, "Automation");

		Collection<String> values = map.values();
		Set<Integer> keys = map.keySet();

		Iterator<String> itr = values.iterator();
		Iterator<Integer> itr1 = keys.iterator();

		while (itr.hasNext()) {

			String value = itr.next();
			System.out.println(value);
		}

		while (itr1.hasNext()) {
			Integer key = itr1.next();
			System.out.println(key);
		}

	}/*

}
/*
 * System.out.println(map); System.out.println(map.get(1));
 * System.out.println(map.containsKey(2));
 * System.out.println(map.containsValue(4)); System.out.println(map.size());
 * System.out.println(map.keySet()); System.out.println(map.values());
 * for(Map.Entry<Integer, String> e :map.entrySet()) {
 * System.out.println(e.getKey() + "=" + e.getValue()); }
 * 
 * System.out.println(map.isEmpty()); System.out.println(map.remove(3));
 * map.clear(); System.out.print(map);
 */
