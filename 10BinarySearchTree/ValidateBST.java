public class ValidateBST {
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

    public static boolean validate(Node root, Node min, Node max) {
        if(root==null) {
            return true;
        }

        if(min != null && root.data <= min.data) {
            return false;
        }
        if(max != null && root.data >= max.data) {
            return false;
        }

        boolean checkLeft = validate(root.left, min, root);
        boolean checkRight = validate(root.right, root, max);

        return checkLeft && checkRight;
    }

    public static Node mirror(Node root) {
        if(root==null) {
            return null;
        }

        Node left = mirror(root.left);
        Node right = mirror(root.right);

        root.left = right;
        root.right = left;

        return root;
    }

    public static void main(String[] args) {
        int arr[] = {8,5,3,6,10,11,14};
        Node root = null;

        for (int i = 0; i < arr.length; i++) {
            root = insert(root, arr[i]);
        }
        System.out.println(validate(root, null, null));

        inOrder(root);
        System.out.println("-------------After-----------------");
        root = mirror(root);
        inOrder(root);

    }
}
