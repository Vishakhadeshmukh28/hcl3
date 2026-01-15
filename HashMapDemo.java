package Assignment3;

import java.util.HashMap;

public class HashMapDemo {
	  public static void main(String[] args) {

	        // ---- Constructors ----
	        HashMap<Integer, String> map1 = new HashMap<>();
	        HashMap<Integer, String> map2 = new HashMap<>(10);
	        HashMap<Integer, String> map3 = new HashMap<>(map1);
	        HashMap<Integer, String> map4 = new HashMap<>(10, 0.75f);

	        // ---- Methods ----
	        map1.put(1, "Java");              // 1 put()
	        map1.put(2, "Python");
	        map1.put(3, "C++");

	        System.out.println(map1);         // 2 toString()

	        System.out.println(map1.get(2));  // 3 get()

	        map1.remove(3);                  // 4 remove()

	        System.out.println(map1.containsKey(1)); // 5 containsKey()
	        System.out.println(map1.containsValue("Java")); // 6 containsValue()

	        System.out.println(map1.size()); // 7 size()

	        map1.putIfAbsent(4, "HTML");     // 8 putIfAbsent()

	        map1.replace(2, "React");        // 9 replace()

	        System.out.println(map1.keySet());   // 10 keySet()
	        System.out.println(map1.values());   // 11 values()
	        System.out.println(map1.entrySet()); // 12 entrySet()

	        map1.clear();                    // 13 clear()
	        System.out.println(map1.isEmpty()); // 14 isEmpty()

	        map1.put(5, "CSS");              // 15 reuse after clear
	    }

}
