import java.util.*;

public class HashMapCode {

    static class HashMap<K,V> {   // Generics
        private class Node {
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n;  // size
        private int N;
        private Linkedlist<Node> buckets[]; // Empty Array of type LinkedList

        @SuppressWarnings("unchecked")
        public HashMap() {
            this.N = 4;
            this.buckets = new Linkedlist[4];
            for (int i = 0; i < 4; i++) {
                this.buckets[i] = new Linkedlist<>();  // Empty array in each LinkedList
            }
        }
        
        @SuppressWarnings("unchecked")
        private void rehash() {
            Linkedlist<Node> oldbucket[] = buckets;  // Store elements
            buckets = new Linkedlist[N*2]; // Increase size and empty 
            N = N*2;
            for (int i = 0; i < buckets.length; i++) {  // Assign each array with linkedList
                buckets[i] = new Linkedlist<>();
            }

            for (int i = 0; i < oldbucket.length; i++) {
                Linkedlist<Node> ll = oldbucket[i];
                for (int j = 0; j < ll.size(); j++) {
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }
        private int hashFunction(K key) {
            int hc = key.hashCode();
            return Math.abs(hc) % N;
        }
        private int SearchinLL(K key, int bi) {
            Linkedlist<Node> ll = buckets[bi]; 
            int di = 0;
            for (int i = 0; i < ll.size(); i++) {
                Node curr = ll.get(i);
                if (curr.key==key) {
                    return di;  // Found
                }
                di++;
            }
            return -1;  // Not found
        }
        public void put(K key, V value) {
            int bi = hashFunction(key);
            int di = SearchinLL(key, bi);

            if (di!=-1) {
                Node node = buckets[bi].get(di);
                node.value = value;
            }
            else {
                buckets[bi].add(new Node(key, value));
                n++;
            }

            double lambda = (double)n/N;
            if (lambda > 2.0) {
                rehash();
            }
        }

        public boolean containsKey(K key) {
            int bi = hashFunction(key);
            int di = SearchinLL(key, bi);

            if (di!=-1) {
                return true;
            }
            else {
                return false;
            }
        }

        public V remove(K key) {
            int bi = hashFunction(key);
            int di = SearchinLL(key, bi);

            if (di!=-1) {
                Node node = buckets[bi].remove(di);
                n--;
                return node.value;
            }
            else {
                return null;
            }
        }

        public V get(K key) {
            int bi = hashFunction(key);
            int di = SearchinLL(key, bi);

            if (di!=-1) {
                Node node = buckets[bi].get(di);
                return node.value;
            }
            else {
                return null;
            }
        }

        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for (int i = 0; i < buckets.length; i++) {
                Linkedlist<Node> ll = buckets[i];
                for (Node node : ll) {
                    keys.add(node.key);
                }
            }
            return keys;
        }

        public boolean isEmpty() {
            return n==0;
        }

    }
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("India", 100);
        map.put("China", 150);
        map.put("US", 200);
        map.put("Nepal", 50);

        System.out.println(map.get("India"));
        System.out.println(map.isEmpty());
        System.out.println(map.remove("China"));
        System.out.println(map.keySet());
    }
}
