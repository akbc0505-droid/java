public class DiameterOfTree {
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

    public static int height(Node root) {       // helper function
        if(root==null) {
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);

        return Math.max(lh,rh) + 1;
    }

    public static int diameter2(Node root) {     // O(N^2)
        if(root==null) {
            return 0;
        }

        int leftDiam = diameter2(root.left);
        int leftHeight = height(root.left);
        int rightDiam = diameter2(root.right);
        int rightHeight = height(root.right);

        int selfDiameter = leftHeight + rightHeight + 1;

        return Math.max(selfDiameter, Math.max(leftDiam, rightDiam));
    }


    static class Info {
        int diam;
        int ht;

        public Info(int diam,int ht)  {
            this.diam = diam;
            this.ht = ht;
        }
    }

    public static Info diameter(Node root) {        // O(N)
        if(root==null) {
            return new Info(0, 0);
        }

        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht +1);
        int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;
        return new Info(diam, ht);
    }



    public static void main(String[] args) {
        Node node = new Node(1);

        node.left = new Node(2);
        node.left.left = new Node(4);
        node.left.right = new Node(5);

        node.right = new Node(3);
        node.right.right = new Node(6);

        Info ans = diameter(node);
        System.out.println("Maximum Diameter = " + ans.diam);
    }
}
