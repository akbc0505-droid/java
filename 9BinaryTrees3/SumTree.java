import java.util.LinkedList;
import java.util.Queue;

public class SumTree {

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

    public static void levelOrder(Node root) {           // level - sequence wise
        if(root==null) {
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        while(q.isEmpty()==false) {
            Node curr = q.remove();
            if(curr==null) {
                System.out.println();
                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                System.out.print(curr.data + " ");
                if(curr.left!=null) {
                    q.add(curr.left);
                }
                if(curr.right!=null) {
                    q.add(curr.right);
                }
            }
        }
    }

    public static int sumTree(Node root) {
        if(root==null) {
            return 0;
        }
        
        int left = sumTree(root.left);
        int right = sumTree(root.right);
        
        int oldValue = root.data;
        root.data = left + right;

        return root.data + oldValue;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        sumTree(root);
        levelOrder(root);

    }
}


/*
                    1
                   / \
                  2   3
                 / \ / \
                4  5 6  7

*/