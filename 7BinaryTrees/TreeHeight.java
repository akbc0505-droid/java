public class TreeHeight {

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

    static class binarytree {
        static int idx = -1;
        public static Node buildTree(int nodes[]) {             // create tree
            idx++;
            if(nodes[idx]==-1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        public static int height(Node root) {
            if(root==null) {
                return 0;
            }

            int leftHeight = height(root.left);
            int rightHeight = height(root.right);

            int maxHeight = Math.max(leftHeight, rightHeight) + 1;
            
            return maxHeight;
        }

    }

    

    public static void main(String[] args) {
        // int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        int nodes[] = {1, 2, -1, -1, 3, -1, -1};
        binarytree tree = new binarytree();
        Node root = tree.buildTree(nodes);

        System.out.println(tree.height(root));


        /*
                    1
                   / \
                  2   3 
                 / \   \
                4  5    6
        */
    }
}
