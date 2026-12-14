import java.util.Arrays;

public class BubbleSort {

    public static <T extends Comparable<T>> void sort(T[] A, Iteration iteration) {
        int iterations = 0;
        int swaps = 0;
        boolean change = true;
        final int lastIndex = A.length - 1; // index start with 0 (then last index is size - 1)
        for (int i = 0; i < lastIndex && change; i++) {
            iterations++;
            change = false;
            for (int j = lastIndex; j > i; j--) {
                iterations++;
                int neighborIdx = j - 1;
                T a = A[j];
                T b = A[neighborIdx];
                if (a.compareTo(b) < 0) {
                    change = true;
                    A[j] = b;
                    A[neighborIdx] = a;
                    swaps++;
                }
            }
        }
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
