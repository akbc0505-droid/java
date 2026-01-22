public class PrintRange {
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
    

    public static void printInRange(Node root, int n1, int n2) {
        if(root==null) {
            return;
        }
        if(n1 <= root.data && root.data <= n2) {
            printInRange(root.left, n1, n2);
            System.out.print(root.data + " ");
            printInRange(root.right, n1, n2);
        }
        else if(root.data < n1) {
            printInRange(root.right, n1, n2);
        }
        else {
            printInRange(root.left, n1, n2);
        }
    }

    public static void main(String[] args) {
        int arr[] = {8,5,3,1,4,6,10,11,14};
        Node root = null;

        for (int i = 0; i < arr.length; i++) {
            root = insert(root, arr[i]);
        }
        printInRange(root, 5, 12);
    }
}
