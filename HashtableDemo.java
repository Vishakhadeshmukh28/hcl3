package Assignment3;

import java.util.Hashtable;

public class HashtableDemo {
	 public static void main(String[] args) {

	        // ---- Constructors ----
	        Hashtable<Integer, String> ht1 = new Hashtable<>();
	        Hashtable<Integer, String> ht2 = new Hashtable<>(10);
	        Hashtable<Integer, String> ht3 = new Hashtable<>(10, 0.75f);
	        Hashtable<Integer, String> ht4 = new Hashtable<>(ht1);

	        // ---- Methods ----
	        ht1.put(1, "Java");           // 1 put()
	        ht1.put(2, "Python");

	        System.out.println(ht1);      // 2 toString()

	        System.out.println(ht1.get(1)); // 3 get()

	        ht1.remove(2);               // 4 remove()

	        System.out.println(ht1.containsKey(1)); // 5 containsKey()
	        System.out.println(ht1.containsValue("Java")); // 6 containsValue()

	        System.out.println(ht1.size()); // 7 size()

	        ht1.putIfAbsent(3, "C++");    // 8 putIfAbsent()

	        ht1.replace(1, "Spring");     // 9 replace()

	        System.out.println(ht1.keySet());   // 10 keySet()
	        System.out.println(ht1.values());   // 11 values()
	        System.out.println(ht1.entrySet()); // 12 entrySet()

	        ht1.clear();                 // 13 clear()
	        System.out.println(ht1.isEmpty()); // 14 isEmpty()

	        ht1.put(4, "React");          // 15 reuse
	    }

}
