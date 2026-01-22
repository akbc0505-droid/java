import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;


public class HashSet1 {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();         // similar to HashMap

        set.add(1);
        set.add(3);
        set.add(2);
        set.add(1);

        System.out.println(set);

        if(set.contains(2)) {
            System.out.println("Set contains");
        }
        if(set.contains(4)) {
            System.out.println("Set contains");
        }

        System.out.println("\n------------------------------------------------\n");
        
        HashSet<String> cities = new HashSet<>();
        cities.add("Mumbai");
        cities.add("Delhi");
        cities.add("Noida");
        cities.add("Bengaluru");
        cities.add("Pune");
        
        Iterator it = cities.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }



        System.out.println("\n------------------------------------------------\n");



        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();         // similar to LinkedHashMap
        
        
        TreeSet<Integer> lhs = new TreeSet<>();         // is implemented internally using Red black tree-> BST (Self balancing tree)


    }
}
