
import java.util.LinkedList;
import java.util.Queue;

public class PrintKthLevel {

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

    public static void printKthLevel2(Node root, int k) {        // iterative approach
        if(root==null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();
        int level = 1;

        q.add(root);
        q.add(null);

        while(q.isEmpty()==false) {
            Node curr = q.remove();
            if(curr==null) {
                level++;
                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if(level==k) {
                    System.out.print(curr.data + " ");
                }
                if(curr.left!=null) {
                    q.add(curr.left);
                }
                if(curr.right!=null) {
                    q.add(curr.right);
                }
            }
        }
    }

    public static void kthLevel(Node root, int level, int k) {          // recursive approach
        if(root==null) {
            return;
        }
        if(level==k) {
            System.out.print(root.data + " ");
            return;
        }
        kthLevel(root.left, level+1, k);
        kthLevel(root.right, level+1, k);
    }
    

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        // printKthLevel2(root,2);
        kthLevel(root, 1, 3);
    }
}
