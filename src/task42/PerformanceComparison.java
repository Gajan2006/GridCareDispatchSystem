package task42;

import java.util.ArrayList;
import java.util.List;

public class PerformanceComparison {

    private static volatile long resultHolder;

    private static List<FaultRecord> generateData(int size) {

        List<FaultRecord> data = new ArrayList<>();

        for (int i = 1; i <= size; i++) {

            data.add(new FaultRecord(
                    "F" + i,
                    "Location " + i,
                    "Power outage report " + i
            ));
        }

        return data;
    }

    // Test the array-based implementation.
    private static long testArray(List<FaultRecord> data) {

        long start = System.nanoTime();

        ArrayFaultProgram system =
                new ArrayFaultProgram(data.size());

        for (FaultRecord fault : data) {
            system.push(fault);
        }

        long checksum = 0;

        while (!system.isEmpty()) {
            checksum += system.pop().getFaultID().hashCode();
        }

        long end = System.nanoTime();

        resultHolder = checksum;

        return end - start;
    }

    // Test the LinkedList implementation.
    private static long testLinkedList(List<FaultRecord> data) {

        long start = System.nanoTime();

        LinkedListFaultProgram system =
                new LinkedListFaultProgram();

        for (FaultRecord fault : data) {
            system.push(fault);
        }

        long checksum = 0;

        while (!system.isEmpty()) {
            checksum += system.pop().getFaultID().hashCode();
        }

        long end = System.nanoTime();

        resultHolder = checksum;

        return end - start;
    }

    // Test the Stack implementation.
    private static long testStack(List<FaultRecord> data) {

        long start = System.nanoTime();

        StackFaultProgram system =
                new StackFaultProgram();

        for (FaultRecord fault : data) {
            system.push(fault);
        }

        long checksum = 0;

        while (!system.isEmpty()) {
            checksum += system.pop().getFaultID().hashCode();
        }

        long end = System.nanoTime();

        resultHolder = checksum;

        return end - start;
    }

    private static double averageTime(long[] times) {

        long total = 0;

        for (long time : times) {
            total += time;
        }

        return total / (double) times.length / 1_000_000.0;
    }

    public static void main(String[] args) {

        int[] datasetSizes = {1000, 10000, 100000};

        int warmupRuns = 2;
        int measuredRuns = 5;

        System.out.println("GRIDCARE PERFORMANCE COMPARISON");
        System.out.println("================================");

        for (int size : datasetSizes) {

            List<FaultRecord> data = generateData(size);

            System.out.println();
            System.out.println("Dataset size: " + size);

            // Warm-up runs.
            for (int i = 0; i < warmupRuns; i++) {

                testArray(data);
                testLinkedList(data);
                testStack(data);
            }

            // Store measured execution times.
            long[] arrayTimes = new long[measuredRuns];
            long[] linkedListTimes = new long[measuredRuns];
            long[] stackTimes = new long[measuredRuns];

            for (int i = 0; i < measuredRuns; i++) {

                arrayTimes[i] = testArray(data);

                linkedListTimes[i] =
                        testLinkedList(data);

                stackTimes[i] = testStack(data);
            }

            System.out.println("--------------------------------");

            System.out.printf(
                    "Array Average: %.4f ms%n",
                    averageTime(arrayTimes)
            );

            System.out.printf(
                    "LinkedList Average: %.4f ms%n",
                    averageTime(linkedListTimes)
            );

            System.out.printf(
                    "Stack Average: %.4f ms%n",
                    averageTime(stackTimes)
            );

            System.out.println("--------------------------------");
        }

        System.out.println();
        System.out.println("Performance testing completed.");
    }
}