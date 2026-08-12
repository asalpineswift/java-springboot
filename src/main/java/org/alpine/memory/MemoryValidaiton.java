package org.alpine.memory;

import java.util.ArrayList;
import java.util.List;

public class MemoryValidaiton {

    public static void main(String[] args) {
        Runtime runtime = Runtime.getRuntime();

        printMemory(runtime, "Before allocation");

        List<byte[]> allocations = new ArrayList<>();
        for (int i = 0; i < 200; i++) {
            allocations.add(new byte[1_000_000]); // ~1MB each, ~200MB total
        }

        printMemory(runtime, "After allocating ~200MB");

        allocations.clear(); // drop references so the GC can reclaim them
        System.gc(); // request (not guarantee) a collection

        printMemory(runtime, "After clearing references + System.gc()");
    }

    private static void printMemory(Runtime runtime, String label) {
        long total = runtime.totalMemory();
        long free = runtime.freeMemory();
        long used = total - free;

        System.out.printf(
                "[%s] used=%dMB free=%dMB total=%dMB max=%dMB%n",
                label,
                used / (1024 * 1024),
                free / (1024 * 1024),
                total / (1024 * 1024),
                runtime.maxMemory() / (1024 * 1024)
        );
    }
}
