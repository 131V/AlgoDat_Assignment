# Sorting

Package `Sorting` menyediakan enam algoritma pengurutan yang mendukung `LinkedList` **dan** array `int[]`:

- `public static void sort(LinkedList list)`
- `public static void sort(int[] data)` *(ShellSort juga menyediakan `shellSort(int[] data)`)*

## Tabel Kompleksitas

| Algoritma | Best | Average | Worst | Space (array) | Stable |
|---|---|---|---|---|---|
| `BubbleSort` | O(n) | O(n²) | O(n²) | O(1) | Ya |
| `SelectionSort` | O(n²) | O(n²) | O(n²) | O(1) | Tidak |
| `InsertionSort` | O(n) | O(n²) | O(n²) | O(1) | Ya |
| `ShellSort` | O(n log n) | bergantung gap | O(n²) | O(1) | Tidak |
| `MergeSort` | O(n log n) | O(n log n) | O(n log n) | O(n) | Ya |
| `QuickSort` | O(n log n) | O(n log n) | O(n²) | O(log n) | Tidak |

## Menjalankan Contoh & Benchmark

```powershell
java -cp bin examples.sorting.SortingMain
java -cp bin examples.benchmark.MainBenchmark
```

Hasil benchmark dan verifikasi terhadap `Arrays.sort()` tersedia di [../examples/BENCHMARK.md](../examples/BENCHMARK.md).
