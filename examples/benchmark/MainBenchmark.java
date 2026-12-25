package examples.benchmark;

import java.util.Arrays;
import java.util.Random;
import Sorting.BubbleSort;
import Sorting.InsertionSort;
import Sorting.MergeSort;
import Sorting.QuickSort;
import Sorting.SelectionSort;
import Sorting.ShellSort;

public class MainBenchmark {
    public static void main(String[] args) {
        int[] sizes = {1000, 10000, 100000};
        String[] names = {
            "BubbleSort", "SelectionSort", "InsertionSort",
            "ShellSort", "MergeSort", "QuickSort"
        };

        System.out.println("=== SORTING BENCHMARK (Random seed = 42) ===");
        System.out.printf("%-15s %-12s %-12s %-12s%n", "Algoritma", "n=1000", "n=10000", "n=100000");

        for (String name : names) {
            System.out.printf("%-15s", name);
            for (int n : sizes) {
                boolean isQuadratic = name.equals("BubbleSort")
                        || name.equals("SelectionSort")
                        || name.equals("InsertionSort");
                if (isQuadratic && n > 10000) {
                    System.out.printf(" %-12s", "skip");
                    continue;
                }

                int[] data = randomArray(n);
                long start = System.nanoTime();
                runSort(name, data);
                long elapsedMs = (System.nanoTime() - start) / 1_000_000;
                System.out.printf(" %-12s", elapsedMs + " ms");
            }
            System.out.println();
        }

        System.out.println("\n=== VERIFIKASI DENGAN Arrays.sort() (n = 5000) ===");
        int[] base = randomArray(5000);
        int[] expected = Arrays.copyOf(base, base.length);
        Arrays.sort(expected);

        for (String name : names) {
            int[] copy = Arrays.copyOf(base, base.length);
            runSort(name, copy);
            boolean match = Arrays.equals(copy, expected);
            System.out.printf("%-15s cocok dengan Arrays.sort(): %s%n", name, match);
        }
    }

    private static int[] randomArray(int n) {
        Random rnd = new Random(42);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rnd.nextInt(1_000_000);
        }
        return arr;
    }

    private static void runSort(String name, int[] data) {
        switch (name) {
            case "BubbleSort":
                BubbleSort.sort(data);
                break;
            case "SelectionSort":
                SelectionSort.sort(data);
                break;
            case "InsertionSort":
                InsertionSort.sort(data);
                break;
            case "ShellSort":
                ShellSort.sort(data);
                break;
            case "MergeSort":
                MergeSort.sort(data);
                break;
            case "QuickSort":
                QuickSort.sort(data);
                break;
            default:
                throw new IllegalArgumentException("Algoritma tidak dikenal: " + name);
        }
    }
}
