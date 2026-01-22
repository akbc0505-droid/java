
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.TreeMap;

public class HashMaps {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();      // is implemented internally using LinkedList

        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("India", 120);

        System.out.println(hm);

        System.out.println(hm.get("India"));

        System.out.println(hm.containsKey("US"));
        System.out.println(hm.containsKey("Indonesia"));

        System.out.println(hm.size());

        // Iteration on HashMap
        // Set<String> key = hm.keySet()

        Set<String> keys = hm.keySet();
        System.out.println("Keys = " + keys);

        for (String k : keys) {
            System.out.println("Key = " + k + ", value = " + hm.get(k));
        }


        // ---------------------------------------------------------------------------------------------------------



        LinkedHashMap<String,Integer> lhm = new LinkedHashMap<>();  // is implemented internally using DoublyLinkedList
        lhm.put("India", 100);
        lhm.put("China", 150);
        lhm.put("US", 50);
        lhm.put("India", 120);

        System.out.println(lhm);



        // ---------------------------------------------------------------------------------------------------------


        TreeMap<String,Integer> tm = new TreeMap<>();         // is implemented internally using Red black tree-> BST (Self balancing tree)
        tm.put("India", 100);
        tm.put("China", 150);
        tm.put("US", 50);
        tm.put("India", 120);

        System.out.println(tm);


    }
}
