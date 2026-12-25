# LinkedList

Package `LinkedList` menyediakan implementasi *singly* dan *doubly linked list* berbasis `Object`, tanpa dependency eksternal.

## Class Utama

- `Node` — node untuk *singly linked list* (`value`, `next`).
- `DoubleNode` — node untuk *doubly linked list* (`value`, `prev`, `next`).
- `LinkedList` — abstract base class (`head`, `tail`, `length`, `setHeadAndTail`).
- `SinglyLinkedList` — implementasi lengkap `LinkedList`.
- `DoublyLinkedList` — implementasi *doubly linked list*.
- `Entity` — contoh wrapper objek untuk `examples.linkedlist.MainNode`.

## Kompleksitas Utama

| Operasi | SinglyLinkedList | DoublyLinkedList |
|---|---|---|
| `append` / `prepend` | O(1) | O(1) |
| `removeFirst` | O(1) | O(1) |
| `removeLast` | O(n) | O(1) |
| `get` / `set` / `insert` / `remove` | O(n) | — |

## Menjalankan Contoh

```powershell
java -cp bin examples.linkedlist.MainNode
```
