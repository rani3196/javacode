package basics.programs;
import java.util.HashMap;
import java.util.Map;

public class MapMiniProgram {

    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        // put()
        map.put(1, "Java");
        map.put(2, "Python");
        map.put(3, "C++");

        // get()
        System.out.println("Value for key 2: " + map.get(2));

        // containsKey()
        System.out.println("Has key 1? " + map.containsKey(1));

        // containsValue()
        System.out.println("Has value Java? " + map.containsValue("Java"));

        // size()
        System.out.println("Size: " + map.size());

        // keySet()
        System.out.println("Keys: " + map.keySet());

        // values()
        System.out.println("Values: " + map.values());

        // entrySet()
        for (Map.Entry<Integer, String> e : map.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

        // remove()
        map.remove(3);

        // isEmpty()
        System.out.println("Is map empty? " + map.isEmpty());

        // clear()
        map.clear();
        System.out.println("Map after clear: " + map);
    }
}
