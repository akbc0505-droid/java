import java.util.LinkedList;
import java.util.Queue;

public class BuildBST {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node insert(Node root, int val) {
        if(root==null) {
            root = new Node(val);
            return root;
        }

        if(root.data>val) {
            root.left = insert(root.left, val); 
        } else {
            root.right = insert(root.right, val);
        }

        return root;
    }

    public static void inOrder(Node root) {
        if(root==null) {
            return;
        }

        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static boolean Search(Node root, int key) {
        if(root==null) {
            return false;
        }

        if(root.data==key) {
            return true;
        }
        if(root.data>key) {
            return Search(root.left, key);
        } else {
            return Search(root.right, key);
        }
    }

    public static void main(String[] args) {
        int arr[] = {5, 1, 3, 4, 2, 7};
        Node root = null;

        for (int i = 0; i < arr.length; i++) {
            root = insert(root, arr[i]);
        }
        inOrder(root);
        System.out.println(Search(root, 6));
    }
}


/*
                    4
                   / \
                  2   5
                 / \   \
                1   3   6

*/