public class DeleteNode {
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


    public static Node findInOrderSuccessor(Node root) {
        while(root.left!=null) {
            root = root.left;
        }
        return root;
    }
    public static Node delete(Node root, int val) {
        if(root.data > val) {
            root.left = delete(root.left, val);
        }
        else if(root.data<val) {
            root.right = delete(root.right, val);
        }
        else {
            if(root.left==null && root.right==null) {
                return null;
            }
            else if(root.left==null) {
                return root.right;
            }
            else if(root.right==null) {
                return root.left;
            }
            else {
                Node IS = findInOrderSuccessor(root.right);
                root.data = IS.data;
                root.right = delete(root.right, IS.data);
            }
        }
        return root;
    }

    public static void main(String[] args) {
        int arr[] = {8,5,3,1,4,6,10,11,14};
        Node root = null;

        for (int i = 0; i < arr.length; i++) {
            root = insert(root, arr[i]);
        }
        inOrder(root);
        System.out.println();
        root = delete(root, 8);
        System.out.println();
        inOrder(root);
    }
}
