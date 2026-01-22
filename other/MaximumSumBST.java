public class MaximumSumBST {
    public static class Node {
        int data;
        Node left;
        Node right;
        public Node(int data) {
            this.data = data;
        }
    }

    public static class NodeValue {
        int min;
        int max;
        int sum;
        public NodeValue(int m,int ma,int s) {
            min = m;
            max = ma;
            sum = s;
        }
    }
    static int ans = 0;
    public static NodeValue MaxSumBST(Node root) {
        if (root==null) {
            return new NodeValue(Integer.MAX_VALUE,Integer.MIN_VALUE,0);
        }
        if (root.left==null && root.right==null) {
            ans = Math.max(ans, root.data);
            return new NodeValue(root.data, root.data, root.data);
        }
         
        NodeValue left = MaxSumBST(root.left);
        NodeValue right = MaxSumBST(root.right);

        if (left.max < root.data && right.min > root.data) {
            int total = root.data + left.sum + right.sum;
            ans = Math.max(ans, total);
            return new NodeValue(Math.min(left.min, root.data), Math.max(right.max, root.data), total);
        }
        return new NodeValue(Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.sum, right.sum));
    }

    public static void main(String[] args) {
        Node root = new Node(5);
        root.left = new Node(9);
        root.right = new Node(2);
        root.left.left = new Node(6);
        root.left.left.left = new Node(8);
        root.left.left.right = new Node(7);
        root.right.right = new Node(3);
        MaxSumBST(root);
        System.out.println(ans);
    }
}
