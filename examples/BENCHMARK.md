# Benchmark Sorting

`MainBenchmark.java` mengukur waktu eksekusi enam algoritma sorting pada array `int[]` acak berukuran `1.000`, `10.000`, dan `100.000`, lalu memverifikasi hasilnya terhadap `Arrays.sort()` untuk `n = 5.000`.

`BubbleSort`, `SelectionSort`, dan `InsertionSort` dilewati (`skip`) pada `n = 100.000` karena kompleksitasnya O(n²).

## Cara Menjalankan

```powershell
java -cp bin examples.benchmark.MainBenchmark
```

## Metode

- Data dibuat dengan `new Random(42)` agar hasil bisa dibandingkan ulang.
- Waktu diukur menggunakan `System.nanoTime()` dan ditampilkan dalam milidetik (`ms`).
- Hasil di bawah adalah hasil eksekusi aktual pada mesin saat pengujian (angka dapat berbeda antar mesin dan efek *JVM warm-up*).

## Hasil Pengukuran

```text
=== SORTING BENCHMARK (Random seed = 42) ===
Algoritma       n=1000       n=10000      n=100000    
BubbleSort      4 ms         56 ms        skip        
SelectionSort   4 ms         31 ms        skip        
InsertionSort   3 ms         16 ms        skip        
ShellSort       0 ms         5 ms         15 ms       
MergeSort       4 ms         8 ms         14 ms       
QuickSort       1 ms         1 ms         18 ms       

=== VERIFIKASI DENGAN Arrays.sort() (n = 5000) ===
BubbleSort      cocok dengan Arrays.sort(): true
SelectionSort   cocok dengan Arrays.sort(): true
InsertionSort   cocok dengan Arrays.sort(): true
ShellSort       cocok dengan Arrays.sort(): true
MergeSort       cocok dengan Arrays.sort(): true
QuickSort       cocok dengan Arrays.sort(): true
```
