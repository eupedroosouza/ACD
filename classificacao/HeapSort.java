import java.util.Arrays;

public class HeapSort {

    private static <T extends Comparable<T>> void maximize(T[] A, int i, int heapSize) {
        int l = 2 * i + 1;
        int r = 2 * i + 2;
        int larger = i;
        if (l < heapSize && A[l].compareTo(A[i]) > 0) {
            larger = l;
        }
        if (r < heapSize && A[r].compareTo(A[larger]) > 0) {
            larger = r;
        }
        if (larger != i) {
            T a = A[i];
            T b = A[larger];
            A[i] = b;
            A[larger] = a;
            maximize(A, larger, heapSize);
        }

    }

    private static <T extends Comparable<T>> void build(T[] A, int n) {
        for (int i = (n / 2) - 1; i >= 0; i--) {
            maximize(A, i, n);
        }
    }

    public static <T extends Comparable<T>> void sort(T[] A) {
        build(A, A.length);
        for (int i = A.length - 1; i > 0; i--) {
            T a = A[0];
            T b = A[i];
            A[0] = b;
            A[i] = a;
            maximize(A, 0, i);
        }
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
