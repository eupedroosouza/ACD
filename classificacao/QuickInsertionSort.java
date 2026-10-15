/**
 * Pedro de Souza Morreira
 *
 * O QuickSort utiliza chamadas recursivas e para entradas muito pequenas acaba gerando um overhead.
 * Para mitigar isso, o Insertion Sort pode ser utilizado, já que funciona de forma iterativa e em entradas
 * pequenas ajuda a mitigar o overhead gerado por chamadas recursivas do QuickSort.
 *
 * Para K:
 *  K = 6 -> 28756ns
 *  K = 12 -> 26505ns
 *  K = 16 -> 25679ns
 *  K = 32 -> 28074ns
 *  K = 64 -> 44857ns
 *  K = 128 -> 64330ns
 *
 * Podemos observar que K = 16 foi o menor tempo de execução numa amostra de 1024.
 * - Há uma etapa de Warmup para que a JVM possa otimizar o algoritmo, 10000 interações do algoritmo são realizadas.
 *
 */
import java.util.Arrays;


public class QuickInsertionSort {

    private static final int K = 16;
    private static final int TIME_SAMPLE_SIZE = 1024;

    public static <T extends Comparable<T>> void sort0(T[] A, int p, int r, int k) {
        if (p >= r) {
            return;
        }
        if ((r - p + 1) <= k) {
            InsertionSort.sort0(A, p, r);
        } else {
            int q = QuickSort.partition(A, p, r);
            sort0(A, p, q - 1, k);
            sort0(A, q + 1, r, k);
        }
    }

    // k is the size of the array for use Insertion Sort
    public static <T extends Comparable<T>> void sort(T[] A, int k) {
        sort0(A, 0, A.length - 1, k);
    }

    static void main() {
        Integer[] arr = Util.integerArray(Util.ArrayType.RANDOM, 1000);
        Integer[] cpy = Arrays.copyOf(arr, arr.length);
        System.out.println("Input: " + Util.arrayToString(arr));

        // Warmup (to JVM otimize code)
        for (int i = 0; i < 10000; i++) {
            Integer[] dummy = Arrays.copyOf(arr, arr.length);
            sort(dummy, K);
        }

        long[] times = new long[TIME_SAMPLE_SIZE];
        for (int i = 0; i < TIME_SAMPLE_SIZE; i++) {
            cpy = Arrays.copyOf(arr, arr.length);
            long start = System.nanoTime();
            sort(cpy, K);
            long time = System.nanoTime() - start;
            times[i] = time;
        }
        long timeMean = 0;
        for (long time : times) {
            timeMean += time;
        }
        timeMean = timeMean / TIME_SAMPLE_SIZE;
        System.out.println("Sorted: " + Util.arrayToString(cpy));
        System.out.println("Ordered: " + (Util.checkOrderedByArrays(arr, cpy) ? "Successfully" : "Fail"));
        System.out.println("Time: " + timeMean + "ns");
    }
}
