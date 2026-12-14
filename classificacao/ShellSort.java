import java.util.Arrays;

public class ShellSort {

    public static <T extends Comparable<T>> void sort(T[] A, Iteration iteration) {
        int iterations = 0;
        int swaps = 0;
        final int n = A.length;
        int h = 1;
        do {
            h = (h * 3) + 1;
        } while (h < n);
        do {
            h = h / 3;
            for (int i = h; i < n; i++) {
                iterations++;
                T x = A[i];
                int j = i;
                T b;
                while ((b = A[j - h]).compareTo(x) > 0) {
                    iterations++;
                    A[j] = b;
                    swaps++;
                    j = j - h;
                    if (j < h) {
                        break;
                    }
                }
                A[j] = x;
                swaps++;
            }
        } while (h != 1);
        if (iteration != null) {
            iteration.setIterations(iterations);
            iteration.setSwaps(swaps);
        }
    }

    public static <T extends Comparable<T>> void sort(T[] A) {
        sort(A, null);
    }

    static void main() {
        Integer[] arr = Util.integerArray(Util.ArrayType.RANDOM, 50);
        Integer[] cpy = Arrays.copyOf(arr, arr.length);
        System.out.println("Input: " + Util.arrayToString(arr));
        sort(cpy);
        System.out.println("Sorted: " + Util.arrayToString(cpy));
        System.out.println("Ordered: " + (Util.checkOrderedByArrays(arr, cpy) ? "Successfully" : "Fail"));
    }

}
