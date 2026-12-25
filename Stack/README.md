# Stack

Package `Stack` menyediakan interface LIFO `Stack`, implementasi berbasis `SinglyLinkedList`, exception `EmptyStackException`, dan konverter `InfixToPostfix`.

## Class & Interface

- `Stack` — interface (`push`, `pop`, `peek`, `isEmpty`, `size`).
- `LinkedStack` — implementasi berbasis `LinkedList.SinglyLinkedList` (O(1) untuk `push`, `pop`, `peek`).
- `EmptyStackException` — *unchecked exception* saat `pop()` atau `peek()` dipanggil pada stack kosong.
- `InfixToPostfix` — konversi notasi infix ke postfix dengan dukungan `+`, `-`, `*`, `/`, `%`, `^` (*right-associative*), dan tanda kurung `(` `)`. Kurung yang tidak seimbang menghasilkan `IllegalArgumentException`. Operand hanya satu karakter (belum mendukung angka multi-digit maupun operator unary).

## Menjalankan Contoh

```powershell
java -cp bin examples.stack.StackMain
```
