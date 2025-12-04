import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Class for generating random unique lists and performing sorting analysis.
 * Contains the unique random array generator, Selection Sort, and Merge Sort.
 */
public class App {

    // --- Part 2: Unique Random List Generator ---

    /**
     * Generates an array of n unique random integers in the range [1, n*c).
     * Uses a virtual Fisher-Yates shuffle with a HashMap for O(n) average time
     * complexity.
     *
     * @param n the number of unique random integers to generate
     * @param c the multiplier for the range (e.g., c=4 means range is [1, 4n])
     * @return an array of n unique random integers
     */
    public static int[] generateUniqueRandomLinear(int n, int c) {
        // ... (Your existing implementation goes here)
        int maxVal = n * c;
        Map<Integer, Integer> swaps = new HashMap<>();
        int[] result = new int[n];
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            int randomPos = random.nextInt(maxVal - i) + i;

            int valueAtCurrentPos = swaps.getOrDefault(i, i + 1);
            int valueAtRandomPos = swaps.getOrDefault(randomPos, randomPos + 1);

            swaps.put(i, valueAtRandomPos);
            swaps.put(randomPos, valueAtCurrentPos);

            result[i] = valueAtRandomPos;
        }
        return result;
    }

    // --- Part 3: Selection Sort Implementation ---

    /**
     * Sorts an array of integers using the Selection Sort algorithm.
     * Counts and returns the number of "basic operations" (comparisons and swaps).
     *
     * @param arr The array of integers to be sorted.
     * @return The total count of basic operations (comparisons + 3 * swaps).
     */
    public static long selectionSort(int[] arr) {
        long operationCount = 0;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int min_idx = i;
            for (int j = i + 1; j < n; j++) {
                // Basic operation: Comparison
                operationCount++;
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }

            // Swap the found minimum element with the current element
            if (min_idx != i) {
                // Basic operations: Three assignments for a swap
                operationCount += 3;
                int temp = arr[min_idx];
                arr[min_idx] = arr[i];
                arr[i] = temp;
            }
        }
        return operationCount;
    }

    // --- Part 4: Merge Sort Implementation ---

    /**
     * Sorts an array using the Merge Sort algorithm. This is the public interface.
     *
     * @param arr The array to be sorted.
     * @return The total count of basic operations (comparisons and assignments).
     */
    public static long mergeSort(int[] arr) {
        // Use a mutable long array to pass operation count by reference
        long[] operationCount = { 0 };
        // Create auxiliary array for merging
        int[] temp = new int[arr.length];
        mergeSortRecursive(arr, temp, 0, arr.length - 1, operationCount);
        return operationCount[0];
    }

    /**
     * The recursive helper method for Merge Sort.
     */
    private static void mergeSortRecursive(int[] arr, int[] temp, int low, int high, long[] count) {
        if (low < high) {
            int mid = low + (high - low) / 2;
            mergeSortRecursive(arr, temp, low, mid, count);
            mergeSortRecursive(arr, temp, mid + 1, high, count);
            merge(arr, temp, low, mid, high, count);
        }
    }

    /**
     * Merges two sorted subarrays, counting basic operations.
     */
    private static void merge(int[] arr, int[] temp, int low, int mid, int high, long[] count) {
        // Copy both halves into the temporary array (high - low + 1 assignments)
        for (int i = low; i <= high; i++) {
            temp[i] = arr[i];
            count[0]++; // Assignment
        }

        int i = low;
        int j = mid + 1;
        int k = low;

        // Merge back to the original array
        while (i <= mid && j <= high) {
            count[0]++; // Comparison (temp[i] <= temp[j])
            if (temp[i] <= temp[j]) {
                arr[k] = temp[i];
                i++;
            } else {
                arr[k] = temp[j];
                j++;
            }
            count[0]++; // Assignment (arr[k] = ...)
            k++;
        }

        // Copy the remaining elements of the first half (if any)
        // This loop includes a comparison for each element + an assignment.
        while (i <= mid) {
            count[0]++; // Comparison (i <= mid check)
            arr[k] = temp[i];
            count[0]++; // Assignment
            k++;
            i++;
        }
        // No need to copy the remaining elements of the second half as they are already
        // in the correct place relative to k. The assignments made in the first copy
        // loop suffice.
        // We *would* copy them if we were not using the original array `arr` as the
        // target.
    }

    // --- Utility Methods for Analysis ---

    /**
     * Formats time in nanoseconds to an appropriate unit (ns, ms, or s).
     *
     * @param nanos The time in nanoseconds.
     * @return A formatted string with the appropriate unit.
     */
    private static String formatTime(long nanos) {
        if (nanos < 1_000) {
            // Less than 1 microsecond: show in nanoseconds
            return String.format("%d ns", nanos);
        } else if (nanos < 1_000_000_000) {
            // Less than 1 second: show in milliseconds
            double millis = nanos / 1_000_000.0;
            return String.format("%.3f ms", millis);
        } else {
            // 1 second or more: show in seconds
            double seconds = nanos / 1_000_000_000.0;
            return String.format("%.3f s", seconds);
        }
    }

    /** Creates a reverse-sorted array (worst case for Selection/Insertion sort). */
    public static int[] createWorstCase(int[] original) {
        int[] worstCase = Arrays.copyOf(original, original.length);
        Arrays.sort(worstCase);
        for (int i = 0; i < worstCase.length / 2; i++) {
            int temp = worstCase[i];
            worstCase[i] = worstCase[worstCase.length - 1 - i];
            worstCase[worstCase.length - 1 - i] = temp;
        }
        return worstCase;
    }

    /** Creates an already sorted array (best case for Selection/Insertion sort). */
    public static int[] createBestCase(int[] original) {
        int[] bestCase = Arrays.copyOf(original, original.length);
        Arrays.sort(bestCase);
        return bestCase;
    }

    // --- Main Execution and Data Collection Framework ---

    public static void main(String[] args) {
        // Array sizes to test
        int[] listSizes = { 100, 1000, 10000, 50000 };
        int runs = 10;
        int rangeMultiplier = 4; // Range = 4 * n

        System.out.println("--- CS-330 Sorting Algorithm Analysis ---");
        System.out.println("Algorithms: Selection Sort (O(n^2)) and Merge Sort (O(n log n))");
        System.out.println("Runs per test: " + runs + "\n");

        for (int n : listSizes) {
            System.out.println("===================================================================");
            System.out.println("--- LIST SIZE (n): " + n + " ---");

            // Collect runtime and operation data for Selection Sort
            runAnalysis("Selection Sort", n, runs, rangeMultiplier, App::selectionSort);

            System.out.println("-------------------------------------------------------------------");

            // Collect runtime and operation data for Merge Sort
            runAnalysis("Merge Sort", n, runs, rangeMultiplier, App::mergeSort);
        }
    }

    /**
     * Executes the sorting algorithm multiple times to gather empirical data.
     *
     * @param algorithmName The name of the algorithm.
     * @param n             The size of the list.
     * @param runs          The number of times to run the test.
     * @param c             The range multiplier.
     * @param sortFunction  The method reference to the sorting algorithm.
     */
    private static void runAnalysis(String algorithmName, int n, int runs, int c, SortFunction sortFunction) {
        long totalOps = 0;
        long totalTime = 0;
        long bestOps = Long.MAX_VALUE;
        long worstOps = Long.MIN_VALUE;

        // 1. Run on 'runs' number of random arrays to get mean/average case data
        for (int i = 0; i < runs; i++) {
            int[] randomArr = generateUniqueRandomLinear(n, c);

            long startTime = System.nanoTime(); // Start Wall Clock Time
            long ops = sortFunction.sort(randomArr);
            long endTime = System.nanoTime(); // End Wall Clock Time

            long runTime = endTime - startTime;

            totalOps += ops;
            totalTime += runTime;

            // Update best/worst case operations observed in random runs
            if (ops < bestOps)
                bestOps = ops;
            if (ops > worstOps)
                worstOps = ops;
        }

        long meanOps = totalOps / runs;
        long meanTime = totalTime / runs;

        // 2. Determine true Best and Worst Case Performance

        // Generate a random array to use as a base for best/worst case inputs
        int[] baseArr = generateUniqueRandomLinear(n, c);

        // --- Best Case ---
        // For Selection Sort, this is an already sorted array (fewer swaps).
        // For Merge Sort, input arrangement doesn't change O(n log n) but is still
        // tested.
        int[] bestCaseArr = createBestCase(baseArr);
        long bestTimeStart = System.nanoTime();
        long opsBest = sortFunction.sort(bestCaseArr);
        long opsBestTime = System.nanoTime() - bestTimeStart;

        // --- Worst Case ---
        // For Selection Sort, this is a reverse sorted array (maximum swaps).
        // For Merge Sort, input arrangement doesn't change O(n log n) but is still
        // tested.
        int[] worstCaseArr = createWorstCase(baseArr);
        long worstTimeStart = System.nanoTime();
        long opsWorst = sortFunction.sort(worstCaseArr);
        long opsWorstTime = System.nanoTime() - worstTimeStart;

        System.out.println("Algorithm: " + algorithmName);
        System.out.println("  Results:");
        System.out.printf("    * Average Operations (Random): %d\n", meanOps);
        System.out.printf("    * Best Case Operations (Sorted): %d\n", opsBest);
        System.out.printf("    * Worst Case Operations (Reverse): %d\n", opsWorst);
        System.out.printf("    * Average Wall Time (Random): %s\n", formatTime(meanTime));
        System.out.printf("    * Best Case Wall Time (Sorted): %s\n", formatTime(opsBestTime));
        System.out.printf("    * Worst Case Wall Time (Reverse): %s\n", formatTime(opsWorstTime));
    }

    // Functional interface to allow passing different sort methods
    @FunctionalInterface
    interface SortFunction {
        long sort(int[] arr);
    }
}