/*  Subtree of another Tree
    Given the roots of two binary trees root and subRoot, 
    return true if there is a subtree of root with the same 
    structure and node values of subRoot and false otherwise. */


public class SubTree {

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

    public static boolean isIdentical(Node node, Node subroot) {
        if(node==null && subroot==null) {
            return true;
        }
        else if(node==null || subroot==null || node.data!=subroot.data) {
            return false;
        }

        if(!isIdentical(node.left, subroot.left)){
            return false;
        }
        if(!isIdentical(node.right, subroot.right)){
            return false;
        }

        return true;

    }

    public static boolean isSubtree(Node root, Node subroot) {
        if(root==null) {
            return false;
        }

        if(root.data==subroot.data) {
            if(isIdentical(root, subroot)) {
                return true;
            }
        }

        boolean left = isSubtree(root.left, subroot);
        boolean right = isSubtree(root.right, subroot);

        return left || right;
    }


    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right = new Node(3);
        root.right.right = new Node(6);


        Node subroot = new Node(2);
        subroot.left = new Node(4);
        subroot.right = new Node(5);

        System.out.println(isSubtree(root, subroot));
        
    }
}
