import java.util.*;

public class MyBinaryTree1 {
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
            left = null;
            right = null;
        }
    }

    public static boolean isIdentical(Node node, Node subroot) {  // check if subtree extists in another tree
        if (node == null && subroot == null) {
            return true;
        }
        if (node == null || subroot == null || node.data != subroot.data) {
            return false;
        }
        if (!isIdentical(node.left, subroot.left)) {
            return false;
        }
        if (!isIdentical(node.right, subroot.right)) {
            return false;
        }
        return true;

    }

    public static boolean isSubtree(Node root, Node subroot) {  // check if subtree extists in another tree                 
        if (root == null) {
            return false;
        }
        if (root.data == subroot.data) {
            if (isIdentical(root,subroot)) {
                return true;
            }
        }

        return isSubtree(root.left, subroot) || isSubtree(root.right, subroot);
    }

    public static void univalid(Node root, ArrayList<Integer> al) {   // Binary Tree is univalued or not
        if (root == null) {
            return;
        }
        al.add(root.data);
        univalid(root.left, al);
        univalid(root.right, al);
    }
    public static void Printarr(ArrayList<Integer> al) {  // Binary Tree is univalued or not  
        for (int i = 0; i < al.size()-1; i++) {
            if (al.get(i) != al.get(i+1)) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }


    public static Node deleteleafNode(Node root, int k) {  // Delete leaf nodes with values as x
        if (root == null) {
            return null;
        }
        if (root.left==null && root.right == null && root.data==k) {
            return null;
        }
        root.left = deleteleafNode(root.left, k);  
        root.right = deleteleafNode(root.right, k);
        return root;
    }

    public static void inOrder(Node root) {
        if (root==null) {
            return;
        }
        System.out.print(root.data+" ");
        inOrder(root.left);
        inOrder(root.right);
    }

    public static Node reversNode(Node root) {  // Mirror Node
        if (root == null) {
            return root;
        }

        Node left = reversNode(root.left);
        Node right = reversNode(root.right);

        root.left = right;
        root.right = left;

        return root;
    }

    public static String Duplicate(Node root, HashMap<String,Integer> map, ArrayList<String> ans) {   // Duplicate Subtrees
        if (root == null) {
            return "_";
        }
        String left = Duplicate(root.left, map, ans);
        String right = Duplicate(root.right, map, ans);

        String st = root.data + "#" + left + "#" + right;

        if (map.containsKey(st)) {
            if (map.get(st)==1) {
                ans.add(st);
            }
            map.put(st, map.get(st)+1);
        }
        else {
            map.put(st, 1);
        }
        System.out.println(ans);
        return st;  
    }

    static int ans = 0;
    public static int MaxSum(Node root) {  // Max sum path
        if (root == null) {
            return 0;
        }
        int leftmax = Math.max(0, MaxSum(root.left));
        int rightmax = Math.max(0, MaxSum(root.right));

        ans = Math.max(ans, root.data+leftmax+rightmax);

        return root.data + Math.max(leftmax, rightmax);
    }

    

    public static void main(String[] args) {

        // Node root = new Node(1);  // check if subtree extists in another tree
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // Node subroot = new Node(2);
        // subroot.left = new Node(4);
        // subroot.right = new Node(5);
        // System.out.println(isSubtree(root, subroot));


        // Node root = new Node(2);   // Binary Tree is univalued or not
        // root.left = new Node(2);
        // root.right = new Node(2);
        // root.left.left = new Node(2);
        // root.left.right = new Node(2);
        // ArrayList<Integer> al = new ArrayList<>();
        // univalid(root, al);
        // Printarr(al);


        // Node root = new Node(1);  // Delete leaf nodes with values as x 
        // root.left = new Node(3);
        // root.right = new Node(3);
        // root.left.left = new Node(3);
        // root.left.right = new Node(2);
        // deleteleafNode(root, 3);
        // inOrder(root);


        // Node root = new Node(1);    // Mirror Node
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // reversNode(root);
        // inOrder(root);


        // Node root = new Node(1);   // Duplicate Subtrees
        // root.left = new Node(4);
        // root.right = new Node(3);
        // root.left.left = new Node(3);
        // root.right.left = new Node(4);
        // root.right.right = new Node(3);
        // root.right.left.left = new Node(3);
        // System.out.println(Duplicate(root, new HashMap<>(), new ArrayList<>()));


        Node root = new Node(-10);   // Max sum path
        root.left = new Node(9);
        root.right = new Node(20);
        root.right.left = new Node(15);
        root.right.right = new Node(7);
        MaxSum(root);
        System.out.println(ans);

        
    }
}
