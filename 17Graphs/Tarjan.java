/*  Bridge in Graphs
    Bridge is an edge whose deletion increases the graph's number of connected components */

import java.util.ArrayList;

public class Tarjan {

    static class Edge {
        int src;
        int dest;
        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    public static void createGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // graph[0].add(new Edge(0, 1));
        // graph[0].add(new Edge(0, 2));
        // graph[0].add(new Edge(0, 3));

        // graph[1].add(new Edge(1, 0));
        // graph[1].add(new Edge(1, 2));

        // graph[2].add(new Edge(2, 0));
        // graph[2].add(new Edge(2, 1));

        // graph[3].add(new Edge(3, 0));
        // graph[3].add(new Edge(3, 4));
        // graph[3].add(new Edge(3, 5));

        // graph[4].add(new Edge(4, 3));
        // graph[4].add(new Edge(4, 5));

        // graph[5].add(new Edge(5, 3));
        // graph[5].add(new Edge(5, 4));

        //-------------------------------------------------------------------------------------------------------------------

        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 3));

    }

    public static void dfs(ArrayList<Edge> graph[], int curr, int par, boolean vis[], int discoveryTime[], int low[], int time) {
        vis[curr] = true;
        discoveryTime[curr] = low[curr] = ++time;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            int neigh = e.dest;

            //case 1
            if(neigh == par) {
                continue;
            }
            //case 2
            else if(!vis[neigh]) {
                dfs(graph, neigh, curr, vis, discoveryTime, low, time);
                low[curr] = Math.min(low[curr], low[neigh]);

                if(discoveryTime[curr] < low[neigh]) {
                    System.out.println("Bridge : " + curr + " --- " + neigh);
                }
            }
            //case 3
            else {
                low[curr] = Math.min(low[curr], discoveryTime[neigh]);
            }
        }
    }

    public static void tarjanBridge(ArrayList<Edge> graph[], int V) {
        boolean vis[] = new boolean[V];
        int discoveryTime[] = new int[V];
        int low[] = new int[V];
        int time = 0;

        for (int i = 0; i < V; i++) {
            if(!vis[i]) {
                dfs(graph, i, -1, vis, discoveryTime, low, time);
            }
        }
    }

    public static void main(String[] args) {
        int V = 6;
        @SuppressWarnings("unchecked")
        ArrayList<Edge> graph[] = new ArrayList[V];

        createGraph(graph);

        tarjanBridge(graph, V);
    }
    
}
