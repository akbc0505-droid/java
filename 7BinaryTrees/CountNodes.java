public class CountNodes {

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

    public static int count(Node root) {
        if(root==null) {
            return 0;
        }

        int leftCount = count(root.left);
        int rightCount = count(root.right);

        int maxCount = leftCount + rightCount + 1;
        return maxCount;
    }

    public static void main(String[] args) {
        Node node = new Node(1);

        node.left = new Node(2);
        node.left.left = new Node(4);
        node.left.right = new Node(5);

        node.right = new Node(3);
        node.right.right = new Node(6);

        System.out.println("Total Node in tree = " + count(node));

    }
}
