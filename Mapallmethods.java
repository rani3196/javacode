package basics.programs;

import java.util.HashMap;
import java.util.Map;

public class Mapallmethods {

	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "Java");
		map.put(2, "Automation");
		map.put(3, "Selenium");

		System.out.println(map.get(2));
		System.out.println(map.containsKey(2));
		System.out.println(map.containsValue("Selenium"));
		System.out.println(map.keySet());
		System.out.println(map.values());
		System.out.println(map.size());
		for(Map.Entry<Integer, String> e :map.entrySet()) {
			
			System.out.println(e.getKey() + e.getValue());
		}
		System.out.println(map.remove(2));
		System.out.println(map.isEmpty());
		map.clear();
		System.out.println("AFter clr" + map);

	}

}
