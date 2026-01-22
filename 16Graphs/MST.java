/*  Minimum Spanning Tree (MST)
A minimum spanning tree (MST) or minimum weight spanning tree is a 
[subset] of the edges of a connected, [edge-weighted undirected graph] that 
connects all the vertices together, without any cycles and with the 
minimum possible total edge weight. 

meaning -> no cycles | all vertices should connect | overall minimum weight

there are 2 algorithm ->    Prim's algorithm and Kruskal's algorithm
*/

import java.util.*;

public class MST {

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

        graph[0].add(new Edge(0, 1, 10));
        graph[0].add(new Edge(0, 2, 15));
        graph[0].add(new Edge(0, 3, 30));

        graph[1].add(new Edge(1, 0, 10));
        graph[1].add(new Edge(1, 3, 40));

        graph[2].add(new Edge(2, 0, 15));
        graph[2].add(new Edge(2, 3, 30));

        graph[3].add(new Edge(3, 1, 40));
        graph[3].add(new Edge(3, 2,50));
        
    }

    static class Pair {
        int v;
        int cost;

        Pair(int v, int cost) {
            this.v = v;
            this.cost = cost;
        }

    }

    public static void prim(ArrayList<Edge>[] graph) {
        boolean[] visit = new boolean[graph.length];

        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> a.cost - b.cost);

        pq.add(new Pair(0, 0));
        int finalCost = 0;

        while(!pq.isEmpty()) {
            Pair curr = pq.remove();

            if(!visit[curr.v]) {
                visit[curr.v] = true;
                finalCost += curr.cost;

                for (int i = 0; i < graph[curr.v].size(); i++) {
                    Edge e = graph[curr.v].get(i);
                    pq.add(new Pair(e.dest, e.wt));
                }
            }
        }

        System.out.println("Final min cost = " + finalCost);
    }

    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        prim(graph);

    }
}
