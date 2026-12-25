# Graph

Package `Graph` menyediakan `Graph`, `VertexNode`, dan `Edge` berbasis *adjacency list* berbobot (tanpa `java.util.*`), memakai langsung `Queue.LinkedQueue` dan `Stack.LinkedStack`. Mendukung graph *undirected* maupun *directed*.

## Public API Utama (`Graph`)

| Method | Deskripsi | Kompleksitas |
|---|---|---|
| `addVertex(String)` | Menambah vertex unik | O(V) |
| `addEdge(String, String[, int])` | Menambah/memperbarui edge (bobot default `1`) | O(V + degree) |
| `removeEdge(String, String)` | Menghapus edge | O(V + degree) |
| `removeVertex(String)` | Menghapus vertex beserta semua referensi edge-nya | O(V + E) |
| `isInGraph(String)`, `isEdge(String, String)` | Cek keberadaan vertex/edge | O(V) / O(V + degree) |
| `getVertex`, `getVertices`, `getEdges`, `getNumberOfVertex`, `getNumOfEdges` | Operasi akses ADT | O(1) – O(V) |
| `printAdjacencyList()` / `printGraph()` | Menampilkan adjacency list berbobot | O(V + E) |
| `getAdjacencyMatrix()` / `printAdjacencyMatrix()` | Menghasilkan/menampilkan adjacency matrix | O(V²) |
| `bfs(String)` | Breadth-First Search (`LinkedQueue`) | O(V(V + E)) / O(V + E) struktur |
| `dfs(String)` / `dfsRecursive(String)` | Depth-First Search (`LinkedStack` & rekursif) | O(V(V + E)) / O(V + E) struktur |
| `topologicalSort()` | Kahn's algorithm untuk DAG (+ deteksi *cycle*) | O(V²) |
| `prim(String)` | Minimum Spanning Tree (undirected) | O(V²) |
| `kruskal()` | Minimum Spanning Tree (Union-Find, undirected) | O(E² + E log V) |
| `dijkstra(String)` / `shortestPath(String, String)` | Jalur terpendek bobot non-negatif | O(V²) |

> Catatan: implementasi ini sengaja tidak menggunakan `HashMap`/`PriorityQueue` dari `java.util.*`, melainkan pure linked list + array lookup sehingga sesuai kaidah pembelajaran *AlgoDat*.

## Menjalankan Contoh

```powershell
java -cp bin examples.graph.GraphMain
```
