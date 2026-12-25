# API Documentation — AlgoDat_Bayu

## Struktur Package

| Package | Class utama |
|---|---|
| `LinkedList` | `Node`, `DoubleNode`, `LinkedList`, `SinglyLinkedList`, `DoublyLinkedList`, `Entity` |
| `Queue` | `Queue`, `EmptyQueueException`, `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` |
| `Stack` | `Stack`, `EmptyStackException`, `LinkedStack`, `InfixToPostfix` |
| `Sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort`, `ShellSort` |
| `Tree` | `TreeNode`, `BinarySearchTree`, `ExpressionTree` |
| `Graph` | `VertexNode`, `Edge`, `Graph` |

## `Tree.BinarySearchTree`

| Method | Perilaku |
|---|---|
| `insert(int value)` | Menyisipkan node ke BST (duplikat diabaikan) |
| `insertAllowDuplicate(int value)` | Menyisipkan node ke BST (duplikat diletakkan di subtree kanan) |
| `search(int value)` / `findNode(int value)` | Mencari nilai di BST |
| `delete(int value)` | Menghapus node (leaf, 1 child, atau 2 child dengan inorder successor) |
| `findMin()` / `findMax()` | Mengembalikan nilai terkecil / terbesar |
| `size()` | Jumlah seluruh node |
| `height()` / `heightByEdges()` | Tinggi berbasis jumlah node (empty = 0) / jumlah edge (empty = -1) |
| `depth(int value)` | Kedalaman node dari root dalam jumlah edge |
| `countLeaves()` / `countInternalNodes()` | Jumlah leaf / internal node |
| `isStrictlyBinary()` | `true` jika setiap node punya 0 atau 2 child |
| `isComplete()` | `true` jika terisi berurutan kiri ke kanan (definisi CS201, memakai `LinkedQueue`) |
| `isPerfect()` | `true` jika setiap level penuh dan tinggi subtree sama (definisi slide PDF 1) |
| `preOrderRecursive()` / `preOrderIterative()` | Traversal Node-Left-Right (rekursif & `LinkedStack`) |
| `inOrderRecursive()` / `inOrderIterative()` / `inOrderWithParent()` | Traversal Left-Node-Right (rekursif, `LinkedStack`, & parent field) |
| `postOrderRecursive()` / `postOrderIterative()` | Traversal Left-Right-Node (rekursif & `LinkedStack` dengan state) |
| `levelOrder()` | Traversal per level (memakai `LinkedQueue`) |
| `binaryTreeSort(int[] input)` | Static helper mengurutkan `int[]` lewat BST |
| `printTree()` | Visualisasi ASCII struktur tree |

## `Tree.ExpressionTree`

| Method | Perilaku |
|---|---|
| `leaf(String operand)` / `branch(String op, ExprNode left, ExprNode right)` | Membentuk node operand / operator |
| `toPrefix()` / `toInfix()` / `toPostfix()` / `toLevelOrder()` | Traversal ekspresi |
| `evaluate()` | Menghitung nilai ekspresi (`+`, `-`, `*`, `/`) |

## `Graph.Graph`

Konstruktor: `new Graph()` (undirected) atau `new Graph(boolean directed)`.

| Method | Perilaku |
|---|---|
| `addVertex(String vertex)` | Menambah vertex unik |
| `addEdge(String from, String to)` / `addEdge(from, to, weight)` | Menambah atau memperbarui edge |
| `removeEdge(String from, String to)` | Menghapus edge |
| `removeVertex(String vertex)` | Menghapus vertex beserta seluruh referensi edge-nya |
| `isInGraph(String vertex)` / `isEdge(String from, String to)` | Pengecekan keberadaan vertex / edge |
| `getVertex(String)` / `getVertices()` / `getEdges(String)` | Mengakses vertex & daftar edge |
| `getNumberOfVertex()` / `getNumOfEdges(String)` | Jumlah vertex / derajat keluar vertex |
| `printAdjacencyList()` / `printGraph()` | Menampilkan adjacency list berbobot |
| `getAdjacencyMatrix()` / `printAdjacencyMatrix()` | Menghasilkan / menampilkan adjacency matrix |
| `bfs(String start)` | Breadth-First Search (memakai `Queue.LinkedQueue`) |
| `dfs(String start)` / `dfsRecursive(String start)` | Depth-First Search iteratif (`Stack.LinkedStack`) & rekursif |
| `topologicalSort()` | Kahn's algorithm untuk DAG (+ deteksi cycle) |
| `prim(String start)` | Minimum Spanning Tree dengan algoritma Prim |
| `kruskal()` | Minimum Spanning Tree dengan algoritma Kruskal (Union-Find) |
| `dijkstra(String start)` / `shortestPath(String start, String target)` | Jalur terpendek (menolak bobot negatif) |

## `Queue` & `Stack` Exceptions

- `Queue.EmptyQueueException` (`RuntimeException`) dilempar oleh `dequeue()` dan `peek()` saat queue kosong (`LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityQueue`).
- `CircularArrayQueue(int capacity)` melempar `IllegalArgumentException` jika `capacity <= 0`.
- `Stack.EmptyStackException` (`RuntimeException`) dilempar oleh `pop()` dan `peek()` saat stack kosong (`LinkedStack`).
- `Stack.InfixToPostfix.convert(String)` mendukung `+`, `-`, `*`, `/`, `%`, `^` (*right-associative*), dan kurung `(` `)`.

## `Sorting`

Semua class (`BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort`) menyediakan:
- `public static void sort(LinkedList list)` (`MergeSort.merge()` iteratif agar aman dari `StackOverflowError`)
- `public static void sort(int[] data)` (`ShellSort` juga menyediakan `shellSort(int[] data)`)
