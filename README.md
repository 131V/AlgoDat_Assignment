# Algorithm and Data Structure Library

Implementasi struktur data dan algoritma berbahasa Java untuk mata kuliah **Algoritma dan Struktur Data (AlgoDat)**, dirapikan menjadi satu library modular ber-package tanpa dependency eksternal pada struktur data utamanya.

**Author:** Bayu Khaldun Ardiansyah (F1D02510043)

## Struktur Project

```text
AlgoDat_Assignment/
├── LinkedList/
│   ├── README.md
│   ├── Node.java
│   ├── DoubleNode.java
│   ├── LinkedList.java
│   ├── SinglyLinkedList.java
│   ├── DoublyLinkedList.java
│   └── Entity.java
├── Queue/
│   ├── README.md
│   ├── Queue.java
│   ├── EmptyQueueException.java
│   ├── LinkedQueue.java
│   ├── DoublyLinkedQueue.java
│   ├── CircularArrayQueue.java
│   ├── PriorityNode.java
│   └── PriorityQueue.java
├── Stack/
│   ├── README.md
│   ├── Stack.java
│   ├── EmptyStackException.java
│   ├── LinkedStack.java
│   └── InfixToPostfix.java
├── Sorting/
│   ├── README.md
│   ├── BubbleSort.java
│   ├── SelectionSort.java
│   ├── InsertionSort.java
│   ├── ShellSort.java
│   ├── MergeSort.java
│   └── QuickSort.java
├── Tree/
│   ├── README.md
│   ├── TreeNode.java
│   ├── BinarySearchTree.java
│   └── ExpressionTree.java
├── Graph/
│   ├── README.md
│   ├── Edge.java
│   ├── VertexNode.java
│   └── Graph.java
├── examples/
│   ├── README.md
│   ├── BENCHMARK.md
│   ├── linkedlist/MainNode.java
│   ├── sorting/SortingMain.java
│   ├── queue/QueueMain.java
│   ├── stack/StackMain.java
│   ├── tree/TreeMain.java
│   ├── graph/GraphMain.java
│   └── benchmark/MainBenchmark.java
├── bin/
├── AlgoDat_Bayu.jar
├── API.md
└── README.md
```

## Dokumentasi per Package

| Package | Class / Interface Utama | Dokumentasi |
|---|---|---|
| `LinkedList` | `Node`, `DoubleNode`, `LinkedList`, `SinglyLinkedList`, `DoublyLinkedList`, `Entity` | [LinkedList/README.md](LinkedList/README.md) |
| `Queue` | `Queue`, `EmptyQueueException`, `LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`, `PriorityNode`, `PriorityQueue` | [Queue/README.md](Queue/README.md) |
| `Stack` | `Stack`, `EmptyStackException`, `LinkedStack`, `InfixToPostfix` | [Stack/README.md](Stack/README.md) |
| `Sorting` | `BubbleSort`, `SelectionSort`, `InsertionSort`, `ShellSort`, `MergeSort`, `QuickSort` (`LinkedList` & `int[]`) | [Sorting/README.md](Sorting/README.md) |
| `Tree` | `TreeNode`, `BinarySearchTree`, `ExpressionTree` | [Tree/README.md](Tree/README.md) |
| `Graph` | `VertexNode`, `Edge`, `Graph` | [Graph/README.md](Graph/README.md) |
| `examples` | Program demo & `MainBenchmark` | [examples/README.md](examples/README.md), [examples/BENCHMARK.md](examples/BENCHMARK.md) |

Dokumentasi signature lengkap tersedia di [API.md](API.md).

## Ringkasan Kompleksitas

| Struktur / Algoritma | Operasi Utama |
|---|---|
| `LinkedList` | `append`, `prepend`, `removeFirst`: O(1); `get`, `insert`, `remove`: O(n) |
| `Queue` (`LinkedQueue`, `DoublyLinkedQueue`, `CircularArrayQueue`) | `enqueue`, `dequeue`, `peek`: O(1) |
| `Stack` (`LinkedStack`) | `push`, `pop`, `peek`: O(1) |
| `Tree` (`BinarySearchTree`) | `insert`, `search`, `delete`: O(log n) avg / O(n) worst; traversal: O(n) |
| `Graph` (linked list + array) | Adjacency Matrix: O(V²); Dijkstra / Prim / Topological Sort: O(V²); Kruskal: O(E² + E log V) |
| `Sorting` | Lihat [Sorting/README.md](Sorting/README.md) & [examples/BENCHMARK.md](examples/BENCHMARK.md) |

## Compile & Build JAR

```powershell
mkdir bin -Force
javac -encoding UTF-8 -d bin LinkedList\*.java Queue\*.java Stack\*.java Sorting\*.java Tree\*.java Graph\*.java examples\linkedlist\*.java examples\sorting\*.java examples\queue\*.java examples\stack\*.java examples\tree\*.java examples\graph\*.java examples\benchmark\*.java
jar --create --file AlgoDat_Bayu.jar -C bin LinkedList -C bin Queue -C bin Stack -C bin Sorting -C bin Tree -C bin Graph
```

## Menjalankan Demo & Benchmark

```powershell
java -cp bin examples.linkedlist.MainNode
java -cp bin examples.sorting.SortingMain
java -cp bin examples.queue.QueueMain
java -cp bin examples.stack.StackMain
java -cp bin examples.tree.TreeMain
java -cp bin examples.graph.GraphMain
java -cp bin examples.benchmark.MainBenchmark
```

## Hasil Verifikasi Singkat

- Seluruh demo (`linkedlist`, `sorting`, `queue`, `stack`, `tree`, `graph`) berjalan tanpa error.
- `InfixToPostfix`: `2 ^ 3 ^ 2` menghasilkan `232^^` (*right-associative*) dan `(A + B) % C` menghasilkan `AB+C%`.
- Keenam algoritma sorting cocok dengan `Arrays.sort()` (`true`) pada `n = 5.000` (detail di [examples/BENCHMARK.md](examples/BENCHMARK.md)).
