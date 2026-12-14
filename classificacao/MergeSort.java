import java.util.Arrays;

public class MergeSort {

    public static <T extends Comparable<T>> void merge(T[] A, int p, int q, int r) {
        int n1 = q - p + 1;
        int n2 = r - q;
        T[] p1 = Arrays.copyOfRange(A, p, q + 1);
        T[] p2 = Arrays.copyOfRange(A, q + 1, r + 1);
        for (int i = 0; i < n1; i++) {
            p1[i] = A[p + i];
        }
        for (int i = 0; i < n2; i++) {
            p2[i] = A[q + 1 + i];
        }

        int i = 0, j = 0;
        int idx = p;

        while (i < n1 && j < n2) {
            if (p1[i].compareTo(p2[j]) <= 0) {
                A[idx] = p1[i];
                i++;
            } else {
                A[idx] = p2[j];
                j++;
            }
            idx++;
        }

        while (i < n1) {
            A[idx] = p1[i];
            i++;
            idx++;
        }
        while (j < n2) {
            A[idx] = p2[j];
            j++;
            idx++;
        }

    }

    public static <T extends Comparable<T>> void sort0(T[] A, int p, int r) {
        if (p >= r) {
            return;
        }

        int range = r - p;
        int size = range / 2;
        int q = p + size;

        sort0(A, p, q);
        sort0(A, q + 1, r);
        merge(A, p, q, r);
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
