
package Assignment3;
import java.util.*;

public class VectorDemo {
    public static void main(String[] args) {

        // ---- Constructors ----
        Vector<Integer> v1 = new Vector<>();
        Vector<Integer> v2 = new Vector<>(10);
        Vector<Integer> v3 = new Vector<>(10, 5);
        Vector<Integer> v4 = new Vector<>(v1);

        // ---- Methods ----
        v1.add(10);                       // 1 add()
        v1.add(20);
        v1.addElement(30);               // 2 addElement()

        v1.insertElementAt(15, 1);       // 3 insertElementAt()
        System.out.println(v1);          // 4 toString()

        System.out.println(v1.firstElement()); // 5 firstElement()
        System.out.println(v1.lastElement());  // 6 lastElement()

        System.out.println(v1.get(2));   // 7 get()
        v1.set(2, 25);                   // 8 set()

        v1.remove(1);                    // 9 remove(index)
        v1.removeElement(30);            // 10 removeElement()

        System.out.println(v1.size());   // 11 size()
        System.out.println(v1.capacity()); // 12 capacity()

        System.out.println(v1.contains(25)); // 13 contains()

        v1.clear();                      // 14 clear()
        System.out.println(v1.isEmpty());// 15 isEmpty()
    }
}
