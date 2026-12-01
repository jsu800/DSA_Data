# n log n Sorts Kit: User Guide

This kit teaches merge sort, quicksort and heap sort on short arrays, with step-by-step traces and operation counts. It is Part 2 of the sorting series; Part 1 (`sorts_quadratic/`) covers bubble, selection and insertion sort.

| File | Who uses it | What it is |
|---|---|---|
| `worksheet.md` | learners | A worksheet, Exercises 1 to 6, built on the same six-job build queue as Part 1 |
| `visualizer.html` | everyone | Interactive step-by-step view for all three sorts, with a code panel, counters and a comparison table |
| `NLogNSorts.java` | everyone | The same sorts as runnable Java, printing a trace |


Give learners `worksheet.md`, `visualizer.html` and `NLogNSorts.java`. The folder also has two zip files: `learner_kit.zip` (worksheet, visualizer, Java) and `full_kit.zip` (the learner files plus this guide and the facilitator materials).

## 1. Running a session

1. Learners open `visualizer.html` in a browser (double-click it; no server, no install, no internet needed).
2. They work Exercises 1 to 5 on paper, then use the visualizer in Exercise 6 and to check earlier answers.
3. Suggested split: Exercises 1 to 3 as a pair (merge, quick, heap), compare totals on a whiteboard, then Exercise 4 before opening the visualizer, and Exercises 5 and 6 as a short discussion.
4. This kit assumes learners already did Part 1 (quadratic sorts) or know what Θ(n²) means; it leans on that comparison throughout.


## 2. The visualizer

### Controls

| Control | What it does |
|---|---|
| **Merge / Quick / Heap** | Choose the algorithm. |
| **Back / Next** | Step one action backward or forward. The left and right arrow keys do the same. |
| **Play / Pause** | Step automatically (every 0.7s). |
| **Reset** | Return to step 0. |
| **Size** | Number of values (3 to 12). |
| **Example [5 2 4 6 1 3]** | The worksheet array (always 6 values). |
| **Random, Already sorted, Reversed, Nearly sorted, Many duplicates** | Generate an array of the current Size with that shape. Click again for a new one. |

You cannot type your own values; use the Java file for that (see section 3).

### What you see

- **Merge view.** Bars for the full array, plus a dashed box around the range currently being split or merged, and a temp-array strip below showing the two halves with `i`/`j` pointers into them. Blue = left half, orange = right half, faded = already written back.
- **Quick view.** Bars with `i`/`j` pointer markers under the current partition range, and the pivot (always the last element of that range) highlighted in purple. Bars outside the current range are faded.
- **Heap view.** Bars for the array, plus a tree diagram below showing the same values as a binary heap. The sorted tail (values already moved to their final place) is faded in both the bars and the tree.
- **Message line.** What the algorithm just did, in words.
- **Counters.** Comparisons so far, and writes (merge) or swaps (quick, heap) so far.
- **Code panel.** The Java method for the chosen algorithm, with the line being executed highlighted.
- **Totals table.** For the current array, the full-run comparisons and writes/swaps of all three sorts, plus `n log₂ n` and `n(n-1)/2` reference values, the quickest way to compare algorithms and see how close quicksort gets to its worst case.


## 3. NLogNSorts.java

### Run it

Any Java 11 or newer works:

```
javac NLogNSorts.java
java NLogNSorts merge 5 2 4 6 1 3
java NLogNSorts quick 5 2 4 6 1 3
java NLogNSorts heap  5 2 4 6 1 3
```

The first argument is the algorithm, the rest are the values. Any integers work, so this is the way to try your own array. The program prints one line per event and a last `DONE` line with the sorted array and the totals.

### Event lines

| Line | Meaning |
|---|---|
| `SPLIT lo mid hi` | Merge: split range [lo, hi) into [lo, mid) and [mid, hi). |
| `MERGE lo mid hi` | Merge: merge the two already-sorted halves back together. |
| `CMP i j` | Merge: compare the fronts of the two halves. Quick: compare a[i] with the pivot. Heap: compare a child with the current largest during sift-down. |
| `WRITE k v` | Merge: write value v to index k. |
| `PART lo hi` | Quick: start partitioning range [lo, hi], pivot = a[hi]. |
| `SWAP i j` | Swap a[i] and a[j] (used by quick and heap; skipped internally when i == j). |
| `PLACE i` | Quick: the pivot's final index after partitioning. |
| `SIFT i size` | Heap: sift-down starting at index i within a heap of the given size. |
| `BUILT` | Heap: the build phase is done; the array is now a max-heap. |
| `DONE [..] cmp=C moves=M` | Final array, comparisons, and writes (merge) or swaps (quick, heap). |

The visualizer is built on the same logic, and its counters equal `cmp` and `moves` in the Java output; both were checked against each other on 67 test arrays (comparisons, writes/swaps, event order, and final array all match).

### Comparison with the worksheet

`java NLogNSorts merge 5 2 4 6 1 3` ends with `DONE [1, 2, 3, 4, 5, 6] cmp=11 moves=16`, which matches Exercise 1. Quick gives `cmp=9 moves=5`; heap gives `cmp=16 moves=11`, matching Exercises 2 and 3.


## 4. The worksheet at a glance

| Exercise | Topic |
|---|---|
| 1 | Merge sort trace: splits, merges, comparisons, writes |
| 2 | Quicksort partition trace, pivot by pivot |
| 3 | Heap sort trace: build phase, then extraction round by round |
| 4 | Predict best-case and worst-case counts, then check them |
| 5 | Pick an algorithm for six situations, including stability, memory, and worst-case guarantees |
| 6 | Part A: find a one-character typo bug in `siftDown`. Part B: check work and explore in the visualizer |

Conventions throughout: ascending order, indexes from 0, merge sort's tie-break takes the left value (`<=`), quicksort's pivot is always the last element of the current range.


## 5. Troubleshooting

| Problem | Fix |
|---|---|
| Changing Size replaced my array | Expected. Size always generates a new array; use the Example button for the worksheet array. |
| Measured counts differ from the worksheet | Check you used ascending order and counted comparisons separately from writes/swaps; merge sort's writes include both halves even when nothing is "out of order". |
| Quicksort looks slow (lots of comparisons) on sorted or reversed input | Expected, that is exactly the Θ(n²) worst case this pivot rule (always the last element) triggers. The totals table's `n(n-1)/2` reference confirms it. |
| Java trace differs from the visualizer | Check the algorithm name and the values. The event lines (`SPLIT`, `MERGE`, `CMP`, `PART`, `SIFT`, `SWAP`) should match one for one. |
| Many duplicates looks unsorted | Equal values are the same height, so bars can look alike. Read the numbers above the bars. |
| Exercise 6 Part A, can't see the bug live in the visualizer | Correct, the visualizer always runs the correct code. Trace the buggy snippet on paper, or paste it into a scratch `.java` file and run it, to see the wrong output. |

---

© 2026 Joseph Su. All rights reserved. For enrolled students only.
