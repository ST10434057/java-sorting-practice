# Java Sorting Practice

A Java command-line program that sorts decimal numbers in ascending order. It adapts my personal `MyPractice` implementation into a standalone example with no external dependencies.

## Run with JDK 21

```bash
java BubbleSort.java 7.5 -2 3 3 0
```

Expected output:

```text
[-2.0, 0.0, 3.0, 3.0, 7.5]
```

Run `java BubbleSort.java` without arguments to sort the built-in example. [BubbleSort.java](BubbleSort.java) sorts in place, skips the sorted suffix and stops after a pass with no swaps. It uses constant auxiliary space, takes O(n) time on already sorted input and O(n²) in the worst case.

Verified locally with negative values, duplicates, sorted input, one item and Java’s special floating-point values.
