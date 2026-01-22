
import java.util.ArrayList;

public class LowestCommonAncestor {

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

    public static boolean getPath(Node root, int node, ArrayList<Node> path) {
        if(root==null) {
            return false;
        }

        path.add(root);

        if(root.data==node) {
            return true;
        }

        boolean foundleft = getPath(root.left, node, path);
        boolean foundright = getPath(root.right, node, path);

        if(foundleft || foundright) {
            return true;
        }

        path.remove(path.size()-1);
        return false;
    }

    public static Node lca(Node root, int n1, int n2) {
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);
        getPath(root, n2, path2);

        int i=0;
        for(i=0;i<path1.size() && i<path2.size(); i++) {
            if(path1.get(i)!=path2.get(i)) {
                break;
            }
        }

        Node ans = path1.get(i-1);
        return ans;
    }

    public static Node lca2(Node root, int n1, int n2) {
        if(root==null) {
            return null;
        }

        if(root.data==n1 || root.data==n2) {
            return root;
        }

        Node left = lca2(root.left, n1, n2);
        Node right = lca2(root.right, n1, n2);

        if(right==null) {
            return left;
        }
        if(left==null) {
            return right;
        }
        
        return root;

    }

    public static int lcaDist(Node root, int n) {
        if(root==null) {
            return -1;
        }

        if(root.data==n) {
            return 0;
        }

        int left = lcaDist(root.left, n);
        int right = lcaDist(root.right, n);

        if(left==-1 && right==-1) {
            return -1;
        }
        else if(right==-1) {
            return left+1;
        } else {
            return right+1;
        }
    }

    public static int minimumDistance(Node root, int n1, int n2) {      // minimum distance of 2 nodes
        Node lca = lca2(root, n1, n2);
        int leftDistance = lcaDist(lca, n1);
        int rightDistance = lcaDist(lca, n2);

        return leftDistance + rightDistance;
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        // Node lca = lca2(root, 4, 6);         // lowest Common ancestor
        // System.out.println(lca.data);

        int dist = minimumDistance(root, 4, 6);
        System.out.println(dist);
        
    }
}

/*
                    1
                   / \
                  2   3
                 / \ / \
                4  5 6  7

                n1=4, n2=6      ans = 1

*/