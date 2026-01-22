public class Practice {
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

    public static int rangeSum(Node root, int l, int r) {
        if(root==null) {
            return 0;
        }

        if(root.data>=l && root.data<=r) {
            return rangeSum(root.left, l, r) + rangeSum(root.right, l, r) + root.data;
        }
        else if(root.data<=l) {
            return rangeSum(root.right, l, r);
        }
        else {
            return rangeSum(root.left, l, r);
        }
    }

    static int closest = 0;
    public static int findClosest(Node root, int target) {
        if(root==null) {
            return closest;
        }

        if (Math.abs(root.data - target) < Math.abs(closest - target)) {
            closest = root.data;
        }
        if(target < root.data) {
            findClosest(root.left, target);
        } else {
            findClosest(root.right, target);
        }

        return closest;
    }

    static class Info {
        int max,min,sum, currsum;
        boolean isBST;

        Info(int max, int min, boolean isBST, int sum, int currsum) {
            this.max = max;
            this.min = min;
            this.isBST = isBST;
            this.sum = sum;
            this.currsum = currsum;
        }

        Info() {}
    }

    public static Info maxSum(Node root) {
        if(root==null) {
            return new Info(Integer.MIN_VALUE, Integer.MAX_VALUE, true, 0, 0);
        }

        if(root.left==null && root.right==null) {
            return new Info(root.data, root.data, true, root.data, root.data);
        }
        
        Info leftSum = maxSum(root.left);
        Info rightSum = maxSum(root.right);
        Info BST = new Info();

        if(leftSum.isBST && rightSum.isBST && leftSum.max < root.data && rightSum.min > root.data) {
            BST.max = Math.max(root.data, Math.max(leftSum.max,rightSum.max));
            BST.min = Math.min(root.data, Math.min(leftSum.min, rightSum.min));
            BST.isBST = true;
            BST.sum = leftSum.sum + rightSum.sum + root.data;
            BST.currsum = Math.max(BST.sum, Math.max(leftSum.currsum, rightSum.currsum));
        }

        BST.isBST = false;
        BST.sum = leftSum.sum + rightSum.sum + root.data;
        BST.currsum = Math.max(leftSum.currsum, rightSum.currsum);

        return BST;
    }



    public static void main(String[] args) {
        // Node root = new Node (8);
        // root.left = new Node(5);
        // root.left.left = new Node (3);
        // root.left.right = new Node(6);

        // root.right = new Node(11);
        // root.right.right = new Node (20);

        // int L=10, R=15;
        // System.out.println(rangeSum(root, L, R));


        // System.out.println(findClosest(root, 9));



        Node root = new Node(5);
        root.left = new Node(9);
        root.left.left = new Node(6);
        root.left.left.left = new Node(8);
        root.left.left.right = new Node(7);
        root.right = new Node(2);
        root.right.right = new Node(3);
        Info ans = maxSum(root);
        System.out.println(ans.currsum);


    }
}
