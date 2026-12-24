package examples.graph;

import Graph.Graph;

public class GraphMain {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("1. Graph 0-8 (Materi Graph ADT)");
        System.out.println("==============================================");
        Graph g1 = new Graph(false);
        g1.addEdge("0", "1", 4);
        g1.addEdge("0", "7", 8);
        g1.addEdge("1", "2", 8);
        g1.addEdge("1", "7", 11);
        g1.addEdge("2", "3", 7);
        g1.addEdge("2", "8", 2);
        g1.addEdge("2", "5", 4);
        g1.addEdge("3", "4", 9);
        g1.addEdge("3", "5", 14);
        g1.addEdge("4", "5", 10);
        g1.addEdge("5", "6", 2);
        g1.addEdge("6", "7", 1);
        g1.addEdge("6", "8", 6);
        g1.addEdge("7", "8", 7);

        System.out.println("Jumlah vertex: " + g1.getNumberOfVertex());
        System.out.println("isInGraph(\"3\"): " + g1.isInGraph("3"));
        System.out.println("isEdge(\"2\", \"8\"): " + g1.isEdge("2", "8"));
        System.out.println("Derajat vertex \"2\": " + g1.getNumOfEdges("2"));
        System.out.println();

        g1.printAdjacencyList();
        System.out.println();
        g1.printAdjacencyMatrix();
        System.out.println();
        g1.bfs("0");
        g1.dfs("0");
        g1.dfsRecursive("0");
        System.out.println();
        g1.dijkstra("0");
        System.out.println();
        g1.prim("0");
        System.out.println();
        g1.kruskal();

        System.out.println("\n==============================================");
        System.out.println("2. Graph A-F (Prim vs Kruskal vs Dijkstra)");
        System.out.println("==============================================");
        Graph g2 = new Graph(false);
        g2.addEdge("A", "B", 5);
        g2.addEdge("A", "C", 4);
        g2.addEdge("B", "C", 3);
        g2.addEdge("B", "D", 6);
        g2.addEdge("B", "E", 7);
        g2.addEdge("C", "D", 8);
        g2.addEdge("C", "E", 9);
        g2.addEdge("D", "E", 4);
        g2.addEdge("D", "F", 3);
        g2.addEdge("E", "F", 5);

        g2.prim("A");
        System.out.println();
        g2.kruskal();
        System.out.println();
        g2.dijkstra("A");
        g2.shortestPath("A", "F");

        System.out.println("\n==============================================");
        System.out.println("3. DAG Topological Sort (Kahn's Algorithm)");
        System.out.println("==============================================");
        Graph dag = new Graph(true);
        dag.addEdge("A", "B");
        dag.addEdge("A", "C");
        dag.addEdge("B", "D");
        dag.addEdge("C", "D");

        dag.printAdjacencyList();
        dag.topologicalSort();
    }
}
