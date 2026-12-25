# Examples & Demo

Kumpulan program uji untuk setiap package di `AlgoDat_Bayu`.

| File | Isi |
|---|---|
| `examples/linkedlist/MainNode.java` | Demo `SinglyLinkedList` & pewarisan `Entity` |
| `examples/sorting/SortingMain.java` | Uji 6 algoritma sorting pada `LinkedList` |
| `examples/queue/QueueMain.java` | Demo `LinkedQueue`, `DoublyLinkedQueue`, palindrome, `CircularArrayQueue`, `PriorityQueue` |
| `examples/stack/StackMain.java` | Demo `LinkedStack` & `InfixToPostfix` (termasuk `^` *right-associative* dan `%`) |
| `examples/tree/TreeMain.java` | Demo `BinarySearchTree`, seluruh traversal, `Binary Tree Sort`, dan `ExpressionTree` |
| `examples/graph/GraphMain.java` | Demo Graph ADT, Adjacency List/Matrix, BFS, DFS, Dijkstra, Prim, Kruskal, dan Topological Sort |
| `examples/benchmark/MainBenchmark.java` | Benchmark sorting (`n = 1000, 10000, 100000`) & verifikasi terhadap `Arrays.sort()` (lihat [BENCHMARK.md](BENCHMARK.md)) |

## Menjalankan Demo

```powershell
java -cp bin examples.linkedlist.MainNode
java -cp bin examples.sorting.SortingMain
java -cp bin examples.queue.QueueMain
java -cp bin examples.stack.StackMain
java -cp bin examples.tree.TreeMain
java -cp bin examples.graph.GraphMain
java -cp bin examples.benchmark.MainBenchmark
```
