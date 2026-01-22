import java.util.*;

public class CycleDirected {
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

        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));

        graph[2].add(new Edge(2, 3, 1));

        graph[3].add(new Edge(3, 0, 1));
        
    }

    public static boolean isCycleUtil(ArrayList<Edge> graph[], int curr, boolean visit[], boolean stack[]) {
        visit[curr] = true;
        stack[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if(stack[e.dest]) {
                return true;
            }
            if(!visit[e.dest]) {
                if(isCycleUtil(graph, e.dest, visit, stack)) {
                    return true;
                }
            }
        }
        stack[curr] = false;
        return false;
    }


    public static boolean isCycle(ArrayList<Edge> graph[]) {
        boolean visit[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if(!visit[i]) {
                if(isCycleUtil(graph, i, visit, stack)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> graph[] = new ArrayList[V];

        createGraph(graph);

        System.out.println(isCycle(graph) ? "Yes" : "No");
    }
}
