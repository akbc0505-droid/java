import java.util.*;

public class Practice {

    public static void motherVertexUtil(ArrayList<Edge>[] graph, int curr, boolean vis[]) {
        vis[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if(!vis[e.dest]) {
                motherVertexUtil(graph, e.dest, vis);
            }
        }
    }

    public static void motherVertex(ArrayList<Edge>[] graph) {
        boolean vis[] = new boolean[graph.length];
        int canditate = -1;

        for (int i = 0; i < graph.length; i++) {
            if(!vis[i]) {
                motherVertexUtil(graph, i, vis);
                canditate = i;
            }
        }

        vis = new boolean[graph.length];
        motherVertexUtil(graph, canditate, vis);

        for (int i = 0; i < vis.length; i++) {
            if(vis[i]==false) {
                System.out.println("No answer");
                return;
            }
        }

        System.out.println("Mother Vertex = " + canditate);
    }

    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    public static void createGraph(int[][] tasks, ArrayList<Edge> graph[]){

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < tasks.length; i++) {
            int dest = tasks[i][0];
            int src = tasks[i][1];
            graph[src].add(new Edge(src, dest));
        }
    }

    public static boolean isPossibleUtil(ArrayList<Edge> graph[], boolean[] vis, int curr, boolean[] stack) {
        vis[curr] = true;
        stack[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if(stack[e.dest]) {
                return true;
            }
            if(!vis[e.dest]) {
                if(isPossibleUtil(graph, vis, e.dest, stack)) {
                    return true;
                }
            }
            
        }

        stack[curr] = false;
        return false;
    }

    public static boolean isPossible(ArrayList<Edge> graph[]) {
        boolean[] vis = new boolean[graph.length];
        boolean[] stack = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if(!vis[i]) {
                if(isPossibleUtil(graph, vis, i, stack)){
                    return false;
                }
            }
        }

        return true;
    }

    public static void dfs(int[][] matrix, int n, int m, int i, int j, boolean[][] vis, boolean[] isEnd) {

        if(i<0 || j<0 || matrix[i][j]==0 || i>=n || j>=m || vis[i][j]) {
            return;
        }

        if(i==0 || j==0 || i==n-1 || j==m-1) {
            isEnd[0] = true;
        }

        vis[i][j] = true;

        dfs(matrix, n, m, i, j-1, vis, isEnd);
        dfs(matrix, n, m, i, j+1, vis, isEnd);
        dfs(matrix, n, m, i-1, j, vis, isEnd);
        dfs(matrix, n, m, i+1, j, vis, isEnd);
    }

    public static int countClosedisland(int[][] matrix, int n, int m) {
        boolean[][] vis = new boolean[n][m];
        int result = 0;

        for (int i = 1; i < n-1; i++) {
            for (int j = 1; j < m-1; j++) {
                if(matrix[i][j]==1 && !vis[i][j] && i!=0 && j!=0 && i!=n-1 && j!=m-1) {
                    boolean[] isEnd = new boolean[1];
                    dfs(matrix, n, m, i, j, vis, isEnd);

                    if(!isEnd[0]) {
                        result++;
                    }
                }
            }
        }

        return result;
    }
    
    public static void main(String[] args) {
        // int V = 2;
        // int[][] tasks = {{1,0},{0,1}};
        // @SuppressWarnings("unchecked")
        // ArrayList<Edge> graph[] = new ArrayList[V];
        // createGraph(tasks, graph);

        // if(isPossible(graph)) {
        //     System.out.println("possible");
        // } else {
        //     System.out.println("Not possible");
        // }


        int n = 5, m = 8;
        int[][] matrix = {{0, 0, 0, 0, 0, 0, 0, 1 },
                          {0, 1, 1, 1, 1, 0, 0, 1},
                          {0, 1, 0, 1, 0, 0, 0, 1},
                          {0, 1, 1, 1, 1, 0, 1, 0 },
                          {0, 0, 0, 0, 0, 0, 0, 1}};
        System.out.print(countClosedisland(matrix, n, m));
    }
}
