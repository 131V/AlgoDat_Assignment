# Queue

Package `Queue` menyediakan interface FIFO `Queue` beserta beberapa implementasinya dan exception `EmptyQueueException`.

## Class & Interface

- `Queue` — interface (`enqueue`, `dequeue`, `peek`, `isEmpty`, `size`).
- `LinkedQueue` — implementasi berbasis `LinkedList.SinglyLinkedList`.
- `DoublyLinkedQueue` — implementasi berbasis `LinkedList.DoublyLinkedList`.
- `CircularArrayQueue` — implementasi array melingkar berkapasitas tetap (validasi `capacity > 0`).
- `PriorityNode` & `PriorityQueue` — antrean berprioritas berbasis linked list (angka prioritas lebih kecil dilayani lebih dulu).
- `EmptyQueueException` — *unchecked exception* saat `dequeue()` atau `peek()` dipanggil pada queue kosong.

## Kompleksitas Utama

| Implementasi | `enqueue` | `dequeue` | `peek` |
|---|---|---|---|
| `LinkedQueue` | O(1) | O(1) | O(1) |
| `DoublyLinkedQueue` | O(1) | O(1) | O(1) |
| `CircularArrayQueue` | O(1) | O(1) | O(1) |
| `PriorityQueue` | O(n) | O(1) | O(1) |

## Menjalankan Contoh

```powershell
java -cp bin examples.queue.QueueMain
```
