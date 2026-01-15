package Assignment3;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListDemo {
    public static void main(String[] args) {

        // ---- Constructors ----
        ArrayList<String> list1 = new ArrayList<>();              
        ArrayList<String> list2 = new ArrayList<>(10);            
        ArrayList<String> list3 = new ArrayList<>(list1);        

        // ---- Methods ----
        list1.add("Java");
        list1.add("Python");
        list1.add("C++");                     

        list1.add(1, "HTML");                 
        list1.addAll(Arrays.asList("CSS", "JS")); 

        System.out.println(list1);           

        System.out.println(list1.get(2));     
        list1.set(2, "React");                

        list1.remove("CSS");                  
        list1.remove(0);                      

        System.out.println(list1.size());     
        System.out.println(list1.isEmpty());  

        System.out.println(list1.contains("JS")); 

        System.out.println(list1.indexOf("JS"));  
        System.out.println(list1.lastIndexOf("JS")); 

        list1.clear();                        
        System.out.println(list1);            
    }
}
