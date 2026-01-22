
import java.util.ArrayList;

/*  Bellman Ford algorithm -> 
    used when we want to find shortest paths in a directed graph in negative weighted 
    
    Note* - doesn't work for Negative Weight Cycles
    
    */


public class BellmanFord {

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

    public static void createGraph(ArrayList<Edge> graph) {

        graph.add(new Edge(0, 1, 2));
        graph.add(new Edge(0, 2, 4));

        graph.add(new Edge(1, 2, -4));

        graph.add(new Edge(2, 3, 2));

        graph.add(new Edge(3, 4, 4));
        
        graph.add(new Edge(4, 1, -1));
        
    }

    public static void bellmanford(ArrayList<Edge> graph, int src, int V) {
        int[] dist = new int[V];

        for (int i = 0; i < dist.length; i++) {
            if(i!=src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        for (int i = 0; i < V-1; i++) {
            
            for(int j = 0; j < graph.size(); j++) {
                Edge e = graph.get(j);

                if((dist[e.src] != Integer.MAX_VALUE) && (dist[e.src] + e.wt < dist[e.dest])) {         // relaxation step
                    dist[e.dest] = dist[e.src] + e.wt;
                }
            }
        }
            
        for (int i = 0; i < dist.length-1; i++) {
            System.out.print(dist[i] + " ");
        }

    }

    public static void main(String[] args) {
        int V = 6;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graphs = new ArrayList<>();

        createGraph(graphs);    

        bellmanford(graphs, 0, V);
    }
}
