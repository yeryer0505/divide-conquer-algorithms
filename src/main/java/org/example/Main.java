package org.example;

public class Main {
    public static void main(String[] args) {
        Metrics metrics = new Metrics();

        int[] arr = {5, 3, 8, 1, 2};
        metrics.startTimer();

        // there will be call mergesort(arr, metrics);

        metrics.stopTimer();
        Metrics.writeCSV("results.csv", "MergeSort", arr.length, metrics);

        System.out.println("Comparisons: " + metrics.getComparisons());
        System.out.println("Allocations: " + metrics.getAllocations());
        System.out.println("Max depth: " + metrics.getMaxDepth());
        System.out.println("Time (ms): " + metrics.getElapsedTime());
    }
}
