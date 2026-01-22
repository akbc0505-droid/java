import java.util.LinkedList;
import java.util.Queue;

public class Practices {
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

    public static boolean checkUnivalued(Node root) {
        if(root==null) {
            return true;
        }

        if(root.left!=null && root.data != root.left.data) {
            return false;
        }
        if(root.right!=null && root.data != root.right.data) {
            return false;
        }
        
        boolean left = checkUnivalued(root.left);
        boolean right = checkUnivalued(root.right);


        return left && right;
    }

    public static Node mirrorTree(Node root) {
        if(root==null) {
            return null;
        }

        Node left = mirrorTree(root.left);
        Node right = mirrorTree(root.right);

        root.left = right;
        root.right = left;

        return root;

    }

    public static Node deleteLeafNode(Node root, int x) {
        if(root==null) {
            return null;
        }

        if(root.left==null && root.right==null && root.data==x) {
            return null;
        }
        Node left = deleteLeafNode(root.left, x);
        Node right = deleteLeafNode(root.right, x);

        root.left = left;
        root.right = right;

        return root;
    }

    static int ans = 0;
    public static int maximumPath(Node root) {
        if(root==null) {
            return 0;
        }

        int leftSum = Math.max(0,maximumPath(root.left));
        int rightSum = Math.max(0,maximumPath(root.right));

        ans = Math.max(ans, leftSum+rightSum+root.data);

        return root.data + Math.max(leftSum,rightSum);          // send one path       
    }

    public static void main(String[] args) {
        // Node root = new Node(1);         // Check if a Binary Tree is univalued or no
        // root.left = new Node(1);
        // root.right = new Node(1);
        // root.left.left = new Node(1);
        // root.left.right = new Node(1);        
        // System.out.println(checkUnivalued(root));


        // Node root = new Node(1);     // Mirror of a Tree
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // levelOrder(root);
        // mirrorTree(root);
        // levelOrder(root);


        // Node root = new Node(1);
        // root.left = new Node(3);
        // root.right = new Node(3);
        // root.left.left = new Node(3);
        // root.left.right = new Node(2);
        // deleteLeafNode(root, 3);
        // levelOrder(root);



        Node root = new Node(-10);
        root.left = new Node(9);
        root.right = new Node(20);
        root.right.left = new Node(15);
        root.right.right = new Node(7);
        maximumPath(root);
        System.out.println("Maximum Path Sum = " + ans);

        /*
                 -10
                  / \
                 9   20
                    / \
                   15  7

*/


    }
}
