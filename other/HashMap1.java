import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;

public class HashMap1 {

    public static void MajorityElement(int[] arr) { // Majority Element
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for (Integer i : map.keySet()) {
            if (map.get(i) > arr.length / 3) {
                System.out.println(i);
            }
        }
    }

    public static void UnionIntersection(int[] arr1, int[] arr2) { // Union & Intersecton of 2 arrays
        HashSet<Integer> set = new HashSet<>();
        // Union
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for (int i = 0; i < arr2.length; i++) {
            set.add(arr2[i]);
        }
        System.out.println("Union = " + set.size());
        for (Integer e : set) {
            System.out.print(e + " ");
        }
        System.out.println("");
        // Intersection
        set.clear();

        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        int count = 0;
        HashSet<Integer> ans = new HashSet<>();
        for (int i = 0; i < arr2.length; i++) {
            if (set.contains(arr2[i])) {
                count++;
                ans.add(arr2[i]);
                set.remove(arr2[i]);
            }
        }
        System.out.println("Intersection = " + count);
        System.out.println(ans);
    }

    public static String getStart(HashMap<String, String> tickets) {
        HashMap<String, String> revTicket = new HashMap<>();

        for (String el : tickets.keySet()) {
            revTicket.put(tickets.get(el), el);
        }

        for (String e : tickets.keySet()) {
            if (!revTicket.containsKey(e)) {
                return e;
            }
        }
        return null;
    }


    static class Node {
        int data;
        Node left;
        Node right;
        public Node(int d) {
            this.data = d;
            this.left = null;
            this.right = null;
        }
    }
    static class Pair {
        int level;
        int data;

        public Pair(int l, int d) {
            level = l;
            data = d;
        }
    }
    public static void BottomView(Node root, int dist, int level, TreeMap<Integer, Pair> map) {  // Bottom view of a tree
        if (root==null) {
            return;
        }
        if (!map.containsKey(dist) || map.get(dist).level<level) {
            map.put(dist, new Pair(level, root.data));
        }
        BottomView(root.left, dist-1, level+1, map);
        BottomView(root.right, dist+1, level+1, map);
    }

    public static void frequencySort(String s) {  // Sort by Frequency
        HashMap<Character,Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }

        List<Map.Entry<Character,Integer>> list = new ArrayList<>(map.entrySet());
        StringBuilder ans = new StringBuilder();
        for (Map.Entry<Character,Integer> entry : list) {
            char ch = entry.getKey();
            int count = entry.getValue();
            while (count>0) {
                ans.append(ch);
                count--;
            }
        }
        System.out.println(ans);
    }

    public static void main(String[] var0) {

        // int[] arr = {1,3,2,5,1,3,1,5,1};  // Majority Element
        // MajorityElement(arr);


        // int[] arr1 = {7,3,9};  // Union & Intersecton of 2 arrays
        // int[] arr2 = {6,3,9,2,9,4};
        // UnionIntersection(arr1, arr2);
 

        // HashMap<String,String> tickets = new HashMap<>();
        // tickets.put("chennai", "Bengaluru");
        // tickets.put("mumbai", "delhi");
        // tickets.put("goa", "chennai");
        // tickets.put("delhi", "goa");
        // String start = getStart(tickets);
        // System.out.print(start);
        // for (String string : tickets.keySet()) {
        // System.out.print("->"+tickets.get(start));
        // start = tickets.get(start);
        // }


        // int arr[] = {15,-2,2,-8,1,7,10,23};   // maximum Subarray of sum 0
        // int maxLen = 0;
        // int sum = 0;
        // HashMap<Integer,Integer> map = new HashMap<>();
        // for (int j = 0; j < arr.length; j++) {
        // sum += arr[j];
        // if (map.containsKey(sum)) {
        // maxLen = Math.max(maxLen, j - map.get(sum));
        // }
        // else {
        // map.put(sum, j);
        // }
        // }
        // System.out.println("Sum with maximum Subarray of 0 = "+maxLen);

        // Node root = new Node(20);   // Bottom view of a tree
        // root.left = new Node(8);
        // root.right = new Node(22);
        // root.left.left = new Node(5);
        // root.left.right = new Node(3);
        // root.right.left = new Node(4);
        // root.right.right = new Node(25);
        // root.left.right.left = new Node(10);
        // root.left.right.right = new Node(14);
        // TreeMap<Integer, Pair> map = new TreeMap<>();
        // BottomView(root,0,0,map);
        // for (Integer ans : map.keySet()) {
        //     Pair p = map.get(ans);
        //     System.out.print(p.data+" ");
        // }



        String s = "cccaaa";   // Sort by Frequency
        frequencySort(s);


    }
}
