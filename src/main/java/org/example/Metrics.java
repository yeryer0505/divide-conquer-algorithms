package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Metrics {
    private long comparisons = 0;
    private long allocations = 0;
    private int currentDepth = 0;
    private int maxDepth = 0;
    private long startTime;
    private long endTime;

    // ==== Metrics ====
    public void incComparisons() {
        comparisons++;
    }

    public void incAllocations() {
        allocations++;
    }

    public void enterRecursion() {
        currentDepth++;
        if (currentDepth > maxDepth) {
            maxDepth = currentDepth;
        }
    }

    public void exitRecursion() {
        currentDepth--;
    }

    public void startTimer() {
        startTime = System.nanoTime();
    }

    public void stopTimer() {
        endTime = System.nanoTime();
    }

    // ==== Getters ====
    public long getComparisons() {
        return comparisons;
    }

    public long getAllocations() {
        return allocations;
    }

    public int getMaxDepth() {
        return maxDepth;
    }

    public long getElapsedTime() {
        return (endTime - startTime) / 1_000_000; // ms
    }

    public void reset() {
        comparisons = 0;
        allocations = 0;
        currentDepth = 0;
        maxDepth = 0;
        startTime = 0;
        endTime = 0;
    }

    // ==== CSV Writer ====
    public static void writeCSV(String filename, String algo, int n, Metrics m) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename, true))) {
            pw.printf("%s,%d,%d,%d,%d,%d%n",
                    algo,
                    n,
                    m.getComparisons(),
                    m.getAllocations(),
                    m.getMaxDepth(),
                    m.getElapsedTime()
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
