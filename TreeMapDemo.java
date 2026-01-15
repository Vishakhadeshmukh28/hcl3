package Assignment3;



import java.util.Comparator;
import java.util.TreeMap;



public class TreeMapDemo {
    public static void main(String[] args) {

        // ---- Constructors ----
        TreeMap<Integer, String> tm1 = new TreeMap<>();
        TreeMap<Integer, String> tm2 = new TreeMap<>(Comparator.reverseOrder());
        TreeMap<Integer, String> tm3 = new TreeMap<>(tm1);
        TreeMap<Integer, String> tm4 = new TreeMap<>();

        // ---- Methods ----
        tm1.put(3, "C++");           // 1 put()
        tm1.put(1, "Java");
        tm1.put(2, "Python");

        System.out.println(tm1);     // 2 toString()

        System.out.println(tm1.get(2)); // 3 get()

        tm1.remove(3);              // 4 remove()

        System.out.println(tm1.firstKey()); // 5 firstKey()
        System.out.println(tm1.lastKey());  // 6 lastKey()

        System.out.println(tm1.higherKey(1)); // 7 higherKey()
        System.out.println(tm1.lowerKey(2));  // 8 lowerKey()

        System.out.println(tm1.ceilingKey(2)); // 9 ceilingKey()
        System.out.println(tm1.floorKey(2));   // 10 floorKey()

        System.out.println(tm1.keySet());   // 11 keySet()
        System.out.println(tm1.values());   // 12 values()

        System.out.println(tm1.size());     // 13 size()

        tm1.clear();                        // 14 clear()
        System.out.println(tm1.isEmpty()); // 15 isEmpty()
    }
}

