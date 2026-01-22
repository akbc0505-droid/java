import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class MyBinaryTree {

    static class Node{
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree{
        static int idx = -1;
        public Node buildTree(int nodes[]){
            idx++;
            if (nodes[idx]==-1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }

        public static void preorder(Node root){
            if (root == null) {
                System.out.print("-1 ");
                return;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }


        public static void Inorder(Node root){
            if (root == null) {
                return;
            }
            Inorder(root.left);
            System.out.print(root.data+" "); 
            Inorder(root.right);
        }


        public static void Postorder(Node root){
            if (root == null) {
                return;
            }
            Postorder(root.left);
            Postorder(root.right);
            System.out.print(root.data+" ");
        }

        public static void levelOrder(Node root){  // Level wise print a Binary Tree
            if (root == null) {
                return;
            }
            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            while (!q.isEmpty()) {
                Node curr = q.remove();
                if (curr == null) {
                    System.out.println("");
                    if (q.isEmpty()) {
                        break;
                    }
                    else{
                        q.add(null);
                    }
                }
                else{
                    System.out.print(root.data+" ");
                    if (curr.left!=null) {
                        q.add(curr.left);
                    }
                    if (curr.right!=null) {
                        q.add(curr.right);
                    }
                }
            }
        }


        public static int height(Node root){  // Height of a Binary tree
            if (root==null) {
                return 0;
            }

            int l = height(root.left);
            int r = height(root.right);
            int height = Math.max(l, r) + 1;
            return height;
        }

        public static int CountNode(Node root){  //Count total Node in Binary Tree
            if (root==null) {
                return 0;
            }

            int l = CountNode(root.left);
            int r = CountNode(root.right);

            int total = l+r+1;
            return total;
        }


        public static int Sum(Node root){  // Sum of all Node in Binary Tree
            if (root==null) {
                return 0;
            }
            int l = Sum(root.left);
            int r = Sum(root.right);

            int totalSum = l + r + root.data;
            return totalSum;
        }

        public static int diameter2(Node root) {  // Diameter of a Node - O(N^2)
            if (root==null) {
                return 0;
            }
            int leftDiam = diameter2(root.left);
            int leftHeight = height(root.left);
            int rightDiam = diameter2(root.right);
            int rightHeight = height(root.right);

            int selfDiam = leftHeight + rightHeight + 1;

            return Math.max(selfDiam, Math.max(leftHeight, rightHeight));
        }
    }

    static class Info{
        int diam;
        int ht;

        Info(int d,int h) {
            diam = d;
            ht = h;
        }
    }
    public static Info diameter(Node root){  // Diameter of a Node - O(N)
        if (root==null) {
            return new Info(0, 0);
        }

        Info leftInfo = diameter(root.left);
        Info rightInfo = diameter(root.right);

        int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam),leftInfo.ht+rightInfo.ht+1);
        int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

        return new Info(diam, ht);
    }


    public static boolean isIdentical(Node node, Node subroot) {  // check if subtree extists in another tree
        if (node == null && subroot == null) {
            return true;
        }
        if (node == null || subroot == null || node.data != subroot.data) {
            return false;
        }
        if (!isIdentical(node.left, subroot.left)) {
            return false;
        }
        if (!isIdentical(node.right, subroot.right)) {
            return false;
        }
        return true;
    }
    public static boolean isSubtree(Node root, Node subroot) {  // check if subtree extists in another tree                 
        if (root == null) {
            return false;
        }
        if (root.data == subroot.data) {
            if (isIdentical(root,subroot)) {
                return true;
            }
        }

        return isSubtree(root.left, subroot) || isSubtree(root.right, subroot);
    }

    static class Information{
        Node node;
        int hd;
        public Information(Node node, int hd){
            this.node = node;
            this.hd = hd;
        }
    }
    public static void topview(Node root){   // top view of a binary tree
        Queue<Information> q = new LinkedList<>();
        HashMap<Integer,Node> map = new HashMap<>();

        int min = 0, max = 0;
        q.add(new Information(root, 0));
        q.add(null);

        while (!q.isEmpty()) {
            Information curr = q.remove();
            if (curr == null) {
                if (q.isEmpty()) {
                    break;
                }else{
                    q.add(null);
                }
            }
            else{
                // if (!map.containsKey(curr.hd)) {
                map.put(curr.hd, curr.node);
            // }

            if (curr.node.left != null) {
                q.add(new Information(curr.node.left, curr.hd-1));
                min = Math.min(min, curr.hd-1);
            }
            if (curr.node.right != null) {
                q.add(new Information(curr.node.right, curr.hd+1));
                max = Math.max(max, curr.hd+1);
            }
            }
        }

        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i).data+" ");
        }
    }


    public static void kthLevel(Node root, int k) {   // Print kth level
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int level = 1;
        while (!q.isEmpty()) {
            int size = q.size();
            if (level == k) {
                for (int i = 0; i < size; i++) {
                    Node curr = q.remove();
                    System.out.print(curr.data+" ");
                }
                return;
            }
            for (int j = 0; j < size; j++) {
                Node curr = q.remove();
                if (curr.left != null) {
                    q.add(curr.left);
                }
                if (curr.right != null) {
                    q.add(curr.right);
                }
            }
            level++;
        }
    }


    public static void Kthlevel(Node root, int level, int k) {  // Print kth level - 2nd approach (recursive)
        if (root == null) {
            return;
        }
        if (level == k) {
            System.out.print(root.data + " ");
            return;
        }
        Kthlevel(root.left, level+1, k);
        Kthlevel(root.right, level+1, k);
    }


    public static boolean getPath(Node root, int n, ArrayList<Node> path) {  // Find Path for Lowest common Ancestors
        if (root == null) {
            return false;
        }

        path.add(root);

        if (root.data == n) {
            return true;
        }

        boolean foundLeft = getPath(root.left, n, path);
        boolean foundRight = getPath(root.right, n, path);

        if (foundLeft || foundRight) {
            return true;
        }

        path.remove(path.size() - 1);
        return false;
    }
    public static Node LCAncestors(Node root, int n1, int n2) {  // Lowest common Ancestors
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        int i = 0;
        for(; i<path1.size() && i<path2.size(); i++) {
            if (path1.get(i) != path2.get(i)) {
                break;
            }
        }

        Node lca = path1.get(i-1);
        return lca;
    }

    public static int lcaDist(Node root, int n) {   // Minimum distance between 2 Nodes
        if (root == null) {
            return -1;
        }
        if (root.data == n) {
            return 0;
        }

        int leftDist = lcaDist(root.left, n);
        int rightDist = lcaDist(root.right, n);

        if (leftDist==-1 && rightDist==-1) {
            return -1;
        }
        else if (leftDist == -1) {
            return rightDist + 1;
        }
        else{
            return leftDist + 1;
        }
    }
    public static int minDistance(Node root, int n1, int n2) {  // Minimum distance between 2 Nodes
        Node lca = LCAncestors(root, n1, n2);
        int dist1 = lcaDist(lca, n1);
        int dist2 = lcaDist(lca, n2);
        
        return dist1 + dist2;
    }

    public static int kthAncestor(Node root, int num, int k) {// Kth Ancestor
        if (root == null) {
            return -1;
        }
        if (root.data == num) {
            return 0;
        }

        int leftDist = kthAncestor(root.left, num, k);
        int rightDist = kthAncestor(root.right, num, k);
        
        if (leftDist==-1 && rightDist==-1) {
            return -1;
        }
        
        int max = Math.max(leftDist, rightDist);
        if (max+1 == k) {
            System.out.print(root.data);
        }
        return max+1;
    }

    public static int SumTree(Node root) {  // Transform of sum tree
        if (root == null) {
            return 0;
        }
        int left = SumTree(root.left);
        int right = SumTree(root.right);

        int data = root.data;
        int newleft = root.left==null ? 0 : root.left.data;
        int newright = root.right==null ? 0 : root.right.data;
        root.data = newleft + left + newright + right;

        return data;

    }
    
    public static void main(String[] args) {
        // int[] nodes = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        // BinaryTree tree = new BinaryTree();
        // Node root = tree.buildTree(nodes);
        // // System.out.println(tree.Sum(root));  // Sum of all Node in Binary Tree
        // System.out.println(tree.diameter2(root));  // Diameter of a Node - O(N^2)


        // Node root = new Node(1);
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // System.out.println(diameter(root).diam);  // Diameter of a Node - O(N)


        // Node root = new Node(1);  // check if subtree extists in another tree
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // Node subroot = new Node(2);  // check if subtree extists in another tree
        // subroot.left = new Node(4);
        // subroot.right = new Node(5);
        // System.out.println(isSubtree(root, subroot));


        // Node root = new Node(1);   // top view of a binary tree
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // topview(root);


        // Node root = new Node(1);   // Print kth level 
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // // kthLevel(root,3);
        // Kthlevel(root, 1, 3);


        // Node root = new Node(1);   // Lowest common Ancestors
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // System.out.println(LCAncestors(root, 4, 7).data);


        // Node root = new Node(1);   // Minimum distance between 2 Nodes
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // System.out.println(minDistance(root, 4, 3));


        // Node root = new Node(1);    // Kth Ancestor
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // root.right.left = new Node(6);
        // root.right.right = new Node(7);
        // kthAncestor(root, 4, 1);


        Node root = new Node(1);   // Transform of sum tree
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        SumTree(root);        
        MyBinaryTree.BinaryTree.preorder(root);
        System.out.println();

        


    }
}
