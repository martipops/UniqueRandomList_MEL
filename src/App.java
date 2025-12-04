import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        int n = 10; // Number of unique random integers to generate
        int c = 2;  // Multiplier for the range

        int[] randomNumbers = generateUniqueRandomLinear(n, c);
        for (int num : randomNumbers) {
            System.out.print(num);
            System.out.print(", ");
        }
    }

    /**
     * Generates an array of n unique random integers in the range [1, n*c).
     * This implementation uses a linear time algorithm with O(n) space complexity.
     *
     * @param n the number of unique random integers to generate
     * @param c the multiplier for the range
     * @return an array of n unique random integers
     */
    public static int[] generateUniqueRandomLinear(int n, int c) {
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
}
