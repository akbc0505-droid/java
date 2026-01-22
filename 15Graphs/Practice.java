import java.util.*;

public class Practice {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    static class qItem {
        Node node;
        int depth;
        public qItem(Node node, int depth){
            this.node = node;
            this.depth = depth;
        }
    }

    public static int minDepth(Node root) {
        if(root==null) {
            return 0;
        }

        Queue<qItem> q = new LinkedList<>();

        q.add(new qItem(root, 1));

        while(q.isEmpty()==false) {
            qItem qi = q.remove();
            Node node = qi.node;
            int depth = qi.depth;

            if(node.left!=null && node.right!=null) {
                return depth+1;
            }

            if(node.left!=null) {
                q.add(new qItem(node.left, depth+1));
            }
            if(node.right!=null) {
                q.add(new qItem(node.right, depth+1));
            }
        }

        return 0;
    }



    static class Edge {
        int src;
        int dest;
        int wt;

        Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.wt = w;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[1].add(new Edge(1, 5, 1));
        graph[1].add(new Edge(1, 9, 1));

        graph[2].add(new Edge(2, 4, 1));
        graph[2].add(new Edge(2, 5, 1));

        graph[4].add(new Edge(4, 2, 1));

        graph[5].add(new Edge(5, 1, 1));
        graph[5].add(new Edge(5, 2, 1));
        graph[5].add(new Edge(5, 9, 1));

        graph[9].add(new Edge(9, 1, 1));
        graph[9].add(new Edge(9, 5, 1));

    }

    public static boolean isCycle(ArrayList<Edge>[] graph) {
        boolean[] visit = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if(!visit[i]) {
                if(isCycleUtil(graph, i, -1, visit)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean isCycleUtil(ArrayList<Edge>[] graph, int curr, int par, boolean visit[]) {
        visit[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(!visit[e.dest]) {
                return isCycleUtil(graph, e.dest, curr, visit);
            }
            else if(visit[e.dest] && e.dest!=par) {
                return true;
            }
        }

        return false;
    }


    static int[] dx = {-1,-1,-1,0,0,1,1,1};
    static int[] dy = {-1,0,1,-1,1,-1,0,1};
    public static int largestRegion(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        boolean[][] visited = new boolean[rows][cols];
        int max = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if(!visited[i][j] && matrix[i][j]==1) {
                    max = Math.max(max, dfs(matrix,  visited, i ,j));
                }
            }
        }

        return max;

    }

    public static int dfs(int[][] matrix, boolean visited[][], int x, int y) {
        visited[x][y] = true;

        int count = 1;

        for (int d = 0; d < 8; d++) {
            int nx = x + dx[d];
            int ny = y + dy[d];

            if(nx>=0 && ny>=0 && nx < matrix.length && ny <matrix[0].length && matrix[nx][ny]==1 && !visited[nx][ny]) {
                count += dfs(matrix, visited, nx, ny);
            }
        }

        return count;
    }


    

    public static void main(String[] args) {
        // int V = 10;
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge>[] graph = new ArrayList[V];

        // createGraph(graph);

        // System.out.println(isCycle(graph));



        // Node root = new Node(1);
        // root.left = new Node(2);
        // root.right = new Node(3);
        // root.left.left = new Node(4);
        // root.left.right = new Node(5);
        // System.out.println(minDepth(root));


        int[][] matrix = {
            {0, 0, 1, 1, 0},
            {0, 0, 1, 1, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 1}
        };

        System.out.println(largestRegion(matrix)); // 4
    }
}
