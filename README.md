# 📊 Sorting Algorithms Comparison

A comprehensive Java application that benchmarks and visualizes the performance of different sorting algorithms.

> **Author:** Assassi Salah Eddine  
> **Course:** M1 IA (Artificial Intelligence)  
> **Date:** 07-02-2025 to 16-03-2025

---

## 🎯 Overview

This project provides an interactive tool to compare the performance of four fundamental sorting algorithms:

- **Selection Sort** – Simple O(n²) algorithm
- **Merge Sort** – Divide-and-conquer O(n log n) algorithm
- **Quick Sort** – Efficient O(n log n) average-case algorithm
- **Heap Sort** – In-place O(n log n) algorithm

The application measures and visualizes:
- ⏱️ **Execution Time** (in nanoseconds)
- 💾 **Memory Usage** (in bytes)

Across different input types:
- 🔀 Random data
- ⬇️ Reversed (descending) data
- ⬆️ Sorted (ascending) data

---

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| **Java** | Core programming language |
| **Eclipse** | IDE for development |
| **AWT** | Basic GUI components |
| **Swing** | Advanced GUI widgets |
| **java.util** | Data structures & utilities |

---

## 📁 Project Structure

```
├── Curve_Drawer.java       # Visualizes performance graphs
├── Table_Information.java  # Stores algorithm metrics
├── Sorting_Algorithms.java # Implements all sorting algorithms
└── Main.java               # Entry point with interactive UI
```

---

## 🚀 Features

### Interactive Visualization
- Real-time curve graphs comparing algorithm performance
- Dynamic updates based on selected data type
- Color-coded legends for easy identification

### Performance Benchmarking
- Measures execution time using `System.nanoTime()`
- Tracks memory usage via Java Runtime
- Tests with array sizes: 10, 100, 1,000, and 10,000 elements

### Algorithm Optimizations
- **Merge Sort**: Skip merging when halves are already sorted
- **Quick Sort**: Random pivot selection + tail recursion elimination
- **Heap Sort**: Iterative heapify to reduce stack overhead

---

## 📈 Performance Results Summary

### Execution Time (10,000 elements)

| Algorithm | Random (ns) | Reversed (ns) | Sorted (ns) |
|-----------|-------------|---------------|-------------|
| Selection Sort | 19,957,700 | 18,257,400 | 17,966,100 |
| Merge Sort | 1,605,800 | 437,300 | 44,200 |
| Quick Sort | 876,900 | 515,100 | 392,200 |
| Heap Sort | 1,069,800 | 585,200 | 913,900 |

### Memory Usage (10,000 elements)

| Algorithm | Random (bytes) | Reversed (bytes) | Sorted (bytes) |
|-----------|----------------|------------------|----------------|
| Selection Sort | 5,336 | 5,336 | 5,288 |
| Merge Sort | 42,664 | 42,664 | 42,664 |
| Quick Sort | 5,336 | 2,648 | 5,336 |
| Heap Sort | 5,336 | 2,648 | 5,336 |

### Space Complexity

| Algorithm | Time Complexity | Space Complexity |
|-----------|-----------------|------------------|
| Selection Sort | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n) |
| Quick Sort | O(n log n) avg | O(log n) |
| Heap Sort | O(n log n) | O(1) |

---

## 🏆 Key Findings

1. **Merge Sort** is the most stable and consistent across different input types, ideal for large datasets
2. **Quick Sort** is efficient for random data but performance degrades with reversed input
3. **Heap Sort** offers memory efficiency with O(1) space and guaranteed O(n log n) time, but is not stable
4. **Selection Sort** is inefficient regardless of input order and unsuitable for large datasets

---

## 🖥️ How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/AssassiSalah/sorting-algorithms-comparison.git
   ```

2. Open the project in Eclipse (or any Java IDE)

3. Run the `Main.java` file

4. Use the interactive buttons to test different data types:
   - **Sorted** – Tests with ascending order data
   - **Random** – Tests with randomly shuffled data
   - **Reversed** – Tests with descending order data

---

## 📖 Documentation

For a comprehensive analysis including detailed implementation, step-by-step examples, and optimization techniques, see:

📄 **[Comparison of Sorting Algorithms.doc](./Comparison%20of%20Sorting%20Algorithms.doc)** – Full project report

---

## 📚 References

- Cormen, T. H., et al. (2009). *Introduction to Algorithms* (3rd ed.). MIT Press.
- Hoare, C. A. R. (1962). "Quicksort." *The Computer Journal*, 5(1), 10–15.
- [Oracle Java Documentation](https://docs.oracle.com/javase/8/docs/api/)
- [GeeksforGeeks - Iterative Heap Sort](https://www.geeksforgeeks.org/iterative-heap-sort/)

---

## 📄 License

This project is for educational purposes as part of the M1 IA curriculum.