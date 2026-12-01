// © 2026 Joseph Su. All rights reserved. For enrolled students only.
import java.util.*;

public class NLogNSorts {
    static List<String> log = new ArrayList<>();
    static int comparisons, moves;

    static void swap(int[] a, int i, int j) {
        if (i == j) return;
        int t = a[i]; a[i] = a[j]; a[j] = t;
        moves++; log.add("SWAP " + i + " " + j);
    }

    // ---------- merge sort: sorts a[lo..hi) ----------
    static void mergeSort(int[] a, int lo, int hi) {
        if (hi - lo < 2) return;
        int mid = (lo + hi) / 2;
        log.add("SPLIT " + lo + " " + mid + " " + hi);
        mergeSort(a, lo, mid);
        mergeSort(a, mid, hi);
        merge(a, lo, mid, hi);
    }

    static void merge(int[] a, int lo, int mid, int hi) {
        log.add("MERGE " + lo + " " + mid + " " + hi);
        int[] tmp = Arrays.copyOfRange(a, lo, hi);
        int i = lo, j = mid, k = lo;
        while (i < mid && j < hi) {
            comparisons++; log.add("CMP " + i + " " + j);
            boolean takeLeft = tmp[i - lo] <= tmp[j - lo];
            int v = takeLeft ? tmp[i++ - lo] : tmp[j++ - lo];
            a[k] = v; moves++; log.add("WRITE " + k + " " + v); k++;
        }
        while (i < mid) { int v = tmp[i++ - lo]; a[k] = v; moves++; log.add("WRITE " + k + " " + v); k++; }
        while (j < hi)  { int v = tmp[j++ - lo]; a[k] = v; moves++; log.add("WRITE " + k + " " + v); k++; }
    }

    // ---------- quicksort (Lomuto partition, last element as pivot): sorts a[lo..hi] ----------
    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partition(a, lo, hi);
        quickSort(a, lo, p - 1);
        quickSort(a, p + 1, hi);
    }

    static int partition(int[] a, int lo, int hi) {
        log.add("PART " + lo + " " + hi);
        int pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            comparisons++; log.add("CMP " + j + " " + hi);
            if (a[j] < pivot) { swap(a, i, j); i++; }
        }
        swap(a, i, hi);
        log.add("PLACE " + i);
        return i;
    }

    // ---------- heap sort (max-heap) ----------
    static void heapSort(int[] a) {
        int n = a.length;
        for (int i = n / 2 - 1; i >= 0; i--) siftDown(a, i, n);
        log.add("BUILT");
        for (int end = n - 1; end > 0; end--) {
            swap(a, 0, end);
            siftDown(a, 0, end);
        }
    }

    static void siftDown(int[] a, int i, int size) {
        log.add("SIFT " + i + " " + size);
        while (true) {
            int l = 2 * i + 1, r = 2 * i + 2, largest = i;
            if (l < size) { comparisons++; log.add("CMP " + l + " " + largest); if (a[l] > a[largest]) largest = l; }
            if (r < size) { comparisons++; log.add("CMP " + r + " " + largest); if (a[r] > a[largest]) largest = r; }
            if (largest == i) return;
            swap(a, i, largest);
            i = largest;
        }
    }

    public static void main(String[] args) {
        String alg = args[0];
        int[] a = new int[args.length - 1];
        for (int i = 1; i < args.length; i++) a[i - 1] = Integer.parseInt(args[i]);
        switch (alg) {
            case "merge": mergeSort(a, 0, a.length); break;
            case "quick": quickSort(a, 0, a.length - 1); break;
            case "heap": heapSort(a); break;
            default: throw new IllegalArgumentException(alg);
        }
        for (String s : log) System.out.println(s);
        System.out.println("DONE " + Arrays.toString(a) + " cmp=" + comparisons + " moves=" + moves);
    }
}
