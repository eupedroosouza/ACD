import java.util.Arrays;

public class SelectionSort {

    public static <T extends Comparable<T>> void sort(T[] A, Iteration iteration) {
        int iterations = 0;
        int swaps = 0;
        final int n = A.length;
        for (int i = 0; i < n; i++) {
            int min = i;
            iterations++;
            for (int j = i + 1; j < n; j++) {
                iterations++;
                T a = A[j];
                T b = A[min];
                if (a.compareTo(b) < 0) {
                    min = j;
                }
            }
            T a = A[i];
            T b = A[min];
            A[min] = a;
            A[i] = b;
            swaps++;
        }
        if (iteration != null) {
            iteration.setSwaps(swaps);
            iteration.setIterations(iterations);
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