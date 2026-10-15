import java.util.Arrays;

public class InsertionSort {

    public static <T extends Comparable<T>> void sort0(T[] A, int  p, int r) {
        for (int i = p + 1; i <= r; i++) {
            T key = A[i];
            int j = i - 1;
            while (j >= p && A[j].compareTo(key) > 0) {

                A[j + 1] = A[j];
                j = j - 1;
            }
            A[j + 1] = key;
        }
    }

    public static <T extends Comparable<T>> void sort(T[] A) {
        sort0(A, 0, A.length - 1);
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
