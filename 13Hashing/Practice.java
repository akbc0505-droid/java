import java.util.*;

public class Practice {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    static class Info {
        Node node;
        int hd;

        Info(Node node, int hd) {
            this.node = node;
            this.hd = hd;
        }
    }

    public static void printBottomView(Node root) {
        Queue<Info> q = new LinkedList<>();

        HashMap<Integer, Integer> map = new HashMap<>();
        int min=0,max=0;

        q.add(new Info(root, 0));

        while(q.isEmpty()==false) {
            Info curr = q.remove();

            map.put(curr.hd, curr.node.data);

            if(curr.node.left!=null) {
                q.add(new Info(curr.node.left, curr.hd-1));
                min = Math.min(min, curr.hd-1);
            }

            if(curr.node.right!=null) {
                q.add(new Info(curr.node.right, curr.hd+1));
                max = Math.max(max, curr.hd+1);
            }
        }

        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i) + " ");
        }

    }


    public static void twoSum(int arr[], int target) {
        int ans[] = new int[2];

        HashMap<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int diff = target - arr[i];

            if(map.containsKey(diff)) {
                ans[0] = map.get(diff);
                ans[1] = i;
                break;
            }
            map.put(arr[i],i);
        }

        System.out.println("[" + ans[0] + ", " + ans[1] + "]");
    }

    public static void frequency(String s) {

        TreeMap<Character,Integer> map = new TreeMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Character> chars = new LinkedList<>(map.keySet());
        chars.sort((a,b) -> map.get(b) - map.get(a));

        StringBuilder ans = new StringBuilder();

        for (Character character : chars) {
            ans.append(String.valueOf(character).repeat(map.get(character)));
        }

        System.out.println(ans.toString());

        
    }
    

    public static void main(String[] args) {
        Node root = new Node(20);
        root.left = new Node(8);
        root.right = new Node(22);
        root.left.left = new Node(5);
        root.left.right = new Node(3);
        root.right.left = new Node(4);
        root.right.right = new Node(25);
        root.left.right.left = new Node(10);
        root.left.right.right = new Node(14);

        // printBottomView(root);


        // int arr[] = {3,2,4};
        // twoSum(arr, 6);


        String s = "tree";
        frequency(s);

    }
}
