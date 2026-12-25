# Tree

Package `Tree` menyediakan `BinarySearchTree`, `TreeNode`, dan `ExpressionTree` yang memakai langsung `Queue.LinkedQueue` dan `Stack.LinkedStack`.

## Public API Utama (`BinarySearchTree`)

| Method | Deskripsi | Kompleksitas |
|---|---|---|
| `insert(int)` / `insertAllowDuplicate(int)` | Menambah nilai ke BST | O(log n) avg / O(n) worst |
| `search(int)` / `findNode(int)` | Mencari nilai di BST | O(log n) avg / O(n) worst |
| `delete(int)` | Menghapus node (leaf, 1 child, 2 child) | O(log n) avg / O(n) worst |
| `findMin()` / `findMax()` | Nilai minimum / maksimum | O(log n) avg / O(n) worst |
| `size()`, `height()`, `heightByEdges()`, `depth(int)` | Properti ukuran, tinggi, dan kedalaman | O(n) (depth: O(h)) |
| `countLeaves()`, `countInternalNodes()` | Menghitung leaf & internal node | O(n) |
| `isStrictlyBinary()`, `isComplete()`, `isPerfect()` | Pengecekan jenis binary tree | O(n) |
| `preOrderRecursive()` / `preOrderIterative()` | Node → Left → Right | O(n) |
| `inOrderRecursive()` / `inOrderIterative()` / `inOrderWithParent()` | Left → Node → Right | O(n) |
| `postOrderRecursive()` / `postOrderIterative()` | Left → Right → Node | O(n) |
| `levelOrder()` | Traversal per level (memakai `LinkedQueue`) | O(n) |
| `binaryTreeSort(int[])` | Mengurutkan array menggunakan BST | O(n log n) avg / O(n²) worst |
| `printTree()` | Visualisasi ASCII tree | O(n) |

## `ExpressionTree`

Mendukung pembentukan tree ekspresi (`leaf`, `branch`), konversi `toPrefix()`, `toInfix()`, `toPostfix()`, `toLevelOrder()`, dan `evaluate()` (`+`, `-`, `*`, `/`, `%`, `^`).

## Menjalankan Contoh

```powershell
java -cp bin examples.tree.TreeMain
```
