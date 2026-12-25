package Graph;

import Queue.LinkedQueue;
import Queue.Queue;
import Stack.LinkedStack;
import Stack.Stack;

public class Graph {
    private static final int INF = Integer.MAX_VALUE / 4;

    private final boolean directed;
    private VertexNode head = null;
    private VertexNode tail = null;
    private int vertexCount = 0;

    public Graph() {
        this(false);
    }

    public Graph(boolean directed) {
        this.directed = directed;
    }

    public boolean isDirected() {
        return directed;
    }

    // ==================== Operasi Dasar Graph ADT ====================

    public void addVertex(String vertex) {
        if (vertex == null || isInGraph(vertex)) {
            return;
        }

        VertexNode newNode = new VertexNode(vertex);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        vertexCount++;
    }

    public void addEdge(String from, String to) {
        addEdge(from, to, 1);
    }

    public void addEdge(String from, String to, int weight) {
        if (from == null || to == null) {
            return;
        }

        addVertex(from);
        addVertex(to);

        getVertex(from).addOrUpdateNeighbor(to, weight);
        if (!directed && !from.equals(to)) {
            getVertex(to).addOrUpdateNeighbor(from, weight);
        }
    }

    public void removeEdge(String from, String to) {
        VertexNode fromNode = getVertex(from);
        if (fromNode != null) {
            fromNode.removeNeighbor(to);
        }

        if (!directed && from != null && !from.equals(to)) {
            VertexNode toNode = getVertex(to);
            if (toNode != null) {
                toNode.removeNeighbor(from);
            }
        }
    }

    public void removeVertex(String vertex) {
        if (head == null || vertex == null) {
            return;
        }

        VertexNode prev = null;
        VertexNode current = head;
        boolean found = false;

        while (current != null) {
            if (current.name.equals(vertex)) {
                if (prev == null) {
                    head = current.next;
                } else {
                    prev.next = current.next;
                }
                if (current == tail) {
                    tail = prev;
                }
                vertexCount--;
                found = true;
                break;
            }
            prev = current;
            current = current.next;
        }

        if (!found) {
            return;
        }

        VertexNode node = head;
        while (node != null) {
            node.removeNeighbor(vertex);
            node = node.next;
        }
    }

    public boolean isInGraph(String vertex) {
        return getVertex(vertex) != null;
    }

    public boolean isEdge(String from, String to) {
        VertexNode fromNode = getVertex(from);
        if (fromNode == null || to == null) {
            return false;
        }
        return fromNode.findNeighbor(to) != null;
    }

    public VertexNode getVertex(String name) {
        if (name == null) {
            return null;
        }
        VertexNode current = head;
        while (current != null) {
            if (current.name.equals(name)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public String[] getVertices() {
        String[] names = new String[vertexCount];
        VertexNode current = head;
        int i = 0;
        while (current != null) {
            names[i++] = current.name;
            current = current.next;
        }
        return names;
    }

    public Edge[] getEdges(String vertex) {
        VertexNode node = getVertex(vertex);
        if (node == null) {
            return new Edge[0];
        }
        return node.getEdges();
    }

    public int getNumberOfVertex() {
        return vertexCount;
    }

    public int getNumOfEdges(String vertex) {
        VertexNode node = getVertex(vertex);
        if (node == null) {
            return 0;
        }
        return node.degree;
    }

    // ==================== Representasi Graph ====================

    public void printGraph() {
        printAdjacencyList();
    }

    public void printAdjacencyList() {
        System.out.println("Adjacency List (" + (directed ? "Directed" : "Undirected") + "):");
        if (head == null) {
            System.out.println("  (graph kosong)");
            return;
        }

        VertexNode current = head;
        while (current != null) {
            System.out.print("  " + current.name + " -> ");
            Edge edge = current.adjHead;
            if (edge == null) {
                System.out.print("(tidak ada)");
            } else {
                while (edge != null) {
                    System.out.print(edge.to + "(" + edge.weight + ")");
                    if (edge.next != null) {
                        System.out.print(" -> ");
                    }
                    edge = edge.next;
                }
            }
            System.out.println();
            current = current.next;
        }
    }

    public int[][] getAdjacencyMatrix() {
        String[] names = getVertices();
        int[][] matrix = new int[vertexCount][vertexCount];

        for (int i = 0; i < vertexCount; i++) {
            for (int j = 0; j < vertexCount; j++) {
                matrix[i][j] = (i == j) ? 0 : INF;
            }
        }

        for (int i = 0; i < vertexCount; i++) {
            Edge edge = getVertex(names[i]).adjHead;
            while (edge != null) {
                int j = indexOf(names, edge.to);
                if (j != -1) {
                    matrix[i][j] = edge.weight;
                }
                edge = edge.next;
            }
        }
        return matrix;
    }

    public void printAdjacencyMatrix() {
        System.out.println("Adjacency Matrix (" + (directed ? "Directed" : "Undirected") + "):");
        if (vertexCount == 0) {
            System.out.println("  (graph kosong)");
            return;
        }

        String[] names = getVertices();
        int[][] matrix = getAdjacencyMatrix();

        System.out.print("     ");
        for (int j = 0; j < vertexCount; j++) {
            System.out.printf("%4s", names[j]);
        }
        System.out.println();

        for (int i = 0; i < vertexCount; i++) {
            System.out.printf("%4s ", names[i]);
            for (int j = 0; j < vertexCount; j++) {
                if (matrix[i][j] >= INF) {
                    System.out.printf("%4s", "INF");
                } else {
                    System.out.printf("%4d", matrix[i][j]);
                }
            }
            System.out.println();
        }
    }

    // ==================== Traversal: BFS & DFS (LinkedQueue & LinkedStack) ====================

    public void bfs(String start) {
        if (!isInGraph(start)) {
            System.out.println("Vertex tidak ditemukan: " + start);
            return;
        }

        String[] names = getVertices();
        boolean[] visited = new boolean[vertexCount];
        Queue queue = new LinkedQueue();

        visited[indexOf(names, start)] = true;
        queue.enqueue(start);

        System.out.print("BFS dari " + start + ": ");
        while (!queue.isEmpty()) {
            String current = (String) queue.dequeue();
            System.out.print(current + " ");

            Edge edge = getVertex(current).adjHead;
            while (edge != null) {
                int idx = indexOf(names, edge.to);
                if (!visited[idx]) {
                    visited[idx] = true;
                    queue.enqueue(edge.to);
                }
                edge = edge.next;
            }
        }
        System.out.println();
    }

    public void dfs(String start) {
        if (!isInGraph(start)) {
            System.out.println("Vertex tidak ditemukan: " + start);
            return;
        }

        String[] names = getVertices();
        boolean[] visited = new boolean[vertexCount];
        Stack stack = new LinkedStack();

        stack.push(start);

        System.out.print("DFS (iteratif) dari " + start + ": ");
        while (!stack.isEmpty()) {
            String current = (String) stack.pop();
            int currentIdx = indexOf(names, current);
            if (visited[currentIdx]) {
                continue;
            }

            visited[currentIdx] = true;
            System.out.print(current + " ");

            String[] neighbors = getVertex(current).getNeighborNames();
            for (int i = neighbors.length - 1; i >= 0; i--) {
                int idx = indexOf(names, neighbors[i]);
                if (!visited[idx]) {
                    stack.push(neighbors[i]);
                }
            }
        }
        System.out.println();
    }

    public void dfsRecursive(String start) {
        if (!isInGraph(start)) {
            System.out.println("Vertex tidak ditemukan: " + start);
            return;
        }

        String[] names = getVertices();
        boolean[] visited = new boolean[vertexCount];

        System.out.print("DFS (rekursif) dari " + start + ": ");
        dfsHelper(start, names, visited);
        System.out.println();
    }

    private void dfsHelper(String name, String[] names, boolean[] visited) {
        int idx = indexOf(names, name);
        visited[idx] = true;
        System.out.print(name + " ");

        Edge edge = getVertex(name).adjHead;
        while (edge != null) {
            int nextIdx = indexOf(names, edge.to);
            if (!visited[nextIdx]) {
                dfsHelper(edge.to, names, visited);
            }
            edge = edge.next;
        }
    }

    // ==================== Topological Sort (Kahn's Algorithm) ====================

    public void topologicalSort() {
        if (!directed) {
            System.out.println("Topological Sort hanya berlaku untuk directed graph (DAG).");
            return;
        }

        String[] names = getVertices();
        int[] indegree = new int[vertexCount];

        for (int i = 0; i < vertexCount; i++) {
            Edge edge = getVertex(names[i]).adjHead;
            while (edge != null) {
                int targetIdx = indexOf(names, edge.to);
                if (targetIdx != -1) {
                    indegree[targetIdx]++;
                }
                edge = edge.next;
            }
        }

        Queue queue = new LinkedQueue();
        for (int i = 0; i < vertexCount; i++) {
            if (indegree[i] == 0) {
                queue.enqueue(names[i]);
            }
        }

        String[] order = new String[vertexCount];
        int count = 0;

        while (!queue.isEmpty()) {
            String u = (String) queue.dequeue();
            order[count++] = u;

            Edge edge = getVertex(u).adjHead;
            while (edge != null) {
                int vIdx = indexOf(names, edge.to);
                indegree[vIdx]--;
                if (indegree[vIdx] == 0) {
                    queue.enqueue(names[vIdx]);
                }
                edge = edge.next;
            }
        }

        if (count != vertexCount) {
            System.out.println("Graph memiliki cycle! Tidak memiliki topological ordering.");
            return;
        }

        System.out.print("Topological Order (Kahn): ");
        for (int i = 0; i < count; i++) {
            System.out.print(order[i]);
            if (i < count - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }

    // ==================== Minimum Spanning Tree: Prim & Kruskal ====================

    public void prim(String start) {
        if (directed) {
            System.out.println("Prim MST hanya berlaku untuk undirected graph.");
            return;
        }
        if (!isInGraph(start)) {
            System.out.println("Vertex tidak ditemukan: " + start);
            return;
        }

        String[] names = getVertices();
        boolean[] inTree = new boolean[vertexCount];
        int[] key = new int[vertexCount];
        int[] parent = new int[vertexCount];

        for (int i = 0; i < vertexCount; i++) {
            key[i] = INF;
            parent[i] = -1;
        }

        key[indexOf(names, start)] = 0;

        int totalWeight = 0;
        int visitedCount = 0;

        System.out.println("Prim MST (mulai dari " + start + "):");
        for (int step = 0; step < vertexCount; step++) {
            int u = extractMinIndex(key, inTree);
            if (u == -1) {
                break;
            }

            inTree[u] = true;
            visitedCount++;

            if (parent[u] != -1) {
                System.out.println("  " + names[parent[u]] + " - " + names[u] + " (" + key[u] + ")");
                totalWeight += key[u];
            }

            Edge edge = getVertex(names[u]).adjHead;
            while (edge != null) {
                int v = indexOf(names, edge.to);
                if (!inTree[v] && edge.weight < key[v]) {
                    key[v] = edge.weight;
                    parent[v] = u;
                }
                edge = edge.next;
            }
        }

        if (visitedCount < vertexCount) {
            System.out.println("  (Peringatan: graph tidak terhubung seluruhnya!)");
        }
        System.out.println("Total bobot MST: " + totalWeight);
    }

    public void kruskal() {
        if (directed) {
            System.out.println("Kruskal MST hanya berlaku untuk undirected graph.");
            return;
        }
        if (vertexCount == 0) {
            System.out.println("Graph kosong.");
            return;
        }

        String[] names = getVertices();
        Edge[] edges = collectUniqueEdges(names);
        sortEdgesByWeight(edges);

        int[] parent = new int[vertexCount];
        for (int i = 0; i < vertexCount; i++) {
            parent[i] = i;
        }

        int totalWeight = 0;
        int edgesUsed = 0;

        System.out.println("Kruskal MST:");
        for (int i = 0; i < edges.length && edgesUsed < vertexCount - 1; i++) {
            Edge e = edges[i];
            int u = indexOf(names, e.from);
            int v = indexOf(names, e.to);

            int rootU = findRoot(parent, u);
            int rootV = findRoot(parent, v);

            if (rootU != rootV) {
                parent[rootU] = rootV;
                System.out.println("  " + e.from + " - " + e.to + " (" + e.weight + ")");
                totalWeight += e.weight;
                edgesUsed++;
            }
        }

        if (edgesUsed < vertexCount - 1) {
            System.out.println("  (Peringatan: graph tidak terhubung seluruhnya!)");
        }
        System.out.println("Total bobot MST: " + totalWeight);
    }

    // ==================== Shortest Path: Dijkstra ====================

    public void dijkstra(String start) {
        if (!isInGraph(start)) {
            System.out.println("Vertex tidak ditemukan: " + start);
            return;
        }
        if (hasNegativeEdge()) {
            System.out.println("Dijkstra tidak mendukung bobot edge negatif.");
            return;
        }

        String[] names = getVertices();
        int[] dist = new int[vertexCount];
        int[] parent = new int[vertexCount];
        boolean[] sptSet = new boolean[vertexCount];

        runDijkstra(start, names, dist, parent, sptSet);

        System.out.println("Dijkstra Shortest Path dari " + start + ":");
        int sptWeight = 0;
        for (int i = 0; i < vertexCount; i++) {
            if (dist[i] >= INF) {
                System.out.printf("  %s -> %s : INF (tidak terjangkau)%n", start, names[i]);
            } else {
                System.out.printf("  %s -> %s : %-4d | Jalur: %s%n",
                        start, names[i], dist[i], buildPath(names, parent, i));
                if (parent[i] != -1) {
                    sptWeight += dist[i] - dist[parent[i]];
                }
            }
        }
        System.out.println("Total bobot shortest-path tree: " + sptWeight);
    }

    public void shortestPath(String start, String target) {
        if (!isInGraph(start) || !isInGraph(target)) {
            System.out.println("Vertex awal atau tujuan tidak ditemukan.");
            return;
        }
        if (hasNegativeEdge()) {
            System.out.println("Dijkstra tidak mendukung bobot edge negatif.");
            return;
        }

        String[] names = getVertices();
        int[] dist = new int[vertexCount];
        int[] parent = new int[vertexCount];
        boolean[] sptSet = new boolean[vertexCount];

        runDijkstra(start, names, dist, parent, sptSet);

        int targetIdx = indexOf(names, target);
        if (dist[targetIdx] >= INF) {
            System.out.println("Tidak ada jalur dari " + start + " ke " + target);
            return;
        }

        System.out.println("Jalur terpendek " + start + " -> " + target + ": "
                + buildPath(names, parent, targetIdx)
                + " (jarak = " + dist[targetIdx] + ")");
    }

    private void runDijkstra(String start, String[] names, int[] dist, int[] parent, boolean[] sptSet) {
        for (int i = 0; i < vertexCount; i++) {
            dist[i] = INF;
            parent[i] = -1;
            sptSet[i] = false;
        }

        dist[indexOf(names, start)] = 0;

        for (int step = 0; step < vertexCount; step++) {
            int u = extractMinIndex(dist, sptSet);
            if (u == -1) {
                break;
            }
            sptSet[u] = true;

            Edge edge = getVertex(names[u]).adjHead;
            while (edge != null) {
                int v = indexOf(names, edge.to);
                if (!sptSet[v] && dist[u] + edge.weight < dist[v]) {
                    dist[v] = dist[u] + edge.weight;
                    parent[v] = u;
                }
                edge = edge.next;
            }
        }
    }

    // ==================== Helper Internal ====================

    private int indexOf(String[] names, String target) {
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(target)) {
                return i;
            }
        }
        return -1;
    }

    private int extractMinIndex(int[] values, boolean[] visited) {
        int minVal = INF;
        int minIdx = -1;

        for (int i = 0; i < values.length; i++) {
            if (!visited[i] && values[i] < minVal) {
                minVal = values[i];
                minIdx = i;
            }
        }
        return minIdx;
    }

    private boolean hasNegativeEdge() {
        VertexNode current = head;
        while (current != null) {
            Edge edge = current.adjHead;
            while (edge != null) {
                if (edge.weight < 0) {
                    return true;
                }
                edge = edge.next;
            }
            current = current.next;
        }
        return false;
    }

    private Edge[] collectUniqueEdges(String[] names) {
        int totalDirected = 0;
        for (int i = 0; i < vertexCount; i++) {
            totalDirected += getVertex(names[i]).degree;
        }

        Edge[] temp = new Edge[totalDirected];
        int count = 0;

        for (int i = 0; i < vertexCount; i++) {
            Edge edge = getVertex(names[i]).adjHead;
            while (edge != null) {
                int j = indexOf(names, edge.to);
                if (i < j) {
                    temp[count++] = edge;
                }
                edge = edge.next;
            }
        }

        Edge[] result = new Edge[count];
        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    private void sortEdgesByWeight(Edge[] edges) {
        for (int i = 1; i < edges.length; i++) {
            Edge key = edges[i];
            int j = i - 1;
            while (j >= 0 && edges[j].weight > key.weight) {
                edges[j + 1] = edges[j];
                j--;
            }
            edges[j + 1] = key;
        }
    }

    private int findRoot(int[] parent, int index) {
        if (parent[index] != index) {
            parent[index] = findRoot(parent, parent[index]);
        }
        return parent[index];
    }

    private String buildPath(String[] names, int[] parent, int targetIdx) {
        Stack stack = new LinkedStack();
        int current = targetIdx;
        while (current != -1) {
            stack.push(names[current]);
            current = parent[current];
        }

        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());
            if (!stack.isEmpty()) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }
}
