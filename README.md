# AlgoDat Library (Bayu)

Implementasi struktur data dan algoritma berbahasa Java untuk mata kuliah **Algoritma dan Struktur Data (AlgoDat)**, dirapikan menjadi satu library modular ber-package yang siap pakai.

## Struktur Project

```text
AlgoDat_Bayu/
├── LinkedList/
│   ├── Node.java
│   ├── DoubleNode.java
│   ├── LinkedList.java
│   ├── SinglyLinkedList.java
│   ├── DoublyLinkedList.java
│   └── Entity.java
├── Queue/
│   ├── Queue.java
│   ├── LinkedQueue.java
│   ├── DoublyLinkedQueue.java
│   ├── CircularArrayQueue.java
│   ├── PriorityNode.java
│   └── PriorityQueue.java
├── Stack/
│   ├── Stack.java
│   ├── LinkedStack.java
│   └── InfixToPostfix.java
├── Sorting/
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── MergeSort.java
│   ├── QuickSort.java
│   └── ShellSort.java
├── Tree/
│   ├── TreeNode.java
│   ├── BinarySearchTree.java
│   └── ExpressionTree.java
├── Graph/
│   ├── Edge.java
│   ├── VertexNode.java
│   └── Graph.java
├── examples/
│   ├── linkedlist/MainNode.java
│   ├── sorting/SortingMain.java
│   ├── queue/QueueMain.java
│   ├── stack/StackMain.java
│   ├── tree/TreeMain.java
│   └── graph/GraphMain.java
├── bin/
├── AlgoDat_Bayu.jar
├── API.md
└── README.md
```

## Ringkasan Package

| Package | Isi |
|---|---|
| `LinkedList` | `Node`, `DoubleNode`, `LinkedList` (abstract), `SinglyLinkedList`, `DoublyLinkedList`, `Entity` |
| `Queue` | `Queue` (interface), `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` |
| `Stack` | `Stack` (interface), `LinkedStack`, `InfixToPostfix` |
| `Sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `MergeSort`, `QuickSort`, `ShellSort` |
| `Tree` | `TreeNode`, `BinarySearchTree` (traversal rekursif, stack, parent field, level-order, Binary Tree Sort), `ExpressionTree` |
| `Graph` | `VertexNode`, `Edge`, `Graph` (undirected & directed, Adjacency List & Matrix, BFS, DFS, Topological Sort, Prim, Kruskal, Dijkstra) |

Modul `Tree` dan `Graph` menggunakan langsung `Queue.LinkedQueue` dan `Stack.LinkedStack` buatan sendiri (tanpa `java.util.*`).

## Compile & Build JAR

Jalankan dari folder `AlgoDat_Bayu`:

```powershell
mkdir bin -Force
javac -d bin LinkedList\*.java Queue\*.java Stack\*.java Sorting\*.java Tree\*.java Graph\*.java examples\linkedlist\*.java examples\sorting\*.java examples\queue\*.java examples\stack\*.java examples\tree\*.java examples\graph\*.java
jar --create --file AlgoDat_Bayu.jar -C bin LinkedList -C bin Queue -C bin Stack -C bin Sorting -C bin Tree -C bin Graph
```

## Menjalankan Contoh Program

```powershell
java -cp bin examples.linkedlist.MainNode
java -cp bin examples.sorting.SortingMain
java -cp bin examples.queue.QueueMain
java -cp bin examples.stack.StackMain
java -cp bin examples.tree.TreeMain
java -cp bin examples.graph.GraphMain
```

Dokumentasi method lengkap tersedia di [API.md](API.md).
