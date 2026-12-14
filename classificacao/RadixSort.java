import java.util.Arrays;

public class RadixSort {

    // CountingSort applied to digits
    private static void sort0(Integer[] A, int exp) {
        int n = A.length;
        Integer[] B = new Integer[n];
        int[] C = new int[10];
        for (Integer val : A) {
            int digit = (val / exp) % 10;
            C[digit] = C[digit] + 1;
        }
        for (int i = 1; i < 10; i++) {
            C[i] = C[i] + C[i - 1];
        }
        for (int j = n - 1; j >= 0; j--) {
            int digit = (A[j] / exp) % 10;
            B[C[digit] - 1] = A[j];
            C[digit] = C[digit] - 1;
        }
        System.arraycopy(B, 0, A, 0, n);
    }

    public static void sort(Integer[] A) {
        if (A.length <= 1) {
            return;
        }
        int maxValue = Util.maxValue(A);
        for (int exp = 1; maxValue / exp > 0; exp *= 10) {
            sort0(A, exp);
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