public class SumOfNodes {
    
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

    public static int calculateSum(Node root) {
        if(root==null) {
            return 0;
        }

        int leftSum = calculateSum(root.left);
        int rightSum = calculateSum(root.right);

        int total = leftSum + rightSum + root.data;

        return total;
    }

    public static void main(String[] args) {
        Node node = new Node(1);

        node.left = new Node(2);
        node.left.left = new Node(4);
        node.left.right = new Node(5);

        node.right = new Node(3);
        node.right.right = new Node(6);

        System.out.println("Total sum = " + calculateSum(node));    // 21
    }
}
