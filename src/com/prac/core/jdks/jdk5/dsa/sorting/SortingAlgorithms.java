package com.prac.core.jdks.jdk5.dsa.sorting;

import java.util.*;

/**
 * All classic sorting algorithms in one file, for interview revision.
 * Run:  java SortingAlgorithms.java
 * Every algorithm is verified against Arrays.sort() in main().
 */
public class SortingAlgorithms {

    // ---------------------------------------------------------------
    // 1. BUBBLE SORT  - O(n^2) time, O(1) space, stable
    //    Repeatedly swap adjacent out-of-order pairs. Largest "bubbles" to the end.
    // ---------------------------------------------------------------
    static void bubbleSort(int[] a) {
        for (int pass = 0; pass < a.length - 1; pass++) {
            boolean swapped = false;                       // early exit => O(n) on sorted input
            for (int i = 0; i < a.length - 1 - pass; i++) {
                if (a[i] > a[i + 1]) { swap(a, i, i + 1); swapped = true; }
            }
            if (!swapped) break;
        }
    }

    // ---------------------------------------------------------------
    // 2. SELECTION SORT - O(n^2) time, O(1) space, NOT stable, only n-1 swaps
    //    Pick the minimum of the unsorted part, put it at the front.
    // ---------------------------------------------------------------
    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
            if (min != i) swap(a, i, min);
        }
    }

    // ---------------------------------------------------------------
    // 3. INSERTION SORT - O(n^2) worst, O(n) best, O(1) space, stable
    //    Like sorting playing cards in hand. Best for small / nearly sorted data.
    // ---------------------------------------------------------------
    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0 && a[j] > key) { a[j + 1] = a[j]; j--; }   // shift bigger elements right
            a[j + 1] = key;
        }
    }

    // ---------------------------------------------------------------
    // 4. SHELL SORT - ~O(n^1.3) to O(n^2) depending on gap sequence, O(1) space, NOT stable
    //    Insertion sort over shrinking gaps so far-apart elements move quickly.
    // ---------------------------------------------------------------
    static void shellSort(int[] a) {
        for (int gap = a.length / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < a.length; i++) {
                int tmp = a[i], j = i;
                while (j >= gap && a[j - gap] > tmp) { a[j] = a[j - gap]; j -= gap; }
                a[j] = tmp;
            }
        }
    }

    // ---------------------------------------------------------------
    // 5. MERGE SORT - O(n log n) always, O(n) space, stable
    //    Divide and conquer: split, sort halves, merge. Basis of Java's TimSort.
    // ---------------------------------------------------------------
    static void mergeSort(int[] a) {
        if (a.length < 2) return;
        mergeSort(a, new int[a.length], 0, a.length - 1);
    }
    private static void mergeSort(int[] a, int[] tmp, int lo, int hi) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;                      // avoids int overflow of (lo+hi)/2
        mergeSort(a, tmp, lo, mid);
        mergeSort(a, tmp, mid + 1, hi);
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) tmp[k++] = (a[i] <= a[j]) ? a[i++] : a[j++];   // <= keeps it stable
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi)  tmp[k++] = a[j++];
        System.arraycopy(tmp, lo, a, lo, hi - lo + 1);
    }

    // ---------------------------------------------------------------
    // 6. QUICK SORT - O(n log n) average, O(n^2) worst, O(log n) stack, NOT stable
    //    Random pivot + 3-way partition (Dutch national flag): elements equal to the
    //    pivot are grouped in the middle and never touched again, so many duplicates are fine.
    // ---------------------------------------------------------------
    private static final Random RND = new Random(42);
    static void quickSort(int[] a) { quickSort(a, 0, a.length - 1); }
    private static void quickSort(int[] a, int lo, int hi) {
        while (lo < hi) {
            swap(a, lo + RND.nextInt(hi - lo + 1), lo);       // random pivot moved to the front
            int pivot = a[lo], lt = lo, i = lo + 1, gt = hi;
            while (i <= gt) {                                  // invariant: [lo,lt) < pivot, [lt,i) == pivot, (gt,hi] > pivot
                if      (a[i] < pivot) swap(a, lt++, i++);
                else if (a[i] > pivot) swap(a, i, gt--);
                else                   i++;
            }
            // recurse into the smaller side, loop on the larger => stack depth stays O(log n)
            if (lt - lo < hi - gt) { quickSort(a, lo, lt - 1); lo = gt + 1; }
            else                   { quickSort(a, gt + 1, hi); hi = lt - 1; }
        }
    }

    // ---------------------------------------------------------------
    // 7. HEAP SORT - O(n log n) always, O(1) space, NOT stable
    //    Build a max-heap, repeatedly move the max to the end.
    // ---------------------------------------------------------------
    static void heapSort(int[] a) {
        int n = a.length;
        for (int i = n / 2 - 1; i >= 0; i--) siftDown(a, i, n);   // build max-heap in O(n)
        for (int end = n - 1; end > 0; end--) {
            swap(a, 0, end);                                       // max goes to its final slot
            siftDown(a, 0, end);
        }
    }
    private static void siftDown(int[] a, int i, int n) {
        while (true) {
            int l = 2 * i + 1, r = l + 1, largest = i;
            if (l < n && a[l] > a[largest]) largest = l;
            if (r < n && a[r] > a[largest]) largest = r;
            if (largest == i) return;
            swap(a, i, largest);
            i = largest;
        }
    }

    // ---------------------------------------------------------------
    // 8. COUNTING SORT - O(n + k) time, O(n + k) space, stable. Integers in a small range k.
    //    Handles negatives by offsetting with the minimum.
    // ---------------------------------------------------------------
    static void countingSort(int[] a) {
        if (a.length < 2) return;
        int min = Arrays.stream(a).min().getAsInt(), max = Arrays.stream(a).max().getAsInt();
        int[] count = new int[max - min + 1];
        for (int v : a) count[v - min]++;
        for (int i = 1; i < count.length; i++) count[i] += count[i - 1];   // prefix sums = final positions
        int[] out = new int[a.length];
        for (int i = a.length - 1; i >= 0; i--) out[--count[a[i] - min]] = a[i];   // backwards => stable
        System.arraycopy(out, 0, a, 0, a.length);
    }

    // ---------------------------------------------------------------
    // 9. RADIX SORT (LSD) - O(d * (n + b)) time, O(n + b) space, stable. Non-negative ints.
    //    Sort digit by digit (least significant first) using a stable counting sort.
    // ---------------------------------------------------------------
    static void radixSort(int[] a) {
        if (a.length < 2) return;
        int max = Arrays.stream(a).max().getAsInt();
        for (long exp = 1; max / exp > 0; exp *= 10) countingByDigit(a, exp);
    }
    private static void countingByDigit(int[] a, long exp) {
        int[] out = new int[a.length], count = new int[10];
        for (int v : a) count[(int) (v / exp % 10)]++;
        for (int i = 1; i < 10; i++) count[i] += count[i - 1];
        for (int i = a.length - 1; i >= 0; i--) out[--count[(int) (a[i] / exp % 10)]] = a[i];
        System.arraycopy(out, 0, a, 0, a.length);
    }

    // ---------------------------------------------------------------
    // 10. BUCKET SORT - O(n + k) average (uniform data), O(n^2) worst, O(n + k) space, stable
    //     Spread values into buckets by range, sort each bucket, concatenate.
    // ---------------------------------------------------------------
    static void bucketSort(int[] a) {
        if (a.length < 2) return;
        int min = Arrays.stream(a).min().getAsInt(), max = Arrays.stream(a).max().getAsInt();
        int buckets = a.length;
        List<List<Integer>> b = new ArrayList<>();
        for (int i = 0; i < buckets; i++) b.add(new ArrayList<>());
        double range = (double) max - min + 1;
        for (int v : a) b.get((int) ((v - min) / range * buckets)).add(v);
        int idx = 0;
        for (List<Integer> bucket : b) {
            Collections.sort(bucket);                      // small buckets => cheap
            for (int v : bucket) a[idx++] = v;
        }
    }

    // ---------------------------------------------------------------
    // JAVA BUILT-INS (what you actually use in production)
    // ---------------------------------------------------------------
    static void builtIns() {
        int[] prim = {5, 2, 9, 1};
        Arrays.sort(prim);                                 // Dual-Pivot Quicksort (primitives, not stable)
        Integer[] obj = {5, 2, 9, 1};
        Arrays.sort(obj);                                  // TimSort (objects, stable)
        List<Integer> list = new ArrayList<>(List.of(5, 2, 9, 1));
        Collections.sort(list);                            // delegates to TimSort
        list.sort(Comparator.reverseOrder());              // custom comparator, TimSort
        int[] big = new Random(1).ints(1_000_000).toArray();
        Arrays.parallelSort(big);                          // Fork/Join parallel merge for large arrays
    }

    // ---------------------------------------------------------------
    // Stability demo: sort trades by amount, ties must keep arrival order
    // ---------------------------------------------------------------
    record Trade(String id, int amount) {}
    static void insertionSortTrades(Trade[] t) {           // stable
        for (int i = 1; i < t.length; i++) {
            Trade key = t[i]; int j = i - 1;
            while (j >= 0 && t[j].amount() > key.amount()) { t[j + 1] = t[j]; j--; }
            t[j + 1] = key;
        }
    }
    static void selectionSortTrades(Trade[] t) {           // NOT stable
        for (int i = 0; i < t.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < t.length; j++) if (t[j].amount() < t[min].amount()) min = j;
            Trade tmp = t[i]; t[i] = t[min]; t[min] = tmp;
        }
    }

    static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }

    // ---------------------------------------------------------------
    // Test harness
    // ---------------------------------------------------------------
    interface Sorter { void sort(int[] a); }

    public static void main(String[] args) {
        Map<String, Sorter> algos = new LinkedHashMap<>();
        algos.put("Bubble", SortingAlgorithms::bubbleSort);
        algos.put("Selection", SortingAlgorithms::selectionSort);
        algos.put("Insertion", SortingAlgorithms::insertionSort);
        algos.put("Shell", SortingAlgorithms::shellSort);
        algos.put("Merge", SortingAlgorithms::mergeSort);
        algos.put("Quick", SortingAlgorithms::quickSort);
        algos.put("Heap", SortingAlgorithms::heapSort);
        algos.put("Counting", SortingAlgorithms::countingSort);
        algos.put("Radix*", SortingAlgorithms::radixSort);     // * non-negative only
        algos.put("Bucket", SortingAlgorithms::bucketSort);

        int[] demo = {64, 25, 12, 22, 11, 90, 3};
        System.out.println("Input: " + Arrays.toString(demo));
        for (var e : algos.entrySet()) {
            int[] c = demo.clone(); e.getValue().sort(c);
            System.out.printf("%-10s -> %s%n", e.getKey(), Arrays.toString(c));
        }

        Random r = new Random(7);
        System.out.println("\nRandom verification vs Arrays.sort (3000 arrays each, incl. duplicates/negatives/empty):");
        for (var e : algos.entrySet()) {
            boolean nonNeg = e.getKey().endsWith("*");
            int bad = 0;
            for (int t = 0; t < 3000; t++) {
                int n = r.nextInt(60);
                int[] a = nonNeg ? r.ints(n, 0, 500).toArray() : r.ints(n, -50, 50).toArray();
                int[] exp = a.clone(); Arrays.sort(exp);
                e.getValue().sort(a);
                if (!Arrays.equals(a, exp)) bad++;
            }
            System.out.printf("  %-10s mismatches: %d%n", e.getKey(), bad);
        }

        // Edge cases: already sorted, reverse sorted, all equal, single element
        int[][] edges = {{1, 2, 3, 4, 5}, {5, 4, 3, 2, 1}, {7, 7, 7, 7}, {42}, {}};
        int edgeBad = 0;
        for (var e : algos.entrySet())
            for (int[] ed : edges) {
                int[] a = ed.clone(), exp = ed.clone(); Arrays.sort(exp);
                e.getValue().sort(a);
                if (!Arrays.equals(a, exp)) edgeBad++;
            }
        System.out.println("Edge-case mismatches (sorted, reversed, equal, single, empty): " + edgeBad);

        // Worst case for a naive quicksort (already sorted, 200k elements) must not overflow the stack
        int[] sorted = new int[200_000];
        for (int i = 0; i < sorted.length; i++) sorted[i] = i;
        quickSort(sorted);
        int[] equal = new int[200_000];                        // all equal: classic Lomuto quicksort goes O(n^2) here
        quickSort(equal);
        System.out.println("Quick sort on 200,000 pre-sorted and 200,000 all-equal elements: OK (random pivot, 3-way partition)");

        // Stability
        Trade[] t1 = {new Trade("T1", 50), new Trade("T2", 20), new Trade("T3", 50), new Trade("T4", 20)};
        Trade[] t2 = t1.clone();
        insertionSortTrades(t1); selectionSortTrades(t2);
        System.out.println("\nStability (ties must keep arrival order T2,T4 and T1,T3):");
        System.out.println("  Insertion (stable)    : " + Arrays.stream(t1).map(Trade::id).toList());
        System.out.println("  Selection (not stable): " + Arrays.stream(t2).map(Trade::id).toList());

        builtIns();

        // Rough timing, only to show the O(n^2) vs O(n log n) gap (indicative, not a benchmark)
        int n = 40_000;
        int[] base = new Random(11).ints(n, 0, 1_000_000).toArray();
        System.out.println("\nIndicative timing, n = " + n + " random ints (ms):");
        for (String name : List.of("Bubble", "Selection", "Insertion", "Shell", "Merge", "Quick", "Heap", "Counting", "Radix*", "Bucket")) {
            int[] c = base.clone();
            long s = System.nanoTime();
            algos.get(name).sort(c);
            System.out.printf("  %-10s %8.1f%n", name, (System.nanoTime() - s) / 1e6);
        }
        int[] c = base.clone(); long s = System.nanoTime(); Arrays.sort(c);
        System.out.printf("  %-10s %8.1f%n", "Arrays.sort", (System.nanoTime() - s) / 1e6);
    }
}
