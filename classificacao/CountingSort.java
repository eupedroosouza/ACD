import java.util.Arrays;

public class CountingSort {

    public static void sort(Integer[] A) {
        Integer maxValue = Util.maxValue(A);
        int n = A.length;
        Integer[] B = new Integer[n];
        Integer[] C = new Integer[maxValue + 1];
        Arrays.fill(C, 0);
        for (Integer val : A) {
            C[val] = C[val] + 1;
        }
        for (int i = 1; i <= maxValue; i++) {
            C[i] = C[i] + C[i - 1];
        }
        for (int j = n - 1; j >= 0; j--) {
            B[C[A[j]] - 1] = A[j];
            C[A[j]] = C[A[j]] - 1;
        }
        System.arraycopy(B, 0, A, 0, A.length);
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
